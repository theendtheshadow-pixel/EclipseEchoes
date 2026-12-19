param(
    [Parameter(Mandatory = $true)]
    [string]$GameDir
)

$ErrorActionPreference = "Stop"
$GameDir = [System.IO.Path]::GetFullPath($GameDir)

if (-not (Test-Path -LiteralPath $GameDir -PathType Container)) {
    throw "Game directory does not exist: $GameDir"
}

$modsDir = Join-Path $GameDir "mods"
New-Item -ItemType Directory -Path $modsDir -Force | Out-Null

# Pinned Blockpilot release for Minecraft 1.20.1 Forge (CurseForge file ID 10120764).
$jarName = "blockpilot-1.7.0-1.20.1-forge.jar"
$target = Join-Path $modsDir $jarName
$url = "https://www.cursemaven.com/curse/maven/blockpilot-1778878/10120764/blockpilot-1778878-10120764.jar"

if (Test-Path -LiteralPath $target) {
    Write-Host "Already installed: $target"
    exit 0
}

$temp = Join-Path $env:TEMP $jarName
Write-Host "Downloading Blockpilot 1.7.0 for Forge 1.20.1..."
Invoke-WebRequest -Uri $url -OutFile $temp

# Validate downloaded file is a ZIP/JAR container before copying.
$stream = [System.IO.File]::OpenRead($temp)
try {
    $bytes = New-Object byte[] 4
    [void]$stream.Read($bytes, 0, 4)
    $signature = [System.BitConverter]::ToString($bytes)
    if ($signature -ne "50-4B-03-04") {
        throw "Downloaded file is not a valid JAR/ZIP (signature $signature). Check the download URL."
    }
}
finally {
    $stream.Dispose()
}

Copy-Item -LiteralPath $temp -Destination $target
Write-Host "Installed Blockpilot to: $target"
Write-Host "Next: launch the Forge instance once; Blockpilot creates its local MCP launcher under '$GameDir\blockpilot'."
