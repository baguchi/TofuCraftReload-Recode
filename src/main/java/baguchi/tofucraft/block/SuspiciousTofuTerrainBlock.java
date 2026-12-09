package baguchi.tofucraft.block;

import baguchi.tofucraft.registry.TofuBlocks;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.BrushableBlock;

public class SuspiciousTofuTerrainBlock extends BrushableBlock {
	public SuspiciousTofuTerrainBlock(Properties properties) {
		super(TofuBlocks.TOFU_TERRAIN.get(), SoundEvents.WOOL.hitSound().get().value(), SoundEvents.WOOL.breakSound().get().value(), properties);
	}
}
