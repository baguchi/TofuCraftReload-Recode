package baguchi.tofucraft.fluid;

import baguchi.tofucraft.registry.TofuBlocks;
import baguchi.tofucraft.registry.TofuItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;

public class SoysauceFluid extends WaterFluid {
	public SoysauceFluid(Properties properties) {
		super(properties);
	}

	@Override
	public ResourceKey<Item> getBucket() {
		return TofuItems.SOYSAUCE_BUCKET.key();
	}


	@Override
	public void animateTick(Level level, BlockPos pos, FluidState fluidState, RandomSource random) {
		if (!fluidState.isSource() && !isFalling(fluidState)) {
			if (random.nextInt(64) == 0) {
				level.playLocalSound((double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D, SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
			}
		}
	}

	@Override
	public BlockState createLegacyBlock(FluidState p_204527_1_) {
		return TofuBlocks.SOYSAUCE.get().defaultBlockState().setValue(LiquidBlock.LEVEL, Integer.valueOf(getLegacyLevel(p_204527_1_)));
	}

	@Override
	protected float getExplosionResistance() {
		return 100.0F;
	}
}
