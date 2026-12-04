$enFile = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\resources\assets\junjietrafficmod\lang\en_us.json"
$zhFile = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\resources\assets\junjietrafficmod\lang\zh_cn.json"

# Just copy en_us to zh_cn byte-for-byte (same UTF-8 content, block names are correct Chinese in en_us)
$content = [System.IO.File]::ReadAllText($enFile, [System.Text.Encoding]::UTF8)
$utf8NoBom = New-Object System.Text.UTF8Encoding $false
[System.IO.File]::WriteAllText($zhFile, $content, $utf8NoBom)

# Verify
$zhText = [System.IO.File]::ReadAllText($zhFile, [System.Text.Encoding]::UTF8)
$total = [regex]::Matches($zhText, '^\s+"', [System.Text.RegularExpressions.RegexOptions]::Multiline).Count
Write-Host "zh_cn.json now has ~$total entries (copied from en_us.json)"

Write-Host ""
Write-Host "Block name spot-check:"
foreach ($sample in @("gantry_longstraight", "gantr_ymwater", "cesuahead", "diaotounow", "cesulength", "gantr_yxjfm", "ah", "direction_2")) {
    $keyMatch = [regex]::Match($zhText, '"block\.junjietrafficmod\.' + [regex]::Escape($sample) + '":\s*"([^"]*)"')
    $val = if ($keyMatch.Success) { $keyMatch.Groups[1].Value } else { "NOT FOUND" }
    Write-Host "  $sample -> $val"
}
