$base = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\java\mcscjunjie\junzulaki\trafficmod\block"
$files = Get-ChildItem $base -Filter "*op*Block.java" | Where-Object { $_.Name -match '^(GANTRY|SIDE)op' }

$utf8Bom = New-Object System.Text.UTF8Encoding $true  # with BOM so PS5 + javac both happy
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$correctSwitch = @"

	@Override
	public void setPlacedBy(Level world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
		super.setPlacedBy(world, pos, state, placer, stack);
		if (placer == null || world.isClientSide())
			return;
		Direction back = state.getValue(FACING).getOpposite();
		String dirText = switch (back) {
			case NORTH -> "\u5317";
			case SOUTH -> "\u5357";
			case WEST  -> "\u897F";
			case EAST  -> "\u4E1C";
			default -> "";
		};
		if (dirText.isEmpty())
			return;
		BlockEntity be = world.getBlockEntity(pos);
		if (be == null)
			return;
		be.getPersistentData().putString("SignText1", dirText);
		be.setChanged();
		ClientboundBlockEntityDataPacket packet = ClientboundBlockEntityDataPacket.create(be);
		((ServerLevel) world).getChunkSource().chunkMap.getPlayers(new ChunkPos(pos), false)
				.forEach(viewer -> viewer.connection.send(packet));
	}
"@

$count = 0
foreach ($f in $files) {
    $text = [System.IO.File]::ReadAllText($f.FullName, [System.Text.Encoding]::UTF8)
    
    # Remove old broken setPlacedBy method (the whole @Override...} block before last closing brace)
    # Strategy: find and remove the old block by locating markers
    $pattern = "(?s)\n\t@Override\n\tpublic void setPlacedBy\(Level world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack\) \{.*?\n\t\}\n\}"
    if ([regex]::IsMatch($text, $pattern)) {
        $text = [regex]::Replace($text, $pattern, "`n}")
    } else {
        # Try more aggressive: find last occurrence of setPlacedBy and its closing brace
        $idx = $text.LastIndexOf('public void setPlacedBy')
        if ($idx -ge 0) {
            # Walk back to find @Override
            $atOverride = $text.LastIndexOf('@Override', $idx)
            if ($atOverride -ge 0) {
                # Find matching closing brace of the method
                $braceStart = $text.IndexOf('{', $idx)
                if ($braceStart -ge 0) {
                    $depth = 1
                    $i = $braceStart + 1
                    while ($i -lt $text.Length -and $depth -gt 0) {
                        if ($text[$i] -eq '{') { $depth++ }
                        elseif ($text[$i] -eq '}') { $depth-- }
                        $i++
                    }
                    # $i is now past the closing }
                    # Remove from @Override to $i
                    $text = $text.Substring(0, $atOverride) + $text.Substring($i)
                }
            }
        }
    }
    
    # Also clean up duplicate imports that were added
    $text = [regex]::Replace($text, '(?m)^import net\.minecraft\.world\.level\.LevelReader;\r?\n', '')
    
    # Now insert correct setPlacedBy before final closing brace
    $lastBrace = $text.LastIndexOf('}')
    if ($lastBrace -ge 0) {
        $text = $text.Substring(0, $lastBrace) + $correctSwitch + "`n}" + $text.Substring($lastBrace + 1)
        [System.IO.File]::WriteAllText($f.FullName, $text, $utf8NoBom)
        Write-Host "OK: $($f.Name)"
        $count++
    } else {
        Write-Host "FAIL: $($f.Name)"
    }
}
Write-Host "`nTotal: $count / $($files.Count)"
