package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.client.model.item.TofuMetalBucketModel;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.ItemModel;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TofuItemModels {
	public static final DeferredRegister<MapCodec<? extends ItemModel.Unbaked>> ITEM_MODELS = DependentDeferredRegister.create(ClientRegistries.ITEM_MODEL_TYPE, TofuCraftReload.MODID);
	public static final DeferredHolder<MapCodec<? extends ItemModel.Unbaked>, MapCodec<? extends ItemModel.Unbaked>> TOFU_METAL_BUCKET = ITEM_MODELS.register("tofu_metal_bucket", () -> TofuMetalBucketModel.Unbaked.MAP_CODEC);

}
