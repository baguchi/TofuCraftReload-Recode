package baguchi.tofucraft.entity;

import baguchi.tofucraft.entity.path.SoymilkPathNavigation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractTofuFish extends AbstractFish {
	private boolean wasTouchingSafeFluid;

	public AbstractTofuFish(EntityType<? extends AbstractTofuFish> p_27461_, Level p_27462_) {
		super(p_27461_, p_27462_);
	}

	@Override
	protected PathNavigation createNavigation(Level p_27480_) {
		return new SoymilkPathNavigation(this, p_27480_);
	}

	@Override
	public void travel(Vec3 p_27490_) {
		if (this.isEffectiveAi() && this.isInWater()) {
			this.moveRelative(0.01F, p_27490_);
			this.move(MoverType.SELF, this.getDeltaMovement());
			this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
		} else {
			super.travel(p_27490_);
		}

	}

	@Override
	public void tick() {
		super.tick();
		if (this.isInSwimmableLiquid()) {
			this.wasTouchingSafeFluid = true;
		} else {
			this.wasTouchingSafeFluid = false;
		}
	}

	//override isInWater because most method using this
	@Override
	public boolean isInWater() {
		return super.isInWater() || wasTouchingSafeFluid;
	}
}
