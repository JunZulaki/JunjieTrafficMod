$base = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\java\mcscjunjie\junzulaki\trafficmod\block"
$files = @("SIDEcross1Block.java","SIDEcross2Block.java","SIDEcross3Block.java","SIDEcross4Block.java")
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

# Required imports with correct 1.20.1 paths
$extraImports = @(
    "import net.minecraft.server.level.ServerLevel;",
    "import net.minecraft.world.level.ChunkPos;"
)

$setPlacedBy = @"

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
foreach ($name in $files) {
    $file = Join-Path $base $name
    if (-not (Test-Path $file)) { Write-Host "SKIP: $name not found"; continue }
    $text = [System.IO.File]::ReadAllText($file, [System.Text.Encoding]::UTF8)
    
    if ($text -match 'public void setPlacedBy') { Write-Host "SKIP (already has): $name"; continue }

    # Add missing imports
    $existingImports = [regex]::Matches($text, 'import\s+[^;]+;') | ForEach-Object { $_.Value }
    foreach ($imp in $extraImports) {
        if ($existingImports -notcontains $imp) {
            $m = [regex]::Match($text, '(import\s+[^;]+;)', [System.Text.RegularExpressions.RegexOptions]::RightToLeft)
            if ($m.Success) {
                $insertPos = $m.Index + $m.Length
                $text = $text.Substring(0, $insertPos) + "`n$imp" + $text.Substring($insertPos)
            }
        }
    }

    # Also check for Direction/Level/BlockPos/BlockEntity imports needed
    $required = @(
        "import net.minecraft.core.Direction;",
        "import net.minecraft.world.level.Level;",
        "import net.minecraft.core.BlockPos;",
        "import net.minecraft.world.level.block.entity.BlockEntity;",
        "import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;",
        "import net.minecraft.world.entity.LivingEntity;",
        "import net.minecraft.world.item.ItemStack;",
        "import javax.annotation.Nullable;"
    )
    foreach ($imp in $required) {
        if ($text -notmatch [regex]::Escape($imp)) {
            $m = [regex]::Match($text, '(import\s+[^;]+;)', [System.Text.RegularExpressions.RegexOptions]::RightToLeft)
            if ($m.Success) {
                $insertPos = $m.Index + $m.Length
                $text = $text.Substring(0, $insertPos) + "`n$imp" + $text.Substring($insertPos)
            }
        }
    }

    # Insert setPlacedBy before final }
    $lastBrace = $text.LastIndexOf('}')
    if ($lastBrace -ge 0) {
        $text = $text.Substring(0, $lastBrace) + $setPlacedBy + "`n}" + $text.Substring($lastBrace + 1)
        [System.IO.File]::WriteAllText($file, $text, $utf8NoBom)
        Write-Host "OK: $name"
        $count++
    } else {
        Write-Host "FAIL (no closing brace): $name"
    }
}
Write-Host "Done. $count / $($files.Count) updated."
