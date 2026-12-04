$base = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\java\mcscjunjie\junzulaki\trafficmod\block"
$files = @("SIDEcross1Block.java","SIDEcross2Block.java","SIDEcross3Block.java","SIDEcross4Block.java")
$utf8NoBom = New-Object System.Text.UTF8Encoding $false
foreach ($name in $files) {
    $file = Join-Path $base $name
    $t = [System.IO.File]::ReadAllText($file, [System.Text.Encoding]::UTF8)
    $t = $t.Replace('putString("SignText1", dirText)', 'putString("SignTextDirection", dirText)')
    [System.IO.File]::WriteAllText($file, $t, $utf8NoBom)
    Write-Host "OK: $name"
}
Write-Host "Done."
