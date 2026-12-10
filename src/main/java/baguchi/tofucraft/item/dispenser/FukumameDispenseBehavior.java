package baguchi.tofucraft.item.dispenser;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.FloatProviders;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

public record FukumameDispenseBehavior(Vec3 offset, double scale, float uncertainty, float power,
                                       Optional<FukumameDispenseBehavior.DispenseSound> sound) implements DispenseBehavior {
	public static final FukumameDispenseBehavior DEFAULT = builder().build();
	public static final float DEFAULT_UNCERTAINTY = 6.0F;
	public static final float DEFAULT_POWER = 1.1F;
	public static final MapCodec<FukumameDispenseBehavior> MAP_CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(Vec3.CODEC.fieldOf("offset").forGetter(FukumameDispenseBehavior::offset), Codec.DOUBLE.fieldOf("scale").forGetter(FukumameDispenseBehavior::scale), ExtraCodecs.floatRange(0.0F, 128.0F).fieldOf("uncertainty").forGetter(FukumameDispenseBehavior::uncertainty), ExtraCodecs.floatRange(0.0F, 128.0F).fieldOf("power").forGetter(FukumameDispenseBehavior::power), FukumameDispenseBehavior.DispenseSound.CODEC.optionalFieldOf("sound").forGetter(FukumameDispenseBehavior::sound)).apply(i, FukumameDispenseBehavior::new));
	private static final FukumameDispenseBehavior.DispenseSound DEFAULT_SOUND;

	public DispenseBehavior.DispenseResult execute(BlockSource source, ItemStack dispensed) {
		ServerLevel level = source.level();
		Direction direction = (Direction) source.state().getValue(DispenserBlock.FACING);
		Position position = DispenserBlock.getDispensePosition(source, this.scale, this.offset);
		Item var7 = dispensed.getItem();
		if (var7 instanceof ProjectileItem projectileItem) {
			for (int i = 0; i < 5; i++) {
				Projectile.spawnProjectileUsingShoot(projectileItem.asProjectile(level, position, dispensed, direction), level, dispensed, (double) direction.getStepX(), (double) direction.getStepY(), (double) direction.getStepZ(), this.power, this.uncertainty);
			}
			dispensed.hurtAndBreak(1, source.level(), null, (item) -> {
			});
			return DispenseResult.success(dispensed);
		} else {
			return DispenseResult.failure();
		}
	}

	public void playSuccessSound(BlockSource source) {
		FukumameDispenseBehavior.DispenseSound sound = (FukumameDispenseBehavior.DispenseSound) this.sound.orElse(DEFAULT_SOUND);
		Direction direction = (Direction) source.state().getValueOrElse(DispenserBlock.FACING, Direction.UP);
		Vec3 pos = Vec3.atCenterOf(source.pos()).relative(direction, (double) 0.5F);
		RandomSource random = source.level().getRandom();
		source.level().playSound((Entity) null, pos.x(), pos.y(), pos.z(), sound.sound(), SoundSource.BLOCKS, sound.volume().sample(random), sound.pitch().sample(random));
	}

	public static FukumameDispenseBehavior.Builder builder() {
		return new FukumameDispenseBehavior.Builder();
	}

	public MapCodec<FukumameDispenseBehavior> codec() {
		return MAP_CODEC;
	}

	static {
		DEFAULT_SOUND = new FukumameDispenseBehavior.DispenseSound(SoundEvents.DISPENSER_LAUNCH, 1.0F, 1.2F);
	}

	public static class Builder {
		private Vec3 offset = new Vec3((double) 0.0F, 0.1, (double) 0.0F);
		private double scale = (double) 0.7F;
		private float uncertainty = 6.0F;
		private float power = 1.1F;
		private Optional<FukumameDispenseBehavior.DispenseSound> sound = Optional.empty();

		public Builder() {
		}

		public FukumameDispenseBehavior.Builder position(Vec3 offset, double scale) {
			this.offset = offset;
			this.scale = scale;
			return this;
		}

		public FukumameDispenseBehavior.Builder positionJustOutside() {
			return this.position(Vec3.ZERO, 0.5000099999997474);
		}

		public FukumameDispenseBehavior.Builder uncertainty(float uncertainty) {
			this.uncertainty = uncertainty;
			return this;
		}

		public FukumameDispenseBehavior.Builder power(float power) {
			this.power = power;
			return this;
		}

		public FukumameDispenseBehavior.Builder sound(FukumameDispenseBehavior.DispenseSound sound) {
			this.sound = Optional.of(sound);
			return this;
		}

		public FukumameDispenseBehavior build() {
			return new FukumameDispenseBehavior(this.offset, this.scale, this.uncertainty, this.power, this.sound);
		}
	}

	public static record DispenseSound(Holder<SoundEvent> sound, FloatProvider volume, FloatProvider pitch) {
		public static final Codec<FukumameDispenseBehavior.DispenseSound> CODEC = RecordCodecBuilder.create((i) -> i.group(SoundEvent.CODEC.fieldOf("sound").forGetter(FukumameDispenseBehavior.DispenseSound::sound), FloatProviders.CODEC.fieldOf("volume").forGetter(FukumameDispenseBehavior.DispenseSound::volume), FloatProviders.CODEC.fieldOf("pitch").forGetter(FukumameDispenseBehavior.DispenseSound::pitch)).apply(i, FukumameDispenseBehavior.DispenseSound::new));

		public DispenseSound(Holder<SoundEvent> sound, float volume, float pitch) {
			this(sound, ConstantFloat.of(volume), ConstantFloat.of(pitch));
		}
	}
}
