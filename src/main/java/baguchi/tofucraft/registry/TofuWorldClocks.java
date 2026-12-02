package baguchi.tofucraft.registry;

import baguchi.tofucraft.TofuCraftReload;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.clock.WorldClock;

public class TofuWorldClocks {

	public static final ResourceKey<WorldClock> TOFU_WORLD = ResourceKey.create(Registries.WORLD_CLOCK, TofuCraftReload.prefix("tofu_world"));

	public static void bootstrap(BootstrapContext<WorldClock> context) {
		context.register(TOFU_WORLD, new WorldClock());
	}
}