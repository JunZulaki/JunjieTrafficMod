$mcreatorFile = "f:\MCreatorWorkspace\JunjieTrafficMod\junjietrafficmod.mcreator"
$text = [System.IO.File]::ReadAllText($mcreatorFile, [System.Text.Encoding]::UTF8)

# Extract en_us section (everything between "en_us": { and the next top-level key "zh_cn")
$enUsMatch = [regex]::Match($text, '"en_us"\s*:\s*\{', [System.Text.RegularExpressions.RegexOptions]::Singleline)
$zhCnMatch = [regex]::Match($text, '"zh_cn"\s*:\s*\{', [System.Text.RegularExpressions.RegexOptions]::Singleline)

if (-not $enUsMatch.Success -or -not $zhCnMatch.Success) {
    Write-Host "FAIL: cannot locate en_us/zh_cn sections"
    exit 1
}

$enUsStart = $enUsMatch.Index + $enUsMatch.Length
$zhCnStart = $zhCnMatch.Index

# Extract en_us block entries (all "block.junjietrafficmod.xxx": "value" within en_us section)
$enUsSection = $text.Substring($enUsStart, $zhCnStart - $enUsStart)
$enBlockMatches = [regex]::Matches($enUsSection, '("block\.junjietrafficmod\.[^"]+")\s*:\s*"([^"]*)"')
$enBlockMap = @{}
foreach ($m in $enBlockMatches) {
    $enBlockMap[$m.Groups[1].Value] = $m.Groups[2].Value
}
Write-Host "Extracted $($enBlockMap.Count) block entries from en_us section"

# Extract zh_cn section
# Find end of zh_cn: locate the next top-level key at same indentation (the "}" closing brace at zh_cn level)
# Strategy: find matching close brace for zh_cn's open brace
$zhOpenBraceIdx = $zhCnMatch.Index + $zhCnMatch.Length - 1  # position of '{'
$depth = 1
$i = $zhOpenBraceIdx + 1
while ($i -lt $text.Length -and $depth -gt 0) {
    if ($text[$i] -eq '{') { $depth++ }
    elseif ($text[$i] -eq '}') { $depth-- }
    $i++
}
$zhCnEnd = $i  # position right after closing '}'
$zhCnSection = $text.Substring($zhCnMatch.Index, $zhCnEnd - $zhCnMatch.Index)

# Now replace all block entries within zh_cn section with values from en_us
$zhCnNew = $zhCnSection
$replaceCount = 0
foreach ($key in $enBlockMap.Keys) {
    $oldPattern = '(' + [regex]::Escape($key) + '\s*:\s*)"[^"]*"'
    $newVal = '"' + $enBlockMap[$key] + '"'
    $newSection = [regex]::Replace($zhCnNew, $oldPattern, { param($m) $m.Groups[1].Value + $newVal })
    if ($newSection -ne $zhCnNew) {
        $replaceCount++
        $zhCnNew = $newSection
    }
}
Write-Host "Replaced $replaceCount block entries in zh_cn section"

# Also verify: check for zh_cn block entries that DON'T exist in en_us (orphans in zh_cn)
$zhBlockMatches = [regex]::Matches($zhCnSection, '"(block\.junjietrafficmod\.[^"]+")\s*:\s*"([^"]*)"')
$zhOrphans = 0
foreach ($m in $zhBlockMatches) {
    if (-not $enBlockMap.ContainsKey($m.Groups[1].Value)) {
        Write-Host "  ORPHAN in zh_cn: $($m.Groups[1].Value) = $($m.Groups[2].Value)"
        $zhOrphans++
    }
}
Write-Host "Orphan zh_cn block entries: $zhOrphans"

# Replace zh_cn section in the full text
$newText = $text.Substring(0, $zhCnMatch.Index) + $zhCnNew + $text.Substring($zhCnEnd)

# Write back
$utf8NoBom = New-Object System.Text.UTF8Encoding $false
[System.IO.File]::WriteAllText($mcreatorFile, $newText, $utf8NoBom)

Write-Host ""
Write-Host "=== Verify: spot-check ==="
$recheck = [System.IO.File]::ReadAllText($mcreatorFile, [System.Text.Encoding]::UTF8)
foreach ($sample in @("diaotouahead", "diaotounow", "cesuahead", "cesulength", "gantry_longstraight", "gantr_ymwater", "miniexitr_300", "sid_eopexit_500")) {
    # Find zh_cn value
    $pattern = '"zh_cn"[\s\S]*?"' + [regex]::Escape("block.junjietrafficmod.$sample") + '"\s*:\s*"([^"]*)"'
    $m = [regex]::Match($recheck, $pattern)
    $val = if ($m.Success) { $m.Groups[1].Value } else { "NOT FOUND" }
    Write-Host "  zh_cn $sample -> $val"
}
Write-Host ""
Write-Host "Done. Also syncing zh_cn.json from en_us.json..."

# Also sync the actual zh_cn.json for good measure
$enJsonFile = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\resources\assets\junjietrafficmod\lang\en_us.json"
$zhJsonFile = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\resources\assets\junjietrafficmod\lang\zh_cn.json"
$enJson = [System.IO.File]::ReadAllText($enJsonFile, [System.Text.Encoding]::UTF8)
[System.IO.File]::WriteAllText($zhJsonFile, $enJson, $utf8NoBom)
Write-Host "zh_cn.json also synced from en_us.json"
