package baguchi.tofucraft.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.fluid.DoubanjiangFluid;
import baguchi.tofucraft.fluid.ModFlowingFluid;
import baguchi.tofucraft.fluid.NigariFluid;
import baguchi.tofucraft.fluid.SoyMilkFluid;
import baguchi.tofucraft.fluid.SoyMilkHellFluid;
import baguchi.tofucraft.fluid.SoyMilkSoulFluid;
import baguchi.tofucraft.fluid.SoysauceFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FogType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

public class TofuFluids {
	public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, TofuCraftReload.MODID);

	public static final DeferredHolder<Fluid, FlowingFluid> SOYMILK = FLUIDS.register("soymilk", () -> new SoyMilkFluid(Fluid.Properties.of()
			.bucketItem(TofuItems.SOYMILK_BUCKET.key())
			.soundEvent(SoundEvents.BUCKET_FILL)
			.dripParticle((net.minecraft.core.particles.ParticleOptions) TofuParticleTypes.DRIP_SOYMILK_HANG.get())
			.explosionResistance(100.0F)
			.drag(0.8F)
			.fogType(FogType.NONE)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0F)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.canExtinguish(true)
			.supportsBoating(true)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
			.canHydrate(true)));
	public static final DeferredHolder<Fluid, FlowingFluid> SOYMILK_HELL = FLUIDS.register("soymilk_hell", () -> new SoyMilkHellFluid(Fluid.Properties.of()
			.bucketItem(TofuItems.SOYMILK_NETHER_BUCKET.key())
			.soundEvent(SoundEvents.BUCKET_FILL)
			.explosionResistance(100.0F)
			.drag(0.8F)
			.fogType(FogType.NONE)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0F)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.canExtinguish(true)
			.supportsBoating(true)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
			.canHydrate(true)));
	public static final DeferredHolder<Fluid, FlowingFluid> SOYMILK_SOUL = FLUIDS.register("soymilk_soul", () -> new SoyMilkSoulFluid(Fluid.Properties.of()
			.bucketItem(TofuItems.SOYMILK_SOUL_BUCKET.key())
			.soundEvent(SoundEvents.BUCKET_FILL)
			.explosionResistance(100.0F)
			.drag(0.8F)
			.fogType(FogType.NONE)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0F)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.canExtinguish(true)
			.supportsBoating(true)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
			.canHydrate(true)));
	public static final DeferredHolder<Fluid, FlowingFluid> BITTERN = FLUIDS.register("bittern", () -> new NigariFluid(Fluid.Properties.of()
			.bucketItem(TofuItems.BITTERN_BUCKET.key())
			.soundEvent(SoundEvents.BUCKET_FILL)
			.explosionResistance(100.0F)
			.drag(0.8F)
			.fogType(FogType.NONE)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0F)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.canExtinguish(true)
			.supportsBoating(true)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
			.canHydrate(true)));
	public static final DeferredHolder<Fluid, FlowingFluid> SOYSAUCE = FLUIDS.register("soysauce", () -> new SoysauceFluid(Fluid.Properties.of()
			.bucketItem(TofuItems.SOYSAUCE_BUCKET.key())
			.dripParticle((net.minecraft.core.particles.ParticleOptions) TofuParticleTypes.DRIP_SOYSAUCE_HANG.get())
			.soundEvent(SoundEvents.BUCKET_FILL)
			.explosionResistance(100.0F)
			.drag(0.8F)
			.fogType(FogType.NONE)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0F)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.canExtinguish(true)
			.supportsBoating(true)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
			.canHydrate(true)));

	public static final DeferredHolder<Fluid, FlowingFluid> DOUBANJIANG = FLUIDS.register("doubanjiang", () -> new DoubanjiangFluid(Fluid.Properties.of()
			.bucketItem(TofuItems.DOUBANJIANG_BUCKET.key())
			.soundEvent(SoundEvents.BUCKET_FILL)
			.explosionResistance(100.0F)
			.drag(0.8F)
			.fogType(FogType.NONE)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0F)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.canExtinguish(false)
			.supportsBoating(true)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
			.canHydrate(false)));
	public static final DeferredHolder<Fluid, Fluid> CRIMSON = DeferredHolder.create(Registries.FLUID, Identifier.fromNamespaceAndPath(TofuCraftReload.MODID, "crimson"));
	public static final DeferredHolder<Fluid, Fluid> WARPED = DeferredHolder.create(Registries.FLUID, Identifier.fromNamespaceAndPath(TofuCraftReload.MODID, "warped"));
	public static void registerFluids(RegisterEvent event) {
		// register fluids
		event.register(Registries.FLUID, helper -> {
			// set up properties
			BaseFlowingFluid.Properties properties = FlowingFluid.Properties.of().soundEvent(SoundEvents.BUCKET_FILL)
					.explosionResistance(100.0F)
					.drag(0.8F)
					.fogType(FogType.WATER)
					.useCameraPositionForFogDetection()
					.fallDistanceMultiplier(0.0F)
					.dripstoneTransferProbability(0.17578125)
					.pathfindable().applyExtendedWaterProperties();

			helper.register(CRIMSON.getId(), new ModFlowingFluid(properties));
		});

		// register fluids
		event.register(Registries.FLUID, helper -> {
			// set up properties
			BaseFlowingFluid.Properties properties = FlowingFluid.Properties.of().soundEvent(SoundEvents.BUCKET_FILL)
					.explosionResistance(100.0F)
					.drag(0.8F)
					.fogType(FogType.WATER)
					.useCameraPositionForFogDetection()
					.fallDistanceMultiplier(0.0F)
					.dripstoneTransferProbability(0.17578125)
					.pathfindable().applyExtendedWaterProperties();

			helper.register(WARPED.getId(), new ModFlowingFluid(properties));
		});
	}

}
