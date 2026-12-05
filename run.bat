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
docker compose -f compose.yaml -f compose.windows.yaml up -d --build --wait --wait-timeout 180
if errorlevel 1 goto compose_error

echo Attente de la disponibilite de l'API...
powershell.exe -NoProfile -NonInteractive -Command "$deadline=(Get-Date).AddSeconds(120); do { try { $health=Invoke-RestMethod -Uri 'http://127.0.0.1:9090/actuator/health' -TimeoutSec 5; if ($health.status -eq 'UP') { exit 0 }; $message='Etat de sante de l''API : ' + $health.status } catch { $message=$_.Exception.Message }; Start-Sleep -Seconds 2 } while ((Get-Date) -lt $deadline); [Console]::Error.WriteLine($message); exit 1"
if errorlevel 1 goto api_error

powershell.exe -NoProfile -NonInteractive -Command "$ids=@(docker compose -f compose.yaml -f compose.windows.yaml ps --status running --quiet spring-boot); if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; if ($ids.Count -eq 0) { [Console]::Error.WriteLine('Le conteneur de l''API n''est pas demarre.'); exit 1 }; exit 0"
if errorlevel 1 goto api_error

echo Attente de la disponibilite de Keycloak...
powershell.exe -NoProfile -NonInteractive -Command "$deadline=(Get-Date).AddSeconds(120); do { try { $realm=Invoke-RestMethod -Uri 'http://127.0.0.1:8080/realms/easy_station/.well-known/openid-configuration' -TimeoutSec 5; if ($realm.issuer -like '*/realms/easy_station') { exit 0 }; $message='Configuration du realm Keycloak invalide.' } catch { $message=$_.Exception.Message }; Start-Sleep -Seconds 2 } while ((Get-Date) -lt $deadline); [Console]::Error.WriteLine($message); exit 1"
if errorlevel 1 goto keycloak_error

powershell.exe -NoProfile -NonInteractive -Command "$ids=@(docker compose -f compose.yaml -f compose.windows.yaml ps --status running --quiet keycloak); if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; if ($ids.Count -eq 0) { [Console]::Error.WriteLine('Le conteneur Keycloak n''est pas demarre.'); exit 1 }; exit 0"
if errorlevel 1 goto keycloak_error

set "FRONTEND_PORT_ACTUAL="
for /f "tokens=2 delims=:" %%P in ('docker compose -f compose.yaml -f compose.windows.yaml port angular 80') do set "FRONTEND_PORT_ACTUAL=%%P"
if not defined FRONTEND_PORT_ACTUAL goto compose_error

docker compose -f compose.yaml -f compose.windows.yaml ps
if errorlevel 1 goto compose_error
echo.
echo Frontend : http://localhost:%FRONTEND_PORT_ACTUAL%
echo API      : http://localhost:9090
echo Keycloak : http://localhost:8080
echo PostgreSQL, l'API et Keycloak sont prets.
exit /b 0

:compose_error
echo.
echo Le demarrage des conteneurs a echoue.
docker compose -f compose.yaml -f compose.windows.yaml ps --all
echo Pour les details : docker compose -f compose.yaml -f compose.windows.yaml logs --tail=50 postgres_import easy_station_db spring-boot keycloak
exit /b 1

:api_error
echo.
echo L'API n'est pas prete ou son conteneur est arrete.
docker compose -f compose.yaml -f compose.windows.yaml ps --all
echo Pour les details : docker compose -f compose.yaml -f compose.windows.yaml logs --tail=50 spring-boot
exit /b 1

:keycloak_error
echo.
echo Keycloak ou le realm easy_station n'est pas pret.
docker compose -f compose.yaml -f compose.windows.yaml ps --all
echo Pour les details : docker compose -f compose.yaml -f compose.windows.yaml logs --tail=50 keycloak
exit /b 1
