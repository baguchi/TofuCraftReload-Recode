package baguchi.tofucraft.client.screen;

import baguchi.tofucraft.registry.TofuBlocks;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;

public class ReceivingTofuLevelScreen extends LevelLoadingScreen {
	private static final Component TRAVELING_IN_TOFU_PORTAL = Component.translatable("multiplayer.tofucraft.travel_tofuworld");

	private @Nullable TextureAtlasSprite cachedNetherPortalSprite;

	public ReceivingTofuLevelScreen(LevelLoadTracker levelReceived) {
		super(levelReceived, Reason.OTHER);
	}

	private TextureAtlasSprite getTofuPortalSprite() {
		if (this.cachedNetherPortalSprite != null) {
			return this.cachedNetherPortalSprite;
		} else {
			this.cachedNetherPortalSprite = this.minecraft
					.getModelManager().getBlockStateModelSet()
					.get(TofuBlocks.TOFU_PORTAL.get().defaultBlockState())
					.particleMaterial().sprite();
			return this.cachedNetherPortalSprite;
		}
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
		graphics.centeredText(this.font, TRAVELING_IN_TOFU_PORTAL, this.width / 2, this.height / 2, 16777215);

	}


	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		graphics.blitSprite(GuiPipeline.TEXTURED, this.getTofuPortalSprite(), 0, 0, graphics.guiWidth(), graphics.guiHeight(), 0);

		this.extractBlurredBackground(graphics);
	}
}