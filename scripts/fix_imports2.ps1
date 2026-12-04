$base = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\java\mcscjunjie\junzulaki\trafficmod\block"
$files = Get-ChildItem $base -Filter "*op*Block.java" | Where-Object { $_.Name -match '^(GANTRY|SIDE)op' }
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

foreach ($f in $files) {
    $text = [System.IO.File]::ReadAllText($f.FullName, [System.Text.Encoding]::UTF8)
    # Fix import paths
    $text = $text.Replace('import net.minecraft.world.level.ServerLevel;', 'import net.minecraft.server.level.ServerLevel;')
    $text = $text.Replace('import net.minecraft.world.level.chunk.ChunkPos;', 'import net.minecraft.world.level.ChunkPos;')
    [System.IO.File]::WriteAllText($f.FullName, $text, $utf8NoBom)
    Write-Host "OK: $($f.Name)"
}

# Also fix JunjiedebugCommand: remove redundant instanceof pattern (array already TunableLineStyle[])
$dbg = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\java\mcscjunjie\junzulaki\trafficmod\JunjiedebugCommand.java"
if (Test-Path $dbg) {
    $t = [System.IO.File]::ReadAllText($dbg, [System.Text.Encoding]::UTF8)
    # Replace the instanceof pattern with direct cast
    $old = 'if (TextEngine.OPLS_T[id] instanceof TextEngine.TunableLineStyle ts) {'
    $new = 'if (TextEngine.OPLS_T[id] != null) { TextEngine.TunableLineStyle ts = TextEngine.OPLS_T[id];'
    $t = $t.Replace($old, $new)
    [System.IO.File]::WriteAllText($dbg, $t, $utf8NoBom)
    Write-Host "OK: JunjiedebugCommand.java"
}

Write-Host "Done."
