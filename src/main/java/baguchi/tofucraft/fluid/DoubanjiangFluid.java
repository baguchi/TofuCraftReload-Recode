package baguchi.tofucraft.fluid;

import baguchi.tofucraft.registry.TofuBlocks;
import baguchi.tofucraft.registry.TofuItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.InsideBlockEffectType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;

public class DoubanjiangFluid extends WaterFluid {

	public DoubanjiangFluid(Properties properties) {
		super(properties);
	}

	@Override
	public ResourceKey<Item> getBucket() {
		return TofuItems.DOUBANJIANG_BUCKET.key();
	}


	@Override
	protected void entityInside(Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier) {
		effectApplier.apply(InsideBlockEffectType.CLEAR_FREEZE);
		effectApplier.runAfter(InsideBlockEffectType.CLEAR_FREEZE, this::lavaHurt);
	}

	public void lavaHurt(Entity entity) {
		if (!entity.fireImmune()) {
			Level var2 = entity.level();
			if (var2 instanceof ServerLevel) {
				ServerLevel serverLevel = (ServerLevel) var2;
				if (entity.hurtServer(serverLevel, entity.damageSources().lava(), 2.0F) && !entity.isSilent()) {
					serverLevel.playSound((Entity) null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.GENERIC_BURN, entity.getSoundSource(), 0.4F, 2.0F + entity.getRandom().nextFloat() * 0.4F);
				}
			}
		}

	}

	@Override
	public void animateTick(Level level, BlockPos blockPos, FluidState fluidState, RandomSource randomSource) {
		if (!isFalling(fluidState)) {
			if (randomSource.nextInt(64) == 0) {
				level.addParticle(ParticleTypes.BUBBLE_POP, blockPos.getX() + randomSource.nextFloat(), (double) blockPos.getY() + 0.95F + randomSource.nextFloat() * 0.1F, (double) blockPos.getZ() + randomSource.nextFloat(), 0, 0, 0);
				level.playLocalSound((double) blockPos.getX() + 0.5D, (double) blockPos.getY() + 0.5D, (double) blockPos.getZ() + 0.5D, SoundEvents.LAVA_POP, SoundSource.BLOCKS, randomSource.nextFloat() * 0.25F + 0.75F, randomSource.nextFloat() * 0.25F + 1.25F, false);
			}
		}
	}


	@Override
	public BlockState createLegacyBlock(FluidState p_204527_1_) {
		return TofuBlocks.DOUBANJIANG.get().defaultBlockState().setValue(LiquidBlock.LEVEL, Integer.valueOf(getLegacyLevel(p_204527_1_)));
	}

	@Override
	protected float getExplosionResistance() {
		return 100.0F;
	}

	@Override
	public int getSlopeFindDistance(LevelReader level) {
		return 2;
	}

	@Override
	public int getDropOff(LevelReader level) {
		return 2;
	}

	@Override
	public int getTickDelay(LevelReader level) {
		return 10;
	}
}
