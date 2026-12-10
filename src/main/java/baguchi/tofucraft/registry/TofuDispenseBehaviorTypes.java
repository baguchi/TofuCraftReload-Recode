package baguchi.tofucraft.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.item.dispenser.BitternDispenseBehavior;
import baguchi.tofucraft.item.dispenser.FukumameDispenseBehavior;
import baguchi.tofucraft.item.dispenser.TofuMetalBucketDispenseBehavior;
import baguchi.tofucraft.item.dispenser.TofuScoopDispenseBehavior;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TofuDispenseBehaviorTypes {
	public static final DeferredRegister<MapCodec<? extends DispenseBehavior>> DISPENSE_BEHAVIORS = DeferredRegister.create(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, TofuCraftReload.MODID);

	public static final DeferredHolder<MapCodec<? extends DispenseBehavior>, MapCodec<TofuMetalBucketDispenseBehavior>> TOFU_METAL_BUCKET = DISPENSE_BEHAVIORS.register("tofu_metal_bucket", () -> TofuMetalBucketDispenseBehavior.MAP_CODEC);
	public static final DeferredHolder<MapCodec<? extends DispenseBehavior>, MapCodec<BitternDispenseBehavior>> BITTERN = DISPENSE_BEHAVIORS.register("bittern", () -> BitternDispenseBehavior.MAP_CODEC);
	public static final DeferredHolder<MapCodec<? extends DispenseBehavior>, MapCodec<FukumameDispenseBehavior>> FUKUMAME = DISPENSE_BEHAVIORS.register("fukumame", () -> FukumameDispenseBehavior.MAP_CODEC);
	public static final DeferredHolder<MapCodec<? extends DispenseBehavior>, MapCodec<TofuScoopDispenseBehavior>> TOFU_SCOOP = DISPENSE_BEHAVIORS.register("tofu_scoop", () -> TofuScoopDispenseBehavior.MAP_CODEC);

}
