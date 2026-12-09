package baguchi.tofucraft.fluid;

import baguchi.tofucraft.registry.TofuBlocks;
import baguchi.tofucraft.registry.TofuItems;
import baguchi.tofucraft.registry.TofuParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import org.jetbrains.annotations.Nullable;

public class SoyMilkFluid extends WaterFluid {

	public SoyMilkFluid(Properties properties) {
		super(properties);
	}

	@Override
	public ResourceKey<Item> getBucket() {
		return TofuItems.SOYMILK_BUCKET.key();
	}

	@Nullable
	@Override
	public ParticleOptions getDripParticle() {
		return (net.minecraft.core.particles.ParticleOptions) TofuParticleTypes.DRIP_SOYMILK_HANG.get();
	}


	@Override
	public void animateTick(Level level, BlockPos blockPos, FluidState fluidState, RandomSource randomSource) {
		if (!fluidState.isSource() && !isFalling(fluidState)) {
			if (randomSource.nextInt(64) == 0) {
				level.playLocalSound((double) blockPos.getX() + 0.5D, (double) blockPos.getY() + 0.5D, (double) blockPos.getZ() + 0.5D, SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS, randomSource.nextFloat() * 0.25F + 0.75F, randomSource.nextFloat() + 0.5F, false);
			}
		}
		if (fluidState.isSource()) {
			if (randomSource.nextInt(5) == 0) {
				boolean flag = level.getBlockState(blockPos.below()).isSolid() && level.getBlockState(blockPos.below(2)).is(BlockTags.FIRE);
				boolean flag2 = level.getBlockState(blockPos.below()).isSolid() && level.getBlockState(blockPos.below(2)).isSolid() && level.getBlockState(blockPos.below(3)).is(BlockTags.FIRE);

				if (flag) {
					level.addParticle(ParticleTypes.BUBBLE_POP, blockPos.getX() + randomSource.nextFloat(), (double) blockPos.getY() + 0.95F + randomSource.nextFloat() * 0.1F, (double) blockPos.getZ() + randomSource.nextFloat(), 0, 0, 0);
					level.playLocalSound((double) blockPos.getX() + 0.5D, (double) blockPos.getY() + 0.5D, (double) blockPos.getZ() + 0.5D, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.BLOCKS, randomSource.nextFloat() * 0.25F + 0.75F, randomSource.nextFloat() + 0.5F, false);
				}

				if (flag2) {
					level.addParticle(ParticleTypes.WHITE_SMOKE, blockPos.getX() + randomSource.nextFloat(), (double) blockPos.getY() + 0.95F + randomSource.nextFloat() * 0.1F, (double) blockPos.getZ() + randomSource.nextFloat(), 0, 0, 0);
				}
			}
		}
	}

	@Override
	protected void randomTick(ServerLevel level, BlockPos blockPos, FluidState fluidState, RandomSource randomSource) {
		if (!level.isClientSide()) {
			if (randomSource.nextInt(4) == 0) {
				if (level.getBlockState(blockPos.above()).isAir() && level.getBlockState(blockPos.below()).isSolid() && level.getBlockState(blockPos.below(2)).is(BlockTags.FIRE)) {
					level.setBlock(blockPos.above(), TofuBlocks.YUBA.get().defaultBlockState(), 3);
				}
			}
		}
	}

	@Override
	public BlockState createLegacyBlock(FluidState p_204527_1_) {
		return TofuBlocks.SOYMILK.get().defaultBlockState().setValue(LiquidBlock.LEVEL, Integer.valueOf(getLegacyLevel(p_204527_1_)));
	}

	@Override
	protected float getExplosionResistance() {
		return 100.0F;
	}
}
