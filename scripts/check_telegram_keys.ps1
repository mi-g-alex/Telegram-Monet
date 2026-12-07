param(
    [string]$ThemeColorsUrl = "https://raw.githubusercontent.com/DrKLO/Telegram/master/TMessagesProj/src/main/java/org/telegram/ui/ActionBar/ThemeColors.java"
)

$ErrorActionPreference = "Stop"
$projectRoot = Split-Path -Parent $PSScriptRoot
$assetsDir = Join-Path $projectRoot "app\src\main\assets"

Write-Host "Fetching official ThemeColors.java from DrKLO/Telegram..."
$tc = Invoke-RestMethod -Uri $ThemeColorsUrl
$officialKeys = [regex]::Matches($tc, '"([A-Za-z0-9_]+)"') | ForEach-Object { $_.Groups[1].Value }

$ignoredOfficialKeys = @("wallpaperFileOffset")

foreach ($themeFile in @("monet_dark.attheme", "monet_light.attheme")) {
    $path = Join-Path $assetsDir $themeFile
    $presentKeys = [System.Collections.Generic.HashSet[string]]::new()
    foreach ($line in (Get-Content $path)) {
        $trimmed = $line.Trim()
        if ($trimmed -match "^([A-Za-z0-9_]+)=") {
            $k = $matches[1]
            [void]$presentKeys.Add($k)
            if ($k -match "^noGradient(.*)$") {
                [void]$presentKeys.Add("chat_outBubbleGradient$($matches[1])")
            }
        }
    }

    $missing = $officialKeys | Where-Object { $_ -notin $ignoredOfficialKeys -and -not $presentKeys.Contains($_) }
    Write-Host "[$themeFile] Active keys: $($presentKeys.Count) | Missing vs DrKLO/Telegram ($($officialKeys.Count) total): $($missing.Count)"
    if ($missing.Count -gt 0) {
        $missing | ForEach-Object { Write-Host "  - $_" -ForegroundColor Yellow }
    } else {
        Write-Host "  100% coverage of all themeable Telegram keys!" -ForegroundColor Green
    }
}
