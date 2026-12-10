package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.client.render.item.properties.TFProperty;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TofuConditionalItemModelProperties {
	public static final DeferredRegister<MapCodec<? extends ConditionalItemModelProperty>> CONDITIONS = DependentDeferredRegister.create(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, TofuCraftReload.MODID);
	public static final DeferredHolder<MapCodec<? extends ConditionalItemModelProperty>, MapCodec<TFProperty>> TF_PROPERTY = CONDITIONS.register("has_tf", () -> TFProperty.MAP_CODEC);

}
