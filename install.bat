@echo off
setlocal
cd /d "%~dp0"
if errorlevel 1 exit /b 1
docker compose -f compose.yaml -f compose.windows.yaml build
if errorlevel 1 (
    echo La construction des images a echoue.
    exit /b 1
)
