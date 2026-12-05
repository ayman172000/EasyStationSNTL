@echo off
setlocal

cd /d "%~dp0"
if errorlevel 1 (
    echo Impossible d'acceder au dossier du projet.
    exit /b 1
)

where docker >nul 2>&1
if errorlevel 1 (
    echo Docker est introuvable. Installez Docker Desktop.
    exit /b 1
)

docker compose version >nul 2>&1
if errorlevel 1 (
    echo Docker Compose est indisponible. Verifiez Docker Desktop.
    exit /b 1
)

docker info >nul 2>&1
if errorlevel 1 (
    echo Docker ne repond pas. Demarrez Docker Desktop et reessayez.
    exit /b 1
)

where powershell.exe >nul 2>&1
if errorlevel 1 (
    echo PowerShell est requis pour verifier le demarrage de l'API.
    exit /b 1
)

echo Construction des images et demarrage des services...
docker compose up -d --build --wait --wait-timeout 180
if errorlevel 1 goto compose_error

echo Attente de l'API sur le port 9090...
powershell.exe -NoProfile -NonInteractive -Command "$deadline=(Get-Date).AddSeconds(120); do { $tcp=[System.Net.Sockets.TcpClient]::new(); try { $tcp.Connect('127.0.0.1',9090); $tcp.Dispose(); exit 0 } catch { $message=$_.Exception.Message; $tcp.Dispose(); Start-Sleep -Seconds 2 } } while ((Get-Date) -lt $deadline); [Console]::Error.WriteLine($message); exit 1"
if errorlevel 1 goto api_error

docker compose ps --status running --services | findstr /x /c:"spring-boot" >nul
if errorlevel 1 goto api_error

set "FRONTEND_PORT_ACTUAL="
for /f "tokens=2 delims=:" %%P in ('docker compose port angular 80') do set "FRONTEND_PORT_ACTUAL=%%P"
if not defined FRONTEND_PORT_ACTUAL goto compose_error

docker compose ps
if errorlevel 1 goto compose_error
echo.
echo Frontend : http://localhost:%FRONTEND_PORT_ACTUAL%
echo API      : http://localhost:9090
echo Keycloak : http://localhost:8080
echo PostgreSQL est pret et le port de l'API repond.
exit /b 0

:compose_error
echo.
echo Le demarrage des conteneurs a echoue.
docker compose ps --all
echo Pour les details : docker compose logs --tail=50 easy_station_db spring-boot keycloak
exit /b 1

:api_error
echo.
echo L'API ne repond pas sur le port 9090 ou son conteneur est arrete.
docker compose ps --all
echo Pour les details : docker compose logs --tail=50 spring-boot
exit /b 1
