package baguchi.tofucraft.data.resources;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.item.dispenser.BitternDispenseBehavior;
import baguchi.tofucraft.item.dispenser.FukumameDispenseBehavior;
import baguchi.tofucraft.item.dispenser.TofuMetalBucketDispenseBehavior;
import baguchi.tofucraft.item.dispenser.TofuScoopDispenseBehavior;
import net.minecraft.core.Holder;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.core.dispenser.EmptyBucketDispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.TrapezoidFloat;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class TofuDispenseBehaviors {
	public static final ResourceKey<List<DispenseBehavior>> TOFU_METAL_BUCKET = key("tofu_metal_bucket");
	public static final ResourceKey<List<DispenseBehavior>> BITTERN = key("bittern");
	public static final ResourceKey<List<DispenseBehavior>> FUKUMAME = key("projectile");
	public static final ResourceKey<List<DispenseBehavior>> TOFU_SCOOP = key("tofu_scoop");

	private static ResourceKey<List<DispenseBehavior>> key(String id) {
		return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(TofuCraftReload.MODID, id));
	}

	public static void bootstrap(BootstrapContext<List<DispenseBehavior>> context) {
		context.register(TOFU_METAL_BUCKET, List.of(TofuMetalBucketDispenseBehavior.INSTANCE, EmptyBucketDispenseBehavior.INSTANCE, DropItemDispenseBehavior.INSTANCE));
		context.register(BITTERN, List.of(BitternDispenseBehavior.INSTANCE));
		context.register(FUKUMAME, List.of(FukumameDispenseBehavior.builder()
				.position(Vec3.ZERO, 1.0)
				.uncertainty(10.6666665F)
				.power(1.6F)
				.sound(
						new FukumameDispenseBehavior.DispenseSound(Holder.direct(SoundEvents.ARROW_SHOOT), ConstantFloat.of(2.0F), TrapezoidFloat.of(0.8F, 1.2F, 0.0F))
				)
				.build()));

		context.register(TOFU_SCOOP, List.of(TofuScoopDispenseBehavior.INSTANCE));

	}
}
