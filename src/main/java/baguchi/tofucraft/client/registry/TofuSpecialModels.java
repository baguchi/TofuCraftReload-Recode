package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.client.render.special.TofuShieldSpecialRenderer;
import baguchi.tofucraft.client.render.special.TofunianStatueSpecialRenderer;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TofuSpecialModels {
	public static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODELS = DependentDeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, TofuCraftReload.MODID);
	public static final DeferredHolder<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>, MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> TOFU_SHIELD = SPECIAL_MODELS.register("tofu_shield", () -> TofuShieldSpecialRenderer.Unbaked.MAP_CODEC);
	public static final DeferredHolder<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>, MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> TOFUNIAN_STATUE = SPECIAL_MODELS.register("tofunian_statue", () -> TofunianStatueSpecialRenderer.Unbaked.MAP_CODEC);

}
