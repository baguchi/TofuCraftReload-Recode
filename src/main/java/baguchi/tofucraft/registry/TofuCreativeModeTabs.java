package baguchi.tofucraft.registry;

import baguchi.tofucraft.TofuCraftReload;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.SolidBucketItem;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


public class TofuCreativeModeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TofuCraftReload.MODID);

	public static final ResourceKey<CreativeModeTab> TOFUS_KEY = createKey("ingredients");
	public static final ResourceKey<CreativeModeTab> TOFU_FOODS_KEY = createKey("tofu_foods");
	public static final ResourceKey<CreativeModeTab> TOFU_BUILDING_BLOCKS_KEY = createKey("tofu_building_blocks");

	private static ResourceKey<CreativeModeTab> createKey(String p_281544_) {
		return ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(TofuCraftReload.MODID, p_281544_));
	}

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOFUS = CREATIVE_MODE_TABS.register("tofus", () -> CreativeModeTab.builder()
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup." + TofuCraftReload.MODID + ".tofus" + ".main_tab"))
			.icon(() -> TofuItems.TOFU_KINU.get().getDefaultInstance())
			.displayItems((parameters, output) -> {
				output.acceptAll(Stream.of(
						TofuItems.TOFU_KINU,
						TofuItems.TOFU_MOMEN,
						TofuItems.TOFU_ISHI,
						TofuItems.TOFU_METAL,
						TofuItems.TOFU_METAL_NUGGET,
						TofuItems.TOFU_DIAMOND,
						TofuItems.TOFU_DIAMOND_NUGGET,
						TofuItems.TOFU_HELL,
						TofuItems.TOFU_SOUL,
						TofuItems.TOFU_MISO,
						TofuItems.TOFU_ANNIN,
						TofuItems.TOFU_DRIED,
						TofuItems.TOFU_EGG,
						TofuItems.TOFU_ZUNDA,
						TofuItems.TOFU_STRAWBERRY,
						TofuItems.TOFU_GLOW,
						TofuItems.TOFU_SESAME,
						TofuItems.TOFU_SMOKE,
						TofuItems.TOFU_GRILLED,
						TofuItems.TOFU_FRIED,
						TofuItems.TOFU_FRIED_POUCH,
						TofuItems.SHUDOFU
				).map(sup -> {
					return sup.get().getDefaultInstance();
				}).toList());
			}).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOFU_MECHANICAL_BLOCKS = CREATIVE_MODE_TABS.register("tofu_mechanical_blocks", () -> CreativeModeTab.builder()
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup." + TofuCraftReload.MODID + ".tofu_mechanical_blocks" + ".main_tab"))
			.icon(() -> TofuBlocks.TF_STORAGE.get().asItem().getDefaultInstance())
			.displayItems((parameters, output) -> {
				output.acceptAll(Stream.of(
						TofuBlocks.TF_STORAGE,
						TofuBlocks.TF_CRAFTING_TABLE,
						TofuBlocks.TF_OVEN,
						TofuBlocks.TF_SATURATOR,
						TofuBlocks.TF_COLLECTOR
						, TofuBlocks.ANTENNA_BASIC
						, TofuBlocks.ANTENNA_ADVANCE
						, TofuBlocks.TOFU_DETECTOR
						, TofuBlocks.TOFU_WORK_STATION).map(sup -> {
					return sup.get().asItem().getDefaultInstance();
				}).toList());
				output.acceptAll(Stream.of(
						TofuItems.TF_CAPACITOR
						, TofuItems.TF_CIRCUIT
						, TofuItems.TF_COIL
						, TofuItems.TF_OSCILLATOR
						, TofuItems.TOFU_CORE
						, TofuItems.TF_DEVICE
						, TofuItems.TF_BATTERY).map(sup -> {
					return sup.get().getDefaultInstance();
				}).toList());
			}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOFU_BUILDING_BLOCKS = CREATIVE_MODE_TABS.register("tofu_building_blocks", () -> CreativeModeTab.builder()
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup." + TofuCraftReload.MODID + ".tofu_building_blocks" + ".main_tab"))
			.icon(() -> TofuBlocks.ISHITOFU_BRICK.get().asItem().getDefaultInstance())
			.displayItems((parameters, output) -> {
				output.acceptAll(Stream.of(
						TofuBlocks.KINUTOFU,
						TofuBlocks.WAXED_KINUTOFU,
						TofuBlocks.TOFU_SLAB_KINU,
						TofuBlocks.TOFU_STAIR_KINU,
						TofuBlocks.TOFU_FENCE_KINU,
						TofuBlocks.TOFU_DOOR_KINU,
						TofuBlocks.TOFU_TRAPDOOR_KINU,
						TofuBlocks.TOFU_LADDER_KINU,
						TofuBlocks.TOFU_TORCH_KINU,
						TofuBlocks.MOMENTOFU,
						TofuBlocks.WAXED_MOMENTOFU,
						TofuBlocks.TOFU_SLAB_MOMEN,
						TofuBlocks.TOFU_STAIR_MOMEN,
						TofuBlocks.TOFU_FENCE_MOMEN,
						TofuBlocks.TOFU_DOOR_MOMEN,
						TofuBlocks.TOFU_TRAPDOOR_MOMEN,
						TofuBlocks.TOFU_LADDER_MOMEN,
						TofuBlocks.TOFU_TORCH_MOMEN,
						TofuBlocks.ISHITOFU,
						TofuBlocks.WAXED_ISHITOFU,
						TofuBlocks.TOFU_SLAB_ISHI,
						TofuBlocks.TOFU_STAIR_ISHI,
						TofuBlocks.TOFU_FENCE_ISHI,
						TofuBlocks.TOFU_DOOR_ISHI,
						TofuBlocks.TOFU_TRAPDOOR_ISHI,
						TofuBlocks.TOFU_LADDER_ISHI,
						TofuBlocks.TOFU_TORCH_ISHI,
						TofuBlocks.ISHITOFU_BRICK,
						TofuBlocks.TOFU_SLAB_ISHIBRICK,
						TofuBlocks.TOFU_STAIR_ISHIBRICK,
						TofuBlocks.TOFU_LADDER_ISHIBRICK,
						TofuBlocks.ISHITOFU_CHISELED_BRICK,
						TofuBlocks.ISHITOFU_SMOOTH_BRICK,
						TofuBlocks.METALTOFU,
						TofuBlocks.METAL_TOFU_GRATE,
						TofuBlocks.METAL_TOFU_LUMP,
						TofuBlocks.METAL_TOFU_BARS,
						TofuBlocks.TOFU_SLAB_METAL,
						TofuBlocks.TOFU_STAIR_METAL,
						TofuBlocks.TOFU_FENCE_METAL,
						TofuBlocks.TOFU_DOOR_METAL,
						TofuBlocks.TOFU_TRAPDOOR_METAL,
						TofuBlocks.TOFU_LADDER_METAL,
						TofuBlocks.TOFU_TORCH_METAL,
						TofuBlocks.TOFU_METAL_LANTERN,
						TofuBlocks.TOFU_METAL_SOUL_LANTERN,
						TofuBlocks.TOFU_METAL_CHAIN,
						TofuBlocks.DIAMOND_TOFU,
						TofuBlocks.TOFU_GEM_BLOCK,
						TofuBlocks.ADVANCE_TOFU_GEM_BLOCK,
						TofuBlocks.ZUNDA_ALLOY_TOFU_BLOCK,
						TofuBlocks.MISO_TOFU,
						TofuBlocks.TOFU_SLAB_MISO,
						TofuBlocks.TOFU_STAIR_MISO,
						TofuBlocks.TOFU_FENCE_MISO,
						TofuBlocks.TOFU_DOOR_MISO,
						TofuBlocks.TOFU_TRAPDOOR_MISO,
						TofuBlocks.EGG_TOFU,
						TofuBlocks.TOFU_SLAB_EGG,
						TofuBlocks.TOFU_STAIR_EGG,
						TofuBlocks.TOFU_FENCE_EGG,
						TofuBlocks.TOFU_DOOR_EGG,
						TofuBlocks.TOFU_TRAPDOOR_EGG,
						TofuBlocks.EGGTOFU_BRICK,
						TofuBlocks.TOFU_SLAB_EGGBRICK,
						TofuBlocks.TOFU_STAIR_EGGBRICK,
						TofuBlocks.EGGTOFU_SMOOTH_BRICK,
						TofuBlocks.EGGTOFU_CHISELED_BRICK,
						TofuBlocks.SESAME_TOFU,
						TofuBlocks.TOFU_SLAB_SESAME,
						TofuBlocks.TOFU_STAIR_SESAME,
						TofuBlocks.TOFU_FENCE_SESAME,
						TofuBlocks.TOFU_DOOR_SESAME,
						TofuBlocks.TOFU_TRAPDOOR_SESAME,
						TofuBlocks.STRAWBERRY_TOFU,
						TofuBlocks.TOFU_SLAB_STRAWBERRY,
						TofuBlocks.TOFU_STAIR_STRAWBERRY,
						TofuBlocks.TOFU_FENCE_STRAWBERRY,
						TofuBlocks.TOFU_DOOR_STRAWBERRY,
						TofuBlocks.TOFU_TRAPDOOR_STRAWBERRY,
						TofuBlocks.FRIED_TOFU,
						TofuBlocks.TOFU_SLAB_FRIED,
						TofuBlocks.TOFU_STAIR_FRIED,
						TofuBlocks.TOFU_FENCE_FRIED,
						TofuBlocks.TOFU_DOOR_FRIED,
						TofuBlocks.TOFU_TRAPDOOR_FRIED,
						TofuBlocks.FRIED_POUCH_TOFU,
						TofuBlocks.TOFU_SLAB_FRIED_POUCH,
						TofuBlocks.TOFU_STAIR_FRIED_POUCH,
						TofuBlocks.TOFU_FENCE_FRIED_POUCH,
						TofuBlocks.TOFU_DOOR_FRIED_POUCH,
						TofuBlocks.TOFU_TRAPDOOR_FRIED_POUCH,
						TofuBlocks.GRILLED_TOFU,
						TofuBlocks.TOFU_SLAB_GRILLED,
						TofuBlocks.TOFU_STAIR_GRILLED,
						TofuBlocks.TOFU_FENCE_GRILLED,
						TofuBlocks.TOFU_DOOR_GRILLED,
						TofuBlocks.TOFU_TRAPDOOR_GRILLED,
						TofuBlocks.TOFU_LADDER_GRILLED,
						TofuBlocks.TOFU_TORCH_GRILLED,
						TofuBlocks.DRIED_TOFU,
						TofuBlocks.TOFU_SLAB_DRIED,
						TofuBlocks.TOFU_STAIR_DRIED,
						TofuBlocks.TOFU_FENCE_DRIED,
						TofuBlocks.TOFU_DOOR_DRIED,
						TofuBlocks.TOFU_TRAPDOOR_DRIED,
						TofuBlocks.DRIEDTOFU_BRICK,
						TofuBlocks.TOFU_SLAB_DRIEDBRICK,
						TofuBlocks.TOFU_STAIR_DRIEDBRICK,
						TofuBlocks.DRIEDTOFU_SMOOTH_BRICK,
						TofuBlocks.DRIEDTOFU_CHISELED_BRICK,
						TofuBlocks.ZUNDA_TOFU,
						TofuBlocks.TOFU_SLAB_ZUNDA,
						TofuBlocks.TOFU_STAIR_ZUNDA,
						TofuBlocks.TOFU_FENCE_ZUNDA,
						TofuBlocks.TOFU_DOOR_ZUNDA,
						TofuBlocks.TOFU_TRAPDOOR_ZUNDA,
						TofuBlocks.TOFU_LADDER_ZUNDA,
						TofuBlocks.TOFU_TORCH_ZUNDA,
						TofuBlocks.ZUNDATOFU_BRICK,
						TofuBlocks.ZUNDATOFU_SMOOTH_BRICK,
						TofuBlocks.TOFU_SLAB_ZUNDABRICK,
						TofuBlocks.TOFU_STAIR_ZUNDABRICK,
						TofuBlocks.GLOW_TOFU,
						TofuBlocks.TOFU_SLAB_GLOW,
						TofuBlocks.TOFU_STAIR_GLOW,
						TofuBlocks.TOFU_FENCE_GLOW,
						TofuBlocks.TOFU_DOOR_GLOW,
						TofuBlocks.TOFU_TRAPDOOR_GLOW,
						TofuBlocks.HELLTOFU,
						TofuBlocks.TOFU_SLAB_HELL,
						TofuBlocks.TOFU_STAIR_HELL,
						TofuBlocks.TOFU_FENCE_HELL,
						TofuBlocks.TOFU_DOOR_HELL,
						TofuBlocks.TOFU_TRAPDOOR_HELL,
						TofuBlocks.TOFU_LADDER_HELL,
						TofuBlocks.TOFU_TORCH_HELL,
						TofuBlocks.HELLTOFU_BRICK,
						TofuBlocks.TOFU_SLAB_HELLBRICK,
						TofuBlocks.TOFU_STAIR_HELLBRICK,
						TofuBlocks.HELLTOFU_SMOOTH_BRICK,
						TofuBlocks.HELLTOFU_CHISELED_BRICK,
						TofuBlocks.SOULTOFU,
						TofuBlocks.TOFU_SLAB_SOUL,
						TofuBlocks.TOFU_STAIR_SOUL,
						TofuBlocks.TOFU_FENCE_SOUL,
						TofuBlocks.TOFU_DOOR_SOUL,
						TofuBlocks.TOFU_TRAPDOOR_SOUL,
						TofuBlocks.TOFU_LADDER_SOUL,
						TofuBlocks.TOFU_TORCH_SOUL,
						TofuBlocks.SOULTOFU_BRICK,
						TofuBlocks.TOFU_SLAB_SOULBRICK,
						TofuBlocks.TOFU_STAIR_SOULBRICK,
						TofuBlocks.SOULTOFU_SMOOTH_BRICK,
						TofuBlocks.SOULTOFU_CHISELED_BRICK,
						TofuBlocks.MINCEDTOFU,
						TofuBlocks.TOFU_TERRAIN,
						TofuBlocks.MABOU_TERRAIN,
						TofuBlocks.TOFU_TERRAIN_ZUNDA,
						TofuBlocks.SUSPICIOUS_TOFU_TERRAIN,
						TofuBlocks.TOFU_FARMLAND,
						TofuBlocks.ORE_TOFUGEM,
						TofuBlocks.ORE_TOFU_DIAMOND,
						TofuBlocks.ORE_TOFU_ANNIN_QUARTZ,
						TofuBlocks.TOFUSLATE,
						TofuBlocks.TOFUSLATE_TOFU_DIAMOND_ORE,
						TofuBlocks.TOFUSLATE_SOY_FORCE_ORE,
						TofuBlocks.TOFUSLATE_TOFU_ANNIN_QUARTZ_ORE,
						TofuBlocks.TOFU_BEDROCK,
						TofuBlocks.LEEK,
						TofuBlocks.TALL_LEEK,
						TofuBlocks.WILD_SPROUTS,
						TofuBlocks.SPROUT_STEM,
						TofuBlocks.YELLOW_SPROUT_STEM,
						TofuBlocks.SPROUT_PLANKS,
						TofuBlocks.SPROUT_PLANKS_SLAB,
						TofuBlocks.SPROUT_PLANKS_STAIR,
						TofuBlocks.SPROUT_FENCE,
						TofuBlocks.SPROUT_FENCE_GATE,
						TofuBlocks.SPROUT_DOOR,
						TofuBlocks.SPROUT_TRAPDOOR,
						TofuBlocks.SPROUT_SIGN,
						TofuBlocks.SPROUT_HANGING_SIGN,
						TofuBlocks.SPROUT_PRESSURE_PLATE,
						TofuBlocks.SPROUT_BUTTON,
						TofuBlocks.SPROUT_SHELF,
						TofuBlocks.LEEK_GREEN_STEM,
						TofuBlocks.LEEK_GREEN_PLANKS,
						TofuBlocks.LEEK_GREEN_PLANKS_SLAB,
						TofuBlocks.LEEK_GREEN_PLANKS_STAIR,
						TofuBlocks.LEEK_GREEN_FENCE,
						TofuBlocks.LEEK_GREEN_FENCE_GATE,
						TofuBlocks.LEEK_GREEN_DOOR,
						TofuBlocks.LEEK_GREEN_TRAPDOOR,
						TofuBlocks.LEEK_GREEN_SIGN,
						TofuBlocks.LEEK_GREEN_HANGING_SIGN,
						TofuBlocks.LEEK_GREEN_PRESSURE_PLATE,
						TofuBlocks.LEEK_GREEN_BUTTON,
						TofuBlocks.LEEK_GREEN_SHELF,
						TofuBlocks.LEEK_STEM,
						TofuBlocks.LEEK_PLANKS,
						TofuBlocks.LEEK_PLANKS_SLAB,
						TofuBlocks.LEEK_PLANKS_STAIR,
						TofuBlocks.LEEK_FENCE,
						TofuBlocks.LEEK_FENCE_GATE,
						TofuBlocks.LEEK_DOOR,
						TofuBlocks.LEEK_TRAPDOOR,
						TofuBlocks.LEEK_SIGN,
						TofuBlocks.LEEK_HANGING_SIGN,
						TofuBlocks.LEEK_PRESSURE_PLATE,
						TofuBlocks.LEEK_BUTTON,
						TofuBlocks.LEEK_SHELF,
						TofuBlocks.ISHI_TOFU_STEM,
						TofuBlocks.TOFU_STEM,
						TofuBlocks.TOFU_STEM_PLANKS,
						TofuBlocks.TOFU_STEM_PLANKS_STAIR,
						TofuBlocks.TOFU_STEM_PLANKS_SLAB,
						TofuBlocks.TOFU_STEM_FENCE,
						TofuBlocks.TOFU_STEM_FENCE_GATE,
						TofuBlocks.TOFU_STEM_DOOR,
						TofuBlocks.TOFU_STEM_TRAPDOOR,
						TofuBlocks.TOFU_STEM_SIGN,
						TofuBlocks.TOFU_STEM_HANGING_SIGN,
						TofuBlocks.TOFU_STEM_PRESSURE_PLATE,
						TofuBlocks.TOFU_STEM_BUTTON,
						TofuBlocks.TOFU_STEM_SHELF,
						TofuBlocks.ZUNDA_TOFU_MUSHROOM,
						TofuBlocks.ZUNDA_MUSHROOM_BLOCK,
						TofuBlocks.SAPLING_TOFU,
						TofuBlocks.LEAVES_TOFU,
						TofuBlocks.SAPLING_APRICOT,
						TofuBlocks.LEAVES_APRICOT,
						TofuBlocks.BARREL_MISO,
						TofuBlocks.BARREL_MISOTOFU,
						TofuBlocks.BARREL_GLOWTOFU,
						TofuBlocks.BARREL_ADV_TOFUGEM,
						TofuBlocks.RICE_BLOCK,
						TofuBlocks.SOYBEANS_SEEDS_BLOCK,
						TofuBlocks.NETHER_SOYBEANS_SEEDS_BLOCK,
						TofuBlocks.SOUL_SOYBEANS_SEEDS_BLOCK,
						TofuBlocks.SOY_CHEESE_BLOCK,
						TofuBlocks.SOY_NETHER_CHEESE_BLOCK,
						TofuBlocks.SOY_SOUL_CHEESE_BLOCK,
						TofuBlocks.NATTOBED,
						TofuBlocks.NETHER_NATTOBED,
						TofuBlocks.TOFU_CHIKUWA_BLOCK,
						TofuBlocks.CHIKUWA_BLOCK,
						TofuBlocks.TOFUBED,
						TofuBlocks.TOFUCHEST,
						TofuBlocks.TOFUNIAN_STATUE,
						TofuBlocks.FOODPLATE,
						TofuBlocks.ZUNDAMA_BLOCK,
						TofuBlocks.SPROUTSJAR,
						TofuBlocks.SALTPAN,
						TofuBlocks.SALT_FURNACE,
						TofuBlocks.SALT_BLOCK,
						TofuBlocks.OKARA_BLOCK,
						TofuBlocks.MORIJIO,
						TofuBlocks.TOFU_FLOWER,
						TofuBlocks.NATTO_COBWEB,
						TofuBlocks.TOFU_POT).map(sup -> {
					return sup.get().asItem().getDefaultInstance();
				}).toList()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
			}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOFU_TOOLS = CREATIVE_MODE_TABS.register("tofu_tools", () -> CreativeModeTab.builder()
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup." + TofuCraftReload.MODID + ".tofu_tools" + ".main_tab"))
			.icon(() -> TofuItems.TOFU_METAL_SWORD.get().getDefaultInstance())
			.displayItems((parameters, output) -> {
				output.acceptAll(Stream.of(
						TofuItems.BUGLE,
						TofuItems.TOFUSCOOP,
						TofuItems.ROLLINGPIN,
						TofuItems.FILTERCLOTH,
						TofuItems.TOFUSTICK,
						TofuItems.TOFU_KINU_SWORD,
						TofuItems.TOFU_KINU_SPEAR,
						TofuItems.TOFU_KINU_AXE,
						TofuItems.TOFU_KINU_PICKAXE,
						TofuItems.TOFU_KINU_SHOVEL,
						TofuItems.TOFU_KINU_HOE,
						TofuItems.TOFU_MOMEN_SWORD,
						TofuItems.TOFU_MOMEN_SPEAR,
						TofuItems.TOFU_MOMEN_AXE,
						TofuItems.TOFU_MOMEN_PICKAXE,
						TofuItems.TOFU_MOMEN_SHOVEL,
						TofuItems.TOFU_MOMEN_HOE,
						TofuItems.TOFU_SOLID_SWORD,
						TofuItems.TOFU_SOLID_SPEAR,
						TofuItems.TOFU_SOLID_AXE,
						TofuItems.TOFU_SOLID_PICKAXE,
						TofuItems.TOFU_SOLID_SHOVEL,
						TofuItems.TOFU_SOLID_HOE,
						TofuItems.TOFU_METAL_SWORD,
						TofuItems.TOFU_METAL_SPEAR,
						TofuItems.TOFU_METAL_AXE,
						TofuItems.TOFU_METAL_PICKAXE,
						TofuItems.TOFU_METAL_SHOVEL,
						TofuItems.TOFU_METAL_HOE,
						TofuItems.TOFU_SHIELD,
						//TofuItems.TOFU_DIAMOND_SHIELD,
						TofuItems.TOFU_METAL_SHEARS,
						TofuItems.TOFU_DIAMOND_SWORD,
						TofuItems.TOFU_DIAMOND_SPEAR,
						TofuItems.TOFU_DIAMOND_AXE,
						TofuItems.TOFU_DIAMOND_PICKAXE,
						TofuItems.TOFU_DIAMOND_SHOVEL,
						TofuItems.TOFU_DIAMOND_HOE,
						TofuItems.ZUNDA_ALLOY_TOFU_SWORD,
						TofuItems.TOFU_KINU_HELMET,
						TofuItems.TOFU_KINU_CHESTPLATE,
						TofuItems.TOFU_KINU_LEGGINGS,
						TofuItems.TOFU_KINU_BOOTS,
						TofuItems.TOFU_MOMEN_HELMET,
						TofuItems.TOFU_MOMEN_CHESTPLATE,
						TofuItems.TOFU_MOMEN_LEGGINGS,
						TofuItems.TOFU_MOMEN_BOOTS,
						TofuItems.TOFU_SOLID_HELMET,
						TofuItems.TOFU_SOLID_CHESTPLATE,
						TofuItems.TOFU_SOLID_LEGGINGS,
						TofuItems.TOFU_SOLID_BOOTS,
						TofuItems.TOFU_METAL_HELMET,
						TofuItems.TOFU_METAL_CHESTPLATE,
						TofuItems.TOFU_METAL_LEGGINGS,
						TofuItems.TOFU_METAL_BOOTS,
						TofuItems.TOFU_DIAMOND_HELMET,
						TofuItems.TOFU_DIAMOND_CHESTPLATE,
						TofuItems.TOFU_DIAMOND_LEGGINGS,
						TofuItems.TOFU_DIAMOND_BOOTS,
						TofuItems.ZUNDA_ARROW,
						TofuItems.ZUNDA_BOW,
						TofuItems.ZUNDAMUSHROOM_ON_A_STICK,
						TofuItems.FUKUMAME,
						TofuItems.NETHER_FUKUMAME,
						TofuItems.INFERNO_NETHER_FUKUMAME,
						TofuItems.SOUL_FUKUMAME).map(itemSupplier -> {
					return itemSupplier.get().asItem().getDefaultInstance();
				}).toList());
			}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOFU_FOODS = CREATIVE_MODE_TABS.register("tofu_foods", () -> CreativeModeTab.builder()
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup." + TofuCraftReload.MODID + ".tofu_foods" + ".main_tab"))
			.icon(() -> TofuItems.TOFUCOOKIE.get().getDefaultInstance())
			.displayItems((parameters, output) -> {
				output.accept(TofuBlocks.TOFU_CAKE.get());
				output.accept(TofuBlocks.ZUNDA_TOFU_CAKE.get());
				output.accept(TofuBlocks.SOYCHEESE_TART.get());
				output.accept(TofuBlocks.GIANT_OKARA_DONUT.asItem());
				output.acceptAll(Stream.of(
						TofuItems.SOYSTICK,
						TofuItems.TOFUCOOKIE,
						TofuItems.MOYASHIOHITASHI,
						TofuItems.MOYASHIITAME,
						TofuItems.CHIKUWA,
						TofuItems.TOFU_CHIKUWA,
						TofuItems.NATTO,
						TofuItems.NETHER_NATTO,
						TofuItems.EDAMAME,
						TofuItems.BOILED_EDAMAME,
						TofuItems.KINAKO_MANJU,
						TofuItems.KINAKO_MOCHI,
						TofuItems.ZUNDA_MANJU,
						TofuItems.ZUNDA_MOCHI,
						TofuItems.NETHER_MANJU,
						TofuItems.SOUL_MANJU,
						TofuItems.GOHEIMOCHI,
						TofuItems.APRICOTJERRY_BREAD,
						TofuItems.MABODOFU,
						TofuItems.TOMATO_SOYBEAN_STEW,
						TofuItems.SOYSAUSE_RAMEN,
						TofuItems.KOYADOFUSTEW,
						TofuItems.TASTYBEEFSTEW,
						TofuItems.TASTYSTEW,
						TofuItems.SOBOROTOFUSAUTE,
						TofuItems.CRIMSON_SOUP,
						TofuItems.MISODENGAKU,
						TofuItems.MISOSOUP,
						TofuItems.NANBAN,
						TofuItems.NANBANTOFU,
						TofuItems.NIKUJAGA,
						TofuItems.SOUL_HIYAYAKKO_GLASS,
						TofuItems.HIYAYAKKO_GLASS,
						TofuItems.NATTOHIYAYAKKO_GLASS,
						TofuItems.WARABI_MOCHI,
						TofuItems.FUKUMENI,
						TofuItems.OAGE,
						TofuItems.INARI,
						TofuItems.OKARASTICK,
						TofuItems.OKARA_DONUT,
						TofuItems.ONIGIRI,
						TofuItems.ONIGIRI_SALT,
						TofuItems.YAKIONIGIRI_MISO,
						TofuItems.YAKIONIGIRI_SHOYU,
						TofuItems.RAW_TOFU_FISH,
						TofuItems.COOKED_TOFU_FISH,
						TofuItems.RICE_BURGER,
						TofuItems.RICE_TOFU,
						TofuItems.RICE_SOBORO_TOFU,
						TofuItems.RICE_NATTO,
						TofuItems.RICE_NATTO_LEEK,
						TofuItems.RICE_NETHER_NATTO,
						TofuItems.RICE_NETHER_NATTO_LEEK,
						TofuItems.EDAMAME_RICE,
						TofuItems.YUBA,
						TofuItems.YUDOFU,
						TofuItems.MEAT_WRAPPED_YUBA,
						TofuItems.SOYMEAT,
						TofuItems.SOY_CHEESE,
						TofuItems.SOY_NETHER_CHEESE,
						TofuItems.SOY_SOUL_CHEESE,
						TofuItems.ROTTEN_PORK,
						TofuItems.MONSTER_PORK_JERKY,
						TofuItems.MONSTER_JERKY,
						TofuItems.SOY_CHOCOLATE,
						TofuItems.TOFUNIAN_SOY_CHOCOLATE,
						TofuItems.TOFU_STEAK,
						TofuItems.TOFU_HAMBURG_RAW,
						TofuItems.TOFU_HAMBURG,
						TofuItems.TOFUSOMEN,
						TofuItems.TOFUSOMENBOWL_GLASS,
						TofuItems.PUDDING,
						TofuItems.PUDDING_SOYMILK,
						TofuItems.SOYMILK_BOTTLE,
						TofuItems.SOYMILK_ANNIN_BOTTLE,
						TofuItems.SOYMILK_APPLE_BOTTLE,
						TofuItems.SOYMILK_COCOA_BOTTLE,
						TofuItems.SOYMILK_FRUITS_BOTTLE,
						TofuItems.SOYMILK_HONEY_BOTTLE,
						TofuItems.SOYMILK_KINAKO_BOTTLE,
						TofuItems.SOYMILK_PUDDING_BOTTLE,
						TofuItems.SOYMILK_PUMPKIN_BOTTLE,
						TofuItems.SOYMILK_RAMUNE_BOTTLE,
						TofuItems.SOYMILK_SAKURA_BOTTLE,
						TofuItems.SOYMILK_STRAWBERRY_BOTTLE,
						TofuItems.SOYMILK_TEA_BOTTLE,
						TofuItems.SOYMILK_HELL_BOTTLE,
						TofuItems.SOYMILK_SOUL_BOTTLE,
						TofuItems.SOYMILK_OMINOUS_BOTTLE,
						TofuItems.SOYMILK_PALE_BOTTLE,
						TofuItems.SOYMILK_PALE_GLOW_BOTTLE,
						TofuItems.SOYMILK_SHAKE,
						TofuItems.SOYMILK_KINAKO_SHAKE,
						TofuItems.SOYMILK_STRAWBERRY_SHAKE,
						TofuItems.GRATIN,
						TofuItems.CAPRESE,
						TofuItems.MUSHROOM_ANKAKE,
						TofuItems.TOFU_ANKAKE,
						TofuItems.HELL_MABOU,
						TofuItems.RED_SOUP,
						TofuItems.HELL_RED_SOUP,
						TofuItems.SUKIYAKI,
						TofuItems.TOFU_BUNS_BURGER,
						TofuItems.TTTBURGER,
						TofuItems.STEAMED_BREAD,
						TofuItems.STEAMED_BREAD_COCOA,
						TofuItems.SANBUZHAN,
						TofuItems.KINAKO_BREAD,
						TofuItems.EDAMAME_TEMPLA,
						TofuItems.NEGIMA,
						TofuItems.SOY_KARAAGE,
						TofuItems.SOYMEATDON
				).map(itemSupplier -> {
					return itemSupplier.get().getDefaultInstance();
				}).toList());
				// Add the example item to the tab. For your own tabs, this method is preferred over the event
			}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOFU_MISC = CREATIVE_MODE_TABS.register("tofu_misc", () -> CreativeModeTab.builder()
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup." + TofuCraftReload.MODID + ".tofu_misc" + ".main_tab"))
			.icon(() -> TofuItems.ZUNDARUBY.get().getDefaultInstance())
			.displayItems((parameters, output) -> {
				output.acceptAll(Stream.of(
						TofuItems.GLASS_BOWL,
						TofuItems.TOFU_METAL_BOWL,
						TofuItems.CERAMIC_BOWL,
						TofuItems.SOYMILK_BUCKET,
						TofuItems.SOYMILK_NETHER_BUCKET,
						TofuItems.SOYMILK_SOUL_BUCKET,
						TofuItems.SOYSAUCE_BUCKET,
						TofuItems.BITTERN_BUCKET,
						TofuItems.DOUBANJIANG_BUCKET,
						TofuItems.TOFUFISH_SOYMILK_BUCKET,
						TofuItems.TOFUFISH_SOYSAUCE_BUCKET,
						TofuItems.TOFUFISH_BUCKET,
						TofuItems.BITTERN_BOTTLE,
						TofuItems.CRIMSON_BOTTLE,
						TofuItems.WARPED_BOTTLE,
						TofuItems.SHROOM_BOTTLE,
						TofuItems.BOTTLE_DASHI,
						TofuItems.BOTTLE_MIRIN,
						TofuItems.BOTTLE_SOYOIL,
						TofuItems.BOTTLE_SOYSAUSE,
						TofuItems.APRICOTJERRY_BOTTLE,
						TofuItems.MISO,
						TofuItems.MINCEDPOTATO,
						TofuItems.STARCH_RAW,
						TofuItems.STARCH,
						TofuItems.KOUJI_BASE,
						TofuItems.KOUJI,
						TofuItems.SPROUTS,
						TofuItems.APRICOT,
						TofuItems.APRICOTSEED,
						TofuItems.SEEDS_SOYBEANS,
						TofuItems.SEEDS_SOYBEANS_NETHER,
						TofuItems.SEEDS_SOYBEANS_SOUL,
						TofuItems.SEEDS_SOYBEANS_PALE,
						TofuItems.SEEDS_SOYBEANS_PALE_GLOW,
						TofuItems.SEEDS_RICE,
						TofuItems.SEEDS_CHILI,
						TofuItems.SEEDS_SESAME,
						TofuItems.CHILI,
						TofuItems.RICE,
						TofuItems.SOYBEAN_PARCHED,
						TofuItems.EDAMAME,
						TofuItems.KINAKO,
						TofuItems.OKARA,
						TofuItems.SALT,
						TofuItems.LEEK,
						TofuItems.TOFU_COW_SPAWN_EGG,
						TofuItems.TOFUFISH_SPAWN_EGG,
						TofuItems.TOFU_PIG_SPAWN_EGG,
						TofuItems.TOFUNIAN_SPAWN_EGG,
						TofuItems.TRAVELER_TOFUNIAN_SPAWN_EGG,
						TofuItems.TOFU_SLIME_SPAWN_EGG,
						TofuItems.OAGE_CUBE_SPAWN_EGG,
						TofuItems.TOFU_CREEPER_SPAWN_EGG,
						TofuItems.TOFUSPIDER_SPAWN_EGG,
						TofuItems.TOFU_GANDLEM_SPAWN_EGG,
						TofuItems.TOFU_GOLEM_SPAWN_EGG,
						TofuItems.SHUDOFUSPIDER_SPAWN_EGG,
						TofuItems.FUKUMAME_THROWER_SPAWN_EGG,
						TofuItems.ZUNDAMITE_SPAWN_EGG,
						TofuItems.TOFU_UPGRADE_SMITHING_TEMPLATE,
						TofuItems.ZUNDA_UPGRADE_SMITHING_TEMPLATE,
						TofuItems.TOFUNIAN_BANNER_PATTERN,
						TofuItems.TOFU_STEM_BOAT,
						TofuItems.TOFU_STEM_CHEST_BOAT,
						TofuItems.SPROUT_BOAT,
						TofuItems.SPROUT_CHEST_BOAT,
						TofuItems.LEEK_BOAT,
						TofuItems.LEEK_CHEST_BOAT,
						TofuItems.LEEK_GREEN_BOAT,
						TofuItems.LEEK_GREEN_CHEST_BOAT,
						TofuItems.ZUNDA,
						TofuItems.ZUNDAMA,
						TofuItems.UNSTABLE_ZUNDAMA,
						TofuItems.ZUNDA_TOTEM,
						TofuItems.KYONINSO,
						TofuItems.GELATIN,
						TofuItems.ZUNDA_INGOT,
						TofuItems.ZUNDA_ALLOY_TOFU,
						TofuItems.ZUNDARUBY,
						TofuItems.TOFUGEM,
						TofuItems.ADVANCE_TOFUGEM,
						TofuItems.TOFU_GEM_DUST,
						TofuItems.TOFU_ANNIN_QUARTZ,
						TofuItems.TOFU_MINCED,
						TofuItems.NATTO_BALL,
						TofuItems.SHUDOFU_BOMB,
						TofuItems.MUSIC_DISC_GREEN_BRANCH,
						TofuItems.TOFU_CRAFTERS_BOOK,
						TofuItems.SOY_FORCE_SHARD,
						TofuItems.SOY_ORB).map(itemSupplier -> {
					return itemSupplier.get().getDefaultInstance();
				}).toList()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
			}).build());

	public static void registerBuckets(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == TOFU_MISC.key()) {
			event.accept(TofuItems.TOFU_METAL_BUCKET.get());
			List<EntityType<?>> usedEntities = new ArrayList<>();
			List<Block> usedBlocks = new ArrayList<>();

			for (Item item : BuiltInRegistries.ITEM.stream().filter(item -> item instanceof MobBucketItem).toList().reversed()) {
				EntityType<?> type = ((MobBucketItem) item).type;
				if (!usedEntities.contains(type)) {
					FluidStack stack = new FluidStack(((MobBucketItem) item).getContent(), 1000);
					Identifier id = EntityType.getKey(type);
					if (!stack.is(TofuFluids.CRIMSON) && !stack.is(TofuFluids.WARPED)) {
						event.insertAfter(TofuItems.TOFU_METAL_BUCKET.get().getDefaultInstance(), new ItemStack(TofuItems.TOFU_METAL_BUCKET, 1, DataComponentPatch.builder()
								.set(DataComponents.BUCKET_ENTITY_DATA, CustomData.of(Util.make(new CompoundTag(), tag -> tag.putString("id", id.toString()))))
								.set(TofuDataComponents.STORED_FLUID.get(), SimpleFluidContent.copyOf(stack)).build()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
						usedEntities.add(type);
					}
				}
			}

			for (Item item : BuiltInRegistries.ITEM.stream().filter(item -> item instanceof SolidBucketItem).toList().reversed()) {
				Block block = ((SolidBucketItem) item).getBlock();
				if (!usedBlocks.contains(block)) {
					event.insertAfter(TofuItems.TOFU_METAL_BUCKET.get().getDefaultInstance(), new ItemStack(TofuItems.TOFU_METAL_BUCKET, 1, DataComponentPatch.builder().set(TofuDataComponents.STORED_BLOCK.get(), block.defaultBlockState()).build()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
					usedBlocks.add(block);
				}
			}

			for (Fluid fluid : BuiltInRegistries.FLUID.stream().filter(fluid -> fluid.isSource(fluid.defaultFluidState())).toList().reversed()) {
				FluidStack stack = new FluidStack(fluid, 1000);
				if (!stack.is(TofuFluids.CRIMSON) && !stack.is(TofuFluids.WARPED)) {

					DataComponentPatch.Builder builder = DataComponentPatch.builder();
					builder.set(TofuDataComponents.STORED_FLUID.get(), SimpleFluidContent.copyOf(stack));
					if (stack.is(NeoForgeMod.MILK)) {
						builder.set(DataComponents.CONSUMABLE, Consumables.MILK_BUCKET);
					}
					event.insertAfter(TofuItems.TOFU_METAL_BUCKET.get().getDefaultInstance(), new ItemStack(TofuItems.TOFU_METAL_BUCKET, 1, builder.build()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
				}
			}
		}
	}
}
