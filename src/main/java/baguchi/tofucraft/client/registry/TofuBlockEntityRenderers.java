package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.blockentity.FoodPlateBlockEntity;
import baguchi.tofucraft.blockentity.TofuChestBlockEntity;
import baguchi.tofucraft.blockentity.TofunianStatueBlockEntity;
import baguchi.tofucraft.client.render.blockentity.FoodPlateRender;
import baguchi.tofucraft.client.render.blockentity.TofuChestRenderer;
import baguchi.tofucraft.client.render.blockentity.TofunianStatueRender;
import baguchi.tofucraft.client.render.blockentity.state.FoodPlateRenderState;
import baguchi.tofucraft.client.render.blockentity.state.TofunianStateRenderState;
import baguchi.tofucraft.registry.TofuBlockEntitys;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class TofuBlockEntityRenderers {
	public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITIES_RENDER_REGISTRY = DependentDeferredRegister.createBlockEntityRenderers(TofuCraftReload.MODID);

	public static final DeferredHolder<BlockEntityRendererProvider<?, ?>, BlockEntityRendererProvider<TofuChestBlockEntity, ChestRenderState>> TOFU_CHEST = BLOCK_ENTITIES_RENDER_REGISTRY.registerRenderer(TofuBlockEntitys.TOFUCHEST, TofuChestRenderer::new);
	public static final DeferredHolder<BlockEntityRendererProvider<?, ?>, BlockEntityRendererProvider<FoodPlateBlockEntity, FoodPlateRenderState>> FOODPLATE = BLOCK_ENTITIES_RENDER_REGISTRY.registerRenderer(TofuBlockEntitys.FOODPLATE, FoodPlateRender::new);
	public static final DeferredHolder<BlockEntityRendererProvider<?, ?>, BlockEntityRendererProvider<TofunianStatueBlockEntity, TofunianStateRenderState>> TOFUNIAN_STATUE = BLOCK_ENTITIES_RENDER_REGISTRY.registerRenderer(TofuBlockEntitys.TOFUNIAN_STATUE, TofunianStatueRender::new);
}