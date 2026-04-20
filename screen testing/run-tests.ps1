$ErrorActionPreference = "Stop"
$ProjectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path

function Find-JavaHome {
    if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME\bin\java.exe")) {
        return $env:JAVA_HOME
    }
    foreach ($base in @(
        "C:\Program Files\Java",
        "C:\Program Files\Eclipse Adoptium",
        "C:\Program Files\Microsoft",
        "$env:LOCALAPPDATA\Programs\Eclipse Adoptium"
    )) {
        if (-not (Test-Path $base)) { continue }
        Get-ChildItem $base -Directory -ErrorAction SilentlyContinue |
            Where-Object { $_.Name -match "jdk|jdk-" } |
            Sort-Object Name -Descending |
            ForEach-Object {
                if (Test-Path (Join-Path $_.FullName "bin\java.exe")) {
                    return $_.FullName
                }
            }
    }
    return $null
}

$mvn = "mvn"
$bundled = Join-Path $ProjectRoot "tools\apache-maven-3.9.6\bin\mvn.cmd"
if (Test-Path $bundled) {
    $mvn = $bundled
}

$jdk = Find-JavaHome
if (-not $jdk) {
    Write-Error "Установите JDK 17+ и задайте JAVA_HOME, либо добавьте java в PATH."
}
$env:JAVA_HOME = $jdk
Write-Host "JAVA_HOME=$jdk"
Write-Host "Maven: $mvn"

$pom = Join-Path $ProjectRoot "pom.xml"
& $mvn -f $pom @args
