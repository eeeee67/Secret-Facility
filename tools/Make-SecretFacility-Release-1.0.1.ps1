$ErrorActionPreference = "Stop"

if ($PSVersionTable.PSVersion.Major -le 5) {
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
}

$Repo = "RockyRoadGames/Secret-Facility"
$Branch = "release-installer-v1.0.1"
$Version = "1.0.1"

$Root = (git rev-parse --show-toplevel).Trim()

$ServerMods = "C:\MinecraftServer\SecretFacility\mods"
$ClientMods = Join-Path $env:APPDATA "ModrinthApp\profiles\Redstone idk\mods"
$ClientConfig = Join-Path $env:APPDATA "ModrinthApp\profiles\Redstone idk\config"

$BuildRoot = Join-Path $env:TEMP "SecretFacility-v1.0.1"
$Stage = Join-Path $BuildRoot "mrpack"
$PackPath = Join-Path $BuildRoot "Secret-Facility-1.0.1.mrpack"

$ExcludedNames = @(
    "servercore",
    "spark"
)

function Is-Excluded([string]$Name) {
    foreach ($x in $ExcludedNames) {
        if ($Name -match [regex]::Escape($x)) {
            return $true
        }
    }
    return $false
}

Write-Host "============================================" -ForegroundColor Cyan
Write-Host " SECRET FACILITY v1.0.1 RELEASE BUILDER" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

Set-Location $Root

if ((git remote get-url origin) -notmatch [regex]::Escape($Repo)) {
    throw "This script must be run from the RockyRoadGames/Secret-Facility repository."
}

$status = @(git status --porcelain | ForEach-Object { $_.ToString() })
if ((($status -join [Environment]::NewLine).Trim())) {
    throw "Working tree has uncommitted changes. Commit/stash them before running this release builder."
}

if (-not (Test-Path $ServerMods)) {
    throw "Server mods folder not found: $ServerMods"
}

if (-not (Test-Path $ClientMods)) {
    throw "Modrinth client mods folder not found: $ClientMods"
}

if (Test-Path $BuildRoot) {
    Remove-Item $BuildRoot -Recurse -Force
}

New-Item $Stage -ItemType Directory -Force | Out-Null
New-Item (Join-Path $Stage "overrides") -ItemType Directory -Force | Out-Null
New-Item (Join-Path $Stage "overrides/mods") -ItemType Directory -Force | Out-Null

Write-Host "Using the current Modrinth client profile as the client-pack source." -ForegroundColor Cyan

$ClientJarFiles = @(
    Get-ChildItem $ClientMods -Filter *.jar -File |
    Sort-Object Name |
    Where-Object { -not (Is-Excluded $_.Name) }
)

if ($ClientJarFiles.Count -eq 0) {
    throw "No client JARs were found in $ClientMods"
}

foreach ($jar in $ClientJarFiles) {
    Copy-Item $jar.FullName (Join-Path $Stage ("overrides/mods/" + $jar.Name)) -Force
}

Write-Host "Client mods bundled: $($ClientJarFiles.Count)" -ForegroundColor Green

if (Test-Path $ClientConfig) {
    Write-Host "Copying current client configs..." -ForegroundColor Cyan
    New-Item (Join-Path $Stage "overrides/config") -ItemType Directory -Force | Out-Null

    foreach ($item in Get-ChildItem $ClientConfig -Force) {
        Copy-Item $item.FullName (Join-Path $Stage ("overrides/config/" + $item.Name)) -Recurse -Force
    }
}

$ServerNames = @(
    Get-ChildItem $ServerMods -Filter *.jar -File |
    Where-Object { -not (Is-Excluded $_.Name) } |
    Select-Object -ExpandProperty Name
)

$ClientNameSet = @{}
foreach ($jar in $ClientJarFiles) {
    $ClientNameSet[$jar.Name] = $true
}

$MissingFromClient = @(
    $ServerNames | Where-Object { -not $ClientNameSet.ContainsKey($_) }
)

if ($MissingFromClient.Count -gt 0) {
    Write-Host ""
    Write-Host "Server mods not present in the client profile (left out intentionally):" -ForegroundColor Yellow
    $MissingFromClient | ForEach-Object {
        Write-Host (" - " + $_) -ForegroundColor Yellow
    }
}
else {
    Write-Host "All non-server-only server JARs are present in the client profile." -ForegroundColor Green
}

$Manifest = [ordered]@{
    formatVersion = 1
    game = "minecraft"
    versionId = $Version
    name = "RockyroadGamez Secret Facility"
    summary = "Secret Facility Minecraft 1.21.1 NeoForge client pack."
    files = @()
    dependencies = [ordered]@{
        minecraft = "1.21.1"
        neoforge = "21.1.252"
    }
}

$ManifestPath = Join-Path $Stage "modrinth.index.json"
$Manifest | ConvertTo-Json -Depth 20 | Set-Content $ManifestPath -Encoding UTF8

Add-Type -AssemblyName System.IO.Compression.FileSystem

[System.IO.Compression.ZipFile]::CreateFromDirectory(
    $Stage,
    $PackPath,
    [System.IO.Compression.CompressionLevel]::Optimal,
    $false
)

$PackSizeMB = [math]::Round((Get-Item $PackPath).Length / 1MB, 2)

Write-Host ""
Write-Host "============================================" -ForegroundColor Green
Write-Host "Built: $PackPath" -ForegroundColor Green
Write-Host "Pack size: $PackSizeMB MB" -ForegroundColor Green
Write-Host "Client mods: $($ClientJarFiles.Count)" -ForegroundColor Green
Write-Host "============================================" -ForegroundColor Green

Write-Host "Refreshing main branch..." -ForegroundColor Cyan
git fetch origin main | Out-Host
git checkout main | Out-Host
git pull origin main | Out-Host

Write-Host "Removing any previous v1.0.1 release/tag..." -ForegroundColor Yellow
gh release view v1.0.1 --repo $Repo *> $null
if ($LASTEXITCODE -eq 0) {
    gh release delete v1.0.1 --repo $Repo --yes --cleanup-tag | Out-Host
}
git push origin ":refs/tags/v1.0.1" 2>$null | Out-Host

Write-Host "Creating GitHub release v1.0.1 and uploading the client pack..." -ForegroundColor Cyan
gh release create v1.0.1 "$PackPath" --repo $Repo --title "Secret Facility v1.0.1" --notes "Updated Secret Facility 1.21.1 NeoForge client pack built from the current Modrinth client profile."

Write-Host "Preparing release branch..." -ForegroundColor Cyan
git checkout -B $Branch origin/main | Out-Host
git commit --allow-empty -m "Build Secret Facility v1.0.1 installer" | Out-Host
git push -u origin $Branch --force | Out-Host

Write-Host ""
Write-Host "Release branch pushed. Waiting for GitHub Actions..." -ForegroundColor Cyan

$runId = $null
for ($i = 0; $i -lt 40; $i++) {
    Start-Sleep -Seconds 3

    $candidate = gh run list --repo $Repo --workflow release-installer-v1.0.1.yml --branch $Branch --limit 1 --json databaseId,status --jq '.[0].databaseId' 2>$null

    if ($candidate) {
        $runId = $candidate.ToString().Trim()
        break
    }
}

if (-not $runId) {
    throw "GitHub Actions run was not found."
}

Write-Host "Watching installer build run $runId..." -ForegroundColor Cyan
gh run watch $runId --repo $Repo

Write-Host ""
Write-Host "============================================" -ForegroundColor Green
Write-Host "Secret Facility v1.0.1 release assets:" -ForegroundColor Green
gh release view v1.0.1 --repo $Repo
Write-Host "============================================" -ForegroundColor Green

Remove-Item $BuildRoot -Recurse -Force -ErrorAction SilentlyContinue
git checkout main | Out-Host

Write-Host ""
Write-Host "DONE: Secret Facility v1.0.1 is ready." -ForegroundColor Green
