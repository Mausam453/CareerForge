# ==================================================================
# CareerForge Automation Script (PowerShell)
# ==================================================================

$ErrorActionPreference = "Stop"
$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptDir

Write-Host "==================================================================" -ForegroundColor Cyan
Write-Host "   CAREERFORGE - Full-Stack Placement & Job Search Platform       " -ForegroundColor Yellow
Write-Host "==================================================================" -ForegroundColor Cyan

# 1. Ensure bin folder exists
$binDir = Join-Path $scriptDir "backend\bin"
if (!(Test-Path $binDir)) {
    New-Item -ItemType Directory -Path $binDir -Force | Out-Null
}

# 2. Build Classpath
$libJars = (Get-ChildItem -Path (Join-Path $scriptDir "backend\lib\*.jar") | Select-Object -ExpandProperty FullName) -join ";"
$srcFiles = Get-ChildItem -Path (Join-Path $scriptDir "backend\src") -Recurse -Filter "*.java" | Select-Object -ExpandProperty FullName

Write-Host "[1/2] Compiling $($srcFiles.Count) Java Source Files..." -ForegroundColor Green
& javac -encoding UTF-8 -cp $libJars -d $binDir $srcFiles

Write-Host "[2/2] Starting CareerForge Server on http://localhost:8080 ..." -ForegroundColor Green
$runtimeCP = "$binDir;$libJars"
& java -cp $runtimeCP com.careerforge.CareerForgeApp
