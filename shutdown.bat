@echo off
setlocal
cd /d "%~dp0"
if errorlevel 1 exit /b 1
docker compose -f compose.yaml -f compose.windows.yaml down
if errorlevel 1 (
    echo L'arret des services a echoue.
    exit /b 1
)
echo Services arretes. Le volume PostgreSQL est conserve.
