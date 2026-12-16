package baguchi.tofucraft.client.render.item.extension;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class StickFoodItemRender implements IClientItemExtensions {
	public final float scale;

	public StickFoodItemRender(float scale) {
		this.scale = scale;
	}


	@Override
	public boolean applyCustomHandTransform(PoseStack poseStack, PlayerRenderState playerRenderState, HumanoidArm arm, ItemStack itemInHand, float partialTick, float equipProcess, float swingProcess) {
		if (playerRenderState.avatarRenderState.isUsingItem && playerRenderState.avatarRenderState.useItemHand.asArm(playerRenderState.avatarRenderState.mainArm) == arm && ItemStack.isSameItem(playerRenderState.avatarRenderState.getUseItemStackForArm(arm), itemInHand)) {
			boolean flag2 = arm == HumanoidArm.RIGHT;
			int i = flag2 ? 1 : -1;
			float f = playerRenderState.avatarRenderState.ticksUsingItem / (32 / scale);

			if (f < 0.8F) {
				float f2 = Math.clamp(f + 0.2F, 0F, 1.0F);
				poseStack.translate(0.0F, 0.0F, (f2) * this.scale);
			} else {
				poseStack.translate(0.0F, 0.0F, -0.2F * this.scale);
			}

			float f3 = 1.0F - (float) Math.pow(f, 27.0);
			poseStack.translate(0.1F, 0, 0);
			poseStack.translate(f3 * i * -0.3F + i * 0.4F + -0.15F, 0, -0.3F - 0.15F * i);
			poseStack.rotateDegrees(Axis.YP, i * 45.0F);
			poseStack.rotateDegrees(Axis.YP, 45.0F + 180);
			poseStack.rotateDegrees(Axis.YP, i * 15.0F);
			poseStack.rotateDegrees(Axis.ZN, i * 90.0F);
			int invert = arm == HumanoidArm.RIGHT ? 1 : -1;
			return true;
		}

		return IClientItemExtensions.super.applyCustomHandTransform(poseStack, playerRenderState, arm, itemInHand, partialTick, equipProcess, swingProcess);
	}

	private void applyEatTransform(PoseStack p_109331_, float p_109332_, HumanoidArm p_109333_, ItemStack p_109334_, Player p_346361_) {
		float f = p_346361_.getUseItemRemainingTicks() - p_109332_ + 1.0F;
		float f1 = f / p_109334_.getUseDuration(p_346361_);
		if (f1 < 0.8F) {
			float f2 = Mth.abs(Mth.cos(f / 4.0F * (float) Math.PI) * 0.1F);
			p_109331_.translate(0.0F, f2, 0.0F);
		}

		float f3 = 1.0F - (float) Math.pow(f1, 27.0);
		int i = p_109333_ == HumanoidArm.RIGHT ? 1 : -1;
		p_109331_.translate(f3 * 0.6F * i, f3 * -0.5F, f3 * 0.0F);
		p_109331_.rotateDegrees(Axis.YP, i * f3 * 90.0F);
		p_109331_.rotateDegrees(Axis.XP, f3 * 10.0F);
		p_109331_.rotateDegrees(Axis.ZP, i * f3 * 30.0F);
	}

	private void applyItemArmTransform(PoseStack p_109383_, HumanoidArm p_109384_, float p_109385_) {
		int i = p_109384_ == HumanoidArm.RIGHT ? 1 : -1;
		p_109383_.translate(i * 0.56F, -0.52F + p_109385_ * -0.6F, -0.72F);
	}
}
