package baguchi.tofucraft.registry;

import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidInteractionRegistry;

public class ModInteractionInformations {
	public static void init() {
		FluidInteractionRegistry.addInteraction(Fluids.LAVA, new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK.get(),
				fluidState -> TofuBlocks.TOFUSLATE.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(Fluids.LAVA, new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK_HELL.get(),
				fluidState -> TofuBlocks.TOFUSLATE.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(Fluids.LAVA, new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK_SOUL.get(),
				fluidState -> TofuBlocks.TOFUSLATE.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(TofuFluids.BITTERN.get(), new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK.get(),
				fluidState -> TofuBlocks.TOFU_TERRAIN.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(TofuFluids.BITTERN.get(), new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK_HELL.get(),
				fluidState -> TofuBlocks.TOFU_TERRAIN.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(TofuFluids.BITTERN.get(), new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK_SOUL.get(),
				fluidState -> TofuBlocks.TOFU_TERRAIN.get().defaultBlockState()
		));

		FluidInteractionRegistry.addInteraction(TofuFluids.DOUBANJIANG.get(), new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK.get(),
				fluidState -> TofuBlocks.MABOU_TERRAIN.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(TofuFluids.DOUBANJIANG.get(), new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK_HELL.get(),
				fluidState -> TofuBlocks.MABOU_TERRAIN.get().defaultBlockState()
		));
		FluidInteractionRegistry.addInteraction(TofuFluids.DOUBANJIANG.get(), new FluidInteractionRegistry.InteractionInformation(
				TofuFluids.SOYMILK_SOUL.get(),
				fluidState -> TofuBlocks.MABOU_TERRAIN.get().defaultBlockState()
		));
	}
}