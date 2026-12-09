package baguchi.tofucraft.block;

import baguchi.tofucraft.registry.TofuBlocks;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ZundamaBlock extends HalfTransparentBlock {
	private static final double SLIDE_STARTS_WHEN_VERTICAL_SPEED_IS_AT_LEAST = 0.13D;
	private static final double MIN_FALL_SPEED_TO_BE_CONSIDERED_SLIDING = 0.08D;
	private static final double THROTTLE_SLIDE_SPEED_TO = 0.05D;
	private static final int SLIDE_ADVANCEMENT_CHECK_INTERVAL = 20;
	protected static final VoxelShape SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 15.5D, 15.0D);

	public ZundamaBlock(BlockBehaviour.Properties p_53985_) {
		super(p_53985_);
	}

	private static boolean doesEntityDoHoneyBlockSlideEffects(Entity p_54013_) {
		return p_54013_ instanceof LivingEntity || p_54013_ instanceof AbstractMinecart || p_54013_ instanceof PrimedTnt || p_54013_ instanceof Boat;
	}

	public VoxelShape getCollisionShape(BlockState p_54015_, BlockGetter p_54016_, BlockPos p_54017_, CollisionContext p_54018_) {
		return SHAPE;
	}

	@Override
	public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
		entity.playSound(SoundEvents.HONEY_BLOCK_SLIDE, 1.0F, 1.0F);
		if (level.isClientSide()) {
			showParticles(entity, 12);
		}

		if (entity.causeFallDamage(fallDistance, 0.2F, level.damageSources().fall())) {
			// Neo: use level-sensitive sound set getter
			BlockSoundSet blockSoundSet = state.getSounds(level, pos, entity);
			blockSoundSet.fallSound()
					.ifPresent(fallSound -> entity.playSound((Holder<SoundEvent>) fallSound, blockSoundSet.volume() * 0.5F, blockSoundSet.pitch() * 0.75F));
		}

	}

	@Override
	protected void entityInside(BlockState p_60495_, Level p_60496_, BlockPos p_60497_, Entity p_60498_, InsideBlockEffectApplier p_405359_, boolean p_451772_) {
		if (this.isSlidingDown(p_60497_, p_60498_)) {
			this.maybeDoSlideAchievement(p_60498_, p_60497_);
			this.doSlideMovement(p_60498_);
			this.maybeDoSlideEffects(p_60496_, p_60498_);
		}

		super.entityInside(p_60495_, p_60496_, p_60497_, p_60498_, p_405359_, p_451772_);
	}

	private boolean isSlidingDown(BlockPos p_54008_, Entity p_54009_) {
		if (p_54009_.onGround()) {
			return false;
		} else if (p_54009_.getY() > (double) p_54008_.getY() + 0.9375D - 1.0E-7D) {
			return false;
		} else if (p_54009_.getDeltaMovement().y >= -0.08D) {
			return false;
		} else {
			double d0 = Math.abs((double) p_54008_.getX() + 0.5D - p_54009_.getX());
			double d1 = Math.abs((double) p_54008_.getZ() + 0.5D - p_54009_.getZ());
			double d2 = 0.4375D + (double) (p_54009_.getBbWidth() / 2.0F);
			return d0 + 1.0E-7D > d2 || d1 + 1.0E-7D > d2;
		}
	}

	private void maybeDoSlideAchievement(Entity entity, BlockPos blockPos) {
		if (entity instanceof ServerPlayer && entity.level().getGameTime() % 20L == 0L) {
			CriteriaTriggers.HONEY_BLOCK_SLIDE.trigger((ServerPlayer) entity, entity.level().getBlockState(blockPos));
		}

	}

	private void doSlideMovement(Entity p_54020_) {
		Vec3 vec3 = p_54020_.getDeltaMovement();
		if (vec3.y < -0.13D) {
			double d0 = -0.05D / vec3.y;
			p_54020_.setDeltaMovement(new Vec3(vec3.x * d0, -0.05D, vec3.z * d0));
		} else {
			p_54020_.setDeltaMovement(new Vec3(vec3.x, -0.05D, vec3.z));
		}

		p_54020_.resetFallDistance();
	}

	private void maybeDoSlideEffects(Level p_53995_, Entity p_53996_) {
		if (doesEntityDoHoneyBlockSlideEffects(p_53996_)) {
			if (p_53995_.getRandom().nextInt(5) == 0) {
				p_53996_.playSound(SoundEvents.HONEY_BLOCK_SLIDE, 1.0F, 1.0F);
			}

			if (p_53995_.isClientSide() && p_53995_.getRandom().nextInt(5) == 0) {
				showSlideParticles(p_53996_);
			}
		}

	}

	public static void showSlideParticles(Entity p_53987_) {
		showParticles(p_53987_, 5);
	}

	public static void showJumpParticles(Entity p_54011_) {
		showParticles(p_54011_, 10);
	}

	private static void showParticles(Entity p_53989_, int p_53990_) {
		if (p_53989_.level().isClientSide()) {
			BlockState blockstate = TofuBlocks.ZUNDAMA_BLOCK.get().defaultBlockState();

			for (int i = 0; i < p_53990_; ++i) {
				p_53989_.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockstate), p_53989_.getX(), p_53989_.getY(), p_53989_.getZ(), 0.0D, 0.0D, 0.0D);
			}

		}
	}
}
