# SECRET FACILITY - CLIENT INSTALLER
# Minecraft 1.21.1 / NeoForge

$ErrorActionPreference = "Stop"

$PackUrl = "https://github.com/RockyRoadGames/Secret-Facility/raw/refs/heads/main/Redstone%20idk%201.0.0.mrpack"
$PackPath = Join-Path $env:USERPROFILE "Downloads\Secret Facility\Secret-Facility-1.0.0.mrpack"

Write-Host "============================================================" -ForegroundColor Cyan
Write-Host "        ROCKYROADGAMEZ SECRET FACILITY INSTALLER" -ForegroundColor Cyan
Write-Host "============================================================" -ForegroundColor Cyan
Write-Host "Minecraft 1.21.1 / NeoForge" -ForegroundColor Gray
Write-Host ""

New-Item -ItemType Directory -Path (Split-Path $PackPath) -Force | Out-Null

Write-Host "Downloading the Secret Facility modpack..." -ForegroundColor Cyan
Invoke-WebRequest -Uri $PackUrl -OutFile $PackPath -UseBasicParsing

Write-Host "Download complete." -ForegroundColor Green
Write-Host "Opening the .mrpack so Modrinth App can import it..." -ForegroundColor Cyan
Start-Process -FilePath $PackPath

Write-Host ""
Write-Host "Import the pack in Modrinth App, then launch it." -ForegroundColor Green
Write-Host "Minecraft: 1.21.1 / NeoForge" -ForegroundColor Gray
Write-Host ""
Read-Host "Press Enter to close"
