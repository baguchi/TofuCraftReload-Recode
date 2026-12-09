package baguchi.tofucraft.client.render.dimension;

import baguchi.tofucraft.client.TofuWorldTextureManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.commands.RenderPass;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.neoforged.neoforge.client.CustomSkyboxRenderer;
import org.joml.Matrix4fc;

public class TofuWorldSkySpecialEffect implements CustomSkyboxRenderer {

	@Override
	public boolean renderSky(RenderPass renderPass, LevelRenderState levelRenderState, SkyRenderState skyRenderState, Matrix4fc modelViewMatrix) {
		TofuWorldRenderer tofuWorldRenderer = TofuWorldTextureManager.INSTANCE.getTofuWorldRenderer();
		if (tofuWorldRenderer != null) {
				PoseStack poseStack = new PoseStack();
				RenderSystem.bindDefaultUniforms(renderPass);

				tofuWorldRenderer.renderTofuSunMoonAndStars(
						renderPass,
						poseStack, skyRenderState.sunAngle,
						skyRenderState.moonAngle,
						skyRenderState.starAngle,
						skyRenderState.moonPhase,
						skyRenderState.rainBrightness,
						skyRenderState.starBrightness
				);
		}
		return true;
	}
}
