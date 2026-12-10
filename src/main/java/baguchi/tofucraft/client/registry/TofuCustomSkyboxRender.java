package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.client.render.dimension.TofuWorldSkySpecialEffect;
import net.neoforged.neoforge.client.CustomSkyboxRenderer;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TofuCustomSkyboxRender {
	public static final DeferredRegister<CustomSkyboxRenderer> SKYBOXS = DependentDeferredRegister.create(NeoForgeClientRegistries.Keys.CUSTOM_SKYBOX_RENDERER, TofuCraftReload.MODID);
	public static final DeferredHolder<CustomSkyboxRenderer, TofuWorldSkySpecialEffect> TOFU_WORLD = SKYBOXS.register("tofu_world", () -> new TofuWorldSkySpecialEffect());

}
