@echo off
setlocal enabledelayedexpansion
title CareerForge - 1-Click Launch
color 0b

echo ==================================================================
echo   CAREERFORGE - Full-Stack Job Portal & Placement Platform
echo ==================================================================
echo.

:: 1. Navigate to CareerForge project directory
set "PROJECT_DIR=C:\Users\Khush\OneDrive\Desktop\CareerForge"
if not exist "%PROJECT_DIR%" (
    set "PROJECT_DIR=%~dp0"
)
cd /d "%PROJECT_DIR%"

echo [1/3] Checking & Compiling Java Backend Classes...
if not exist "backend\bin" mkdir "backend\bin"
set "CP=backend\lib\mysql-connector-j-8.4.0.jar;backend\lib\h2-2.3.232.jar;backend\lib\gson-2.11.0.jar"

dir /s /b backend\src\*.java > sources.txt
javac -encoding UTF-8 -cp "%CP%" -d backend\bin @sources.txt
del sources.txt

if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Java compilation failed.
    pause
    exit /b %ERRORLEVEL%
)

echo [2/3] Launching Web Browser directly...
start "" "http://localhost:8080/"

echo [3/3] CareerForge Server is RUNNING at http://localhost:8080/
echo ==================================================================
echo  * You can minimize this window.
echo  * To stop the server later, simply close this window.
echo ==================================================================
echo.

set "CLASSPATH=backend\bin;%CP%"
java -cp "%CLASSPATH%" com.careerforge.CareerForgeApp

pause
