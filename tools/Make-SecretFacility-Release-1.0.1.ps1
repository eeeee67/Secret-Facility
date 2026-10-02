
$ErrorActionPreference = "Stop"

# Windows PowerShell 5.1 may default to older TLS versions.
# Modrinth requires modern HTTPS, so force TLS 1.2 for the API calls.
if ($PSVersionTable.PSVersion.Major -le 5) {
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
}

$Repo = "RockyRoadGames/Secret-Facility"
$Branch = "release-installer-v1.0.1"
$Version = "1.0.1"
$Root = (git rev-parse --show-toplevel).Trim()
$PackPath = Join-Path $Root "Secret-Facility-1.0.1.mrpack"

$ServerMods = "C:\MinecraftServer\SecretFacility\mods"
$ClientMods = Join-Path $env:APPDATA "ModrinthApp\profiles\Redstone idk\mods"
$ClientConfig = Join-Path $env:APPDATA "ModrinthApp\profiles\Redstone idk\config"

$ExcludedNames = @(
    "servercore",
    "spark"
)

$Headers = @{
    "User-Agent" = "RockyRoadGamez-Secret-Facility/1.0.1"
    "Accept" = "application/json"
}

function Get-Json([string]$Url) {
    return Invoke-RestMethod -Uri $Url -Headers $Headers -TimeoutSec 60
}

function Get-Hash([string]$Path, [string]$Algorithm) {
    return (Get-FileHash -LiteralPath $Path -Algorithm $Algorithm).Hash.ToLowerInvariant()
}

function Is-Excluded([string]$Name) {
    foreach ($x in $ExcludedNames) {
        if ($Name -match [regex]::Escape($x)) {
            return $true
        }
    }
    return $false
}

function Get-ModrinthMatch([string]$Path) {
    $sha1 = Get-Hash $Path "SHA1"
    $fileName = Split-Path $Path -Leaf
    $url = "https://api.modrinth.com/v2/version_file/$sha1?algorithm=sha1"

    # First try the exact file hash. This is the most reliable method.
    try {
        $response = Get-Json $url

        if ($response.files) {
            $version = $response
        }
        elseif ($response.version_id) {
            $version = Get-Json "https://api.modrinth.com/v2/version/$($response.version_id)"
        }
        elseif ($response.id -and $response.dependencies -ne $null) {
            $version = $response
        }
        else {
            $version = $null
        }

        if ($version -and $version.files) {
            $file = @($version.files | Where-Object {
                $_.hashes.sha1 -and $_.hashes.sha1.ToLowerInvariant() -eq $sha1
            }) | Select-Object -First 1

            if (-not $file) {
                $file = @($version.files | Where-Object {
                    $_.filename -eq $fileName
                }) | Select-Object -First 1
            }

            if ($file) {
                return [PSCustomObject]@{
                    Version = $version
                    File = $file
                    Sha1 = $sha1
                    Sha512 = Get-Hash $Path "SHA512"
                    LocalPath = $Path
                }
            }
        }
    }
    catch {
        # Fall through to filename/project lookup below.
    }

    # The exact server JAR may have been downloaded from CurseForge or another
    # source, so its hash can differ from the Modrinth copy even when the mod
    # and version are the same. Search Modrinth for the exact filename/project.
    try {
        $query = [Uri]::EscapeDataString(([IO.Path]::GetFileNameWithoutExtension($Path)))
        $search = Get-Json "https://api.modrinth.com/v2/search?query=$query&limit=10"

        foreach ($hit in @($search.hits)) {
            if (-not $hit.project_id) {
                continue
            }

            $versionsUrl = "https://api.modrinth.com/v2/project/$($hit.project_id)/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D"
            $versions = Get-Json $versionsUrl

            foreach ($version in @($versions)) {
                foreach ($file in @($version.files)) {
                    if ($file.filename -eq $fileName) {
                        return [PSCustomObject]@{
                            Version = $version
                            File = $file
                            Sha1 = $sha1
                            Sha512 = Get-Hash $Path "SHA512"
                            LocalPath = $Path
                        }
                    }
                }
            }
        }
    }
    catch {
        return $null
    }

    return $null
}

function ClientEnv([string]$Environment) {
    switch ($Environment) {
        "server_only" { return "unsupported" }
        "server_only_client_optional" { return "optional" }
        default { return "required" }
    }
}

function ServerEnv([string]$Environment) {
    switch ($Environment) {
        "client_only" { return "unsupported" }
        "client_only_server_optional" { return "optional" }
        "singleplayer_only" { return "unsupported" }
        default { return "required" }
    }
}

if (-not (Test-Path $ServerMods)) {
    throw "Server mods folder not found: $ServerMods"
}

Write-Host "============================================" -ForegroundColor Cyan
Write-Host " SECRET FACILITY v1.0.1 RELEASE BUILDER" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

Set-Location $Root

if ((git remote get-url origin) -notmatch [regex]::Escape($Repo)) {
    throw "This script must be run from the RockyRoadGames/Secret-Facility repository."
}

if (((@(git status --porcelain) | ForEach-Object { $_.ToString() }) -join "`n").Trim()) {
    throw "Working tree has uncommitted changes. Commit/stash them before running this release builder."
}

git fetch origin main | Out-Host
git checkout main | Out-Host
git pull origin main | Out-Host
git checkout -B $Branch origin/main | Out-Host

$Stage = Join-Path $Root "_mrpack_stage"
New-Item $Stage -ItemType Directory -Force | Out-Null
New-Item (Join-Path $Stage "overrides") -ItemType Directory -Force | Out-Null
New-Item (Join-Path $Stage "overrides/mods") -ItemType Directory -Force | Out-Null

if (Test-Path $ClientConfig) {
    Write-Host "Copying current client configs..."
    New-Item (Join-Path $Stage "overrides/config") -ItemType Directory -Force | Out-Null
    Copy-Item (Join-Path $ClientConfig "*") (Join-Path $Stage "overrides/config") -Recurse -Force
}

# Server first: if a mod exists on both server and client, use the server's exact file.
$Candidates = [System.Collections.Generic.List[object]]::new()

foreach ($p in Get-ChildItem $ServerMods -Filter *.jar -File | Sort-Object Name) {
    if (-not (Is-Excluded $p.Name)) {
        $Candidates.Add([PSCustomObject]@{
            Path = $p.FullName
            Source = "server"
            Key = $p.Name
        })
    }
}

if (Test-Path $ClientMods) {
    foreach ($p in Get-ChildItem $ClientMods -Filter *.jar -File | Sort-Object Name) {
        if (-not (Is-Excluded $p.Name)) {
            if (-not ($Candidates | Where-Object { $_.Key -eq $p.Name })) {
                $Candidates.Add([PSCustomObject]@{
                    Path = $p.FullName
                    Source = "client"
                    Key = $p.Name
                })
            }
        }
    }
}

Write-Host "Found $($Candidates.Count) client/server candidate JARs."

$Entries = [ordered]@{}
$SeenVersions = @{}
$Embedded = @()
$UnresolvedServer = @()

function Add-Version([object]$Match, [string]$PathName, [bool]$AllowEmbed) {
    $version = $Match.Version
    $file = $Match.File
    $envName = if ($version.environment) { $version.environment } else { "client_and_server" }

    $clientSide = ClientEnv $envName
    $serverSide = ServerEnv $envName

    if ($clientSide -eq "unsupported") {
        return
    }

    $entryPath = "mods/$PathName"

    if ($Entries.Contains($entryPath)) {
        return
    }

    $Entries[$entryPath] = [ordered]@{
        path = $entryPath
        hashes = [ordered]@{
            sha1 = $file.hashes.sha1
            sha512 = $file.hashes.sha512
        }
        env = [ordered]@{
            client = $clientSide
            server = $serverSide
        }
        downloads = @($file.url)
        fileSize = [int64]$file.size
    }

    if ($version.id) {
        $SeenVersions[$version.id] = $true
    }
}

foreach ($candidate in $Candidates) {
    Write-Host "Resolving $([IO.Path]::GetFileName($candidate.Path)) ..." -NoNewline
    $match = Get-ModrinthMatch $candidate.Path

    if ($match) {
        Add-Version $match ([IO.Path]::GetFileName($candidate.Path)) $false
        Write-Host " OK" -ForegroundColor Green
    }
    else {
        if ($candidate.Source -eq "server") {
            $UnresolvedServer += $candidate
            Write-Host " FAILED (server file)" -ForegroundColor Red
        }
        else {
            $dest = Join-Path $Stage ("overrides/mods/" + [IO.Path]::GetFileName($candidate.Path))
            Copy-Item $candidate.Path $dest -Force
            $Embedded += [IO.Path]::GetFileName($candidate.Path)
            Write-Host " bundled locally" -ForegroundColor Yellow
        }
    }
}

if ($UnresolvedServer.Count -gt 0) {
    Write-Host ""
    Write-Host "These server JARs could not be resolved from Modrinth (including filename fallback)." -ForegroundColor Red
    $UnresolvedServer | ForEach-Object { Write-Host (" - " + [IO.Path]::GetFileName($_.Path)) -ForegroundColor Red }
    throw "Cannot safely build v1.0.1 until unresolved server mods are identified."
}

# Pull required Modrinth dependencies recursively.
$Queue = [System.Collections.Generic.Queue[object]]::new()

foreach ($path in @($Entries.Keys)) {
    # Entries added from local files all came from a resolved version above.
    # Re-querying by hash is inexpensive and lets us walk exact dependency versions.
    $hash = $Entries[$path].hashes.sha1
    try {
        $versionInfo = Get-Json "https://api.modrinth.com/v2/version_file/$hash?algorithm=sha1"
        if ($versionInfo.id) {
            $Queue.Enqueue($versionInfo)
        }
        elseif ($versionInfo.version_id) {
            $Queue.Enqueue((Get-Json "https://api.modrinth.com/v2/version/$($versionInfo.version_id)"))
        }
    }
    catch {}
}

$ProcessedDependencyVersions = @{}

while ($Queue.Count -gt 0) {
    $v = $Queue.Dequeue()
    if (-not $v) { continue }

    $vid = $v.id
    if ($vid -and $ProcessedDependencyVersions.ContainsKey($vid)) {
        continue
    }
    if ($vid) { $ProcessedDependencyVersions[$vid] = $true }

    foreach ($dep in @($v.dependencies)) {
        if ($dep.dependency_type -ne "required") {
            continue
        }
        if (-not $dep.version_id) {
            continue
        }

        try {
            $dv = Get-Json "https://api.modrinth.com/v2/version/$($dep.version_id)"
            $denv = if ($dv.environment) { $dv.environment } else { "client_and_server" }

            if ((ClientEnv $denv) -eq "unsupported") {
                continue
            }

            $jar = @($dv.files | Where-Object { $_.filename -match "\.jar$" } | Sort-Object primary -Descending) | Select-Object -First 1
            if (-not $jar) { continue }

            $name = $jar.filename
            if (-not $Entries.Contains("mods/$name")) {
                $Entries["mods/$name"] = [ordered]@{
                    path = "mods/$name"
                    hashes = [ordered]@{
                        sha1 = $jar.hashes.sha1
                        sha512 = $jar.hashes.sha512
                    }
                    env = [ordered]@{
                        client = (ClientEnv $denv)
                        server = (ServerEnv $denv)
                    }
                    downloads = @($jar.url)
                    fileSize = [int64]$jar.size
                }
            }

            if ($dv.id) {
                $Queue.Enqueue($dv)
            }
        }
        catch {}
    }
}

$Manifest = [ordered]@{
    formatVersion = 1
    game = "minecraft"
    versionId = $Version
    name = "RockyroadGamez Secret Facility"
    summary = "Secret Facility Minecraft 1.21.1 NeoForge client pack."
    files = @($Entries.Values)
    dependencies = [ordered]@{
        minecraft = "1.21.1"
        neoforge = "21.1.252"
    }
}

$ManifestPath = Join-Path $Stage "modrinth.index.json"
$Manifest | ConvertTo-Json -Depth 20 | Set-Content $ManifestPath -Encoding UTF8

if (Test-Path $PackPath) {
    Remove-Item $PackPath -Force
}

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
Write-Host "Manifest mods: $($Entries.Count)" -ForegroundColor Green
Write-Host "Bundled custom/client-only files: $($Embedded.Count)" -ForegroundColor Green
Write-Host "============================================" -ForegroundColor Green

if ((Get-Item $PackPath).Length -ge 90MB) {
    throw "The .mrpack is $PackSizeMB MB. It is too close to GitHub's 100 MB repository file limit. The release was NOT pushed."
}

Copy-Item $PackPath (Join-Path $Root "Secret-Facility-1.0.1.mrpack") -Force

git add "Secret-Facility-1.0.1.mrpack"
git commit -m "Prepare Secret Facility v1.0.1 client pack" | Out-Host
git push -u origin $Branch | Out-Host

Write-Host ""
Write-Host "Release branch pushed. Waiting for GitHub Actions..." -ForegroundColor Cyan

$runId = $null
for ($i = 0; $i -lt 40; $i++) {
    Start-Sleep -Seconds 3
    $runId = gh run list --repo $Repo --workflow release-installer-v1.0.1.yml --branch $Branch --limit 1 --json databaseId,status --jq '.[0].databaseId' 2>$null
    if ($runId) { break }
}

if (-not $runId) {
    throw "GitHub Actions run was not found."
}

gh run watch $runId --repo $Repo

Write-Host ""
Write-Host "============================================" -ForegroundColor Green
Write-Host "Secret Facility v1.0.1 release:" -ForegroundColor Green
gh release view v1.0.1 --repo $Repo
Write-Host "============================================" -ForegroundColor Green
gh release view v1.0.1 --repo $Repo --web
