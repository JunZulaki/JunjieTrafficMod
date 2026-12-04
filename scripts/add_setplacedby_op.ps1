$opBlocks = @(
    "GANTRYopentdBlock", "GANTRYopentlBlock", "GANTRYopentrBlock",
    "GANTRYopexit500Block", "GANTRYopexit200Block", "GANTRYopexitlBlock", "GANTRYopexitrBlock",
    "SIDEopentdBlock", "SIDEopentlBlock", "SIDEopentrBlock",
    "SIDEopexit500Block", "SIDEopexit200Block", "SIDEopexitlBlock", "SIDEopexitrBlock"
)
$base = "f:\MCreatorWorkspace\JunjieTrafficMod\src\main\java\mcscjunjie\junzulaki\trafficmod\block"

$requiredImports = @(
    "import net.minecraft.core.BlockPos;",
    "import net.minecraft.core.Direction;",
    "import net.minecraft.core.particles.ParticleTypes;",
    "import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;",
    "import net.minecraft.world.level.Level;",
    "import net.minecraft.world.level.block.entity.BlockEntity;",
    "import net.minecraft.world.level.block.state.BlockState;",
    "import net.minecraft.world.level.LevelAccessor;",
    "import net.minecraft.world.level.LevelReader;",
    "import net.minecraft.world.level.ServerLevelAccessor;",
    "import net.minecraft.world.level.LevelReader;",
    "import net.minecraft.world.level.ServerLevel;",
    "import net.minecraft.world.level.chunk.ChunkPos;",
    "import javax.annotation.Nullable;",
    "import net.minecraft.world.entity.LivingEntity;",
    "import net.minecraft.world.item.ItemStack;"
)

$setPlacedBy = @"

	@Override
	public void setPlacedBy(Level world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
		super.setPlacedBy(world, pos, state, placer, stack);
		if (placer == null || world.isClientSide())
			return;
		Direction back = state.getValue(FACING).getOpposite();
		String dirText = switch (back) {
			case NORTH -> "北";
			case SOUTH -> "南";
			case WEST -> "西";
			case EAST -> "东";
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

$utf8NoBom = New-Object System.Text.UTF8Encoding $false

$count = 0
foreach ($name in $opBlocks) {
    $file = Join-Path $base "$name.java"
    if (-not (Test-Path $file)) { Write-Host "SKIP (not found): $name"; continue }
    $text = [System.IO.File]::ReadAllText($file, [System.Text.Encoding]::UTF8)
    
    # Skip if already has setPlacedBy
    if ($text -match 'public void setPlacedBy') { Write-Host "SKIP (already has setPlacedBy): $name"; continue }

    # Add missing imports
    $existingImports = [regex]::Matches($text, 'import\s+[^;]+;') | ForEach-Object { $_.Value }
    $insertAfterLastImport = $true
    $modified = $text
    foreach ($imp in $requiredImports) {
        if ($existingImports -notcontains $imp) {
            # Insert this import after the last existing import
            $lastImportPattern = '(import\s+[^;]+;)'
            $m = [regex]::Match($modified, $lastImportPattern, [System.Text.RegularExpressions.RegexOptions]::RightToLeft)
            if ($m.Success) {
                # Insert after the matched import
                $insertPos = $m.Index + $m.Length
                $modified = $modified.Substring(0, $insertPos) + "`n$imp" + $modified.Substring($insertPos)
            }
        }
    }

    # Add setPlacedBy before the last closing brace
    $lastBrace = $modified.LastIndexOf('}')
    if ($lastBrace -ge 0) {
        $modified = $modified.Substring(0, $lastBrace) + $setPlacedBy + "`n}" + $modified.Substring($lastBrace + 1)
        [System.IO.File]::WriteAllText($file, $modified, $utf8NoBom)
        Write-Host "OK: $name"
        $count++
    } else {
        Write-Host "FAIL (no closing brace): $name"
    }
}
Write-Host "`nTotal updated: $count / $($opBlocks.Count)"
