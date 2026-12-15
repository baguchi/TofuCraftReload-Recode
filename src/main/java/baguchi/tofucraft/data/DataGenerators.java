package baguchi.tofucraft.data;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.data.generator.TofuAdvancementGenerator;
import baguchi.tofucraft.data.generator.TofuDataMapsProvider;
import baguchi.tofucraft.data.generator.TofuEquipmentModelProvider;
import baguchi.tofucraft.data.generator.TofuModelData;
import baguchi.tofucraft.data.generator.recipe.CraftingGenerator;
import baguchi.tofucraft.data.generator.tags.FluidTagGenerator;
import baguchi.tofucraft.data.generator.tags.TofuBiomeTags;
import baguchi.tofucraft.data.generator.tags.TofuBlockTags;
import baguchi.tofucraft.data.generator.tags.TofuCustomTags;
import baguchi.tofucraft.data.generator.tags.TofuDamageTypeTags;
import baguchi.tofucraft.data.generator.tags.TofuEnchantTags;
import baguchi.tofucraft.data.generator.tags.TofuEntityTags;
import baguchi.tofucraft.data.generator.tags.TofuItemTags;
import baguchi.tofucraft.data.loot.LootModifierProviderFactory;
import baguchi.tofucraft.data.loot.TofuLootTableProvider;
import baguchi.tofucraft.data.provider.TofuBlockStateProviders;
import baguchi.tofucraft.data.resources.ModConfiguredFeatures;
import baguchi.tofucraft.data.resources.TofuDispenseBehaviors;
import baguchi.tofucraft.data.resources.TofuVillagerTrades;
import baguchi.tofucraft.data.resources.TofunianTradeSets;
import baguchi.tofucraft.data.resources.builder.TofuNoiseBuilder;
import baguchi.tofucraft.data.resources.registries.TofunianClothVariants;
import baguchi.tofucraft.data.resources.registries.TofunianVariants;
import baguchi.tofucraft.registry.TofuBannerPatterns;
import baguchi.tofucraft.registry.TofuBiomeSources;
import baguchi.tofucraft.registry.TofuBiomes;
import baguchi.tofucraft.registry.TofuDamageTypes;
import baguchi.tofucraft.registry.TofuDimensionTypes;
import baguchi.tofucraft.registry.TofuEnchantments;
import baguchi.tofucraft.registry.TofuLevelStems;
import baguchi.tofucraft.registry.TofuStructures;
import baguchi.tofucraft.registry.TofuTimelines;
import baguchi.tofucraft.registry.TofuTrimMaterials;
import baguchi.tofucraft.registry.TofuWorldClocks;
import baguchi.tofucraft.world.TofuMaterialRules;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = TofuCraftReload.MODID)
public class DataGenerators {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		DataGenerator generator = event.getGenerator();

		event.addProvider((output, registries) -> new LootModifierProviderFactory().create(output, registries));
		event.addProvider((output, registries) -> new TofuModelData(output));
		event.addProvider((output, registries) -> new TofuEquipmentModelProvider(output));

		event.addProvider(TofuBlockTags::new);
		event.addProvider(TofuItemTags::new);
		event.addProvider(TofuEntityTags::new);
		event.addProvider(TofuDamageTypeTags::new);
		event.addProvider(TofuEnchantTags::new);
		event.addProvider(TofuCustomTags.BannerPatternTagGenerator::new);
		event.addProvider(TofuCustomTags.TimelineTagGenerator::new);
		event.addProvider(TofuCustomTags.PoiTypeTagGenerator::new);
		event.addProvider(TofuCustomTags.ConfiguredFeatureTagGenerator::new);
		event.addProvider(TofuCustomTags.VillagerTradeTagGenerator::new);
		event.addProvider(TofuCustomTags.SoundEventTagGenerator::new);
		event.addProvider(TofuBiomeTags::new);
		event.addProvider(FluidTagGenerator::new);
		event.addProvider(TofuDataMapsProvider::new);
	}

	@SubscribeEvent
	public static void gatherRegistry(GatherDataRegistryEntriesEvent event) {
		event.add(Registries.NOISE, (context) -> {
				})
				.add(Registries.FEATURE, ModConfiguredFeatures::bootstrapConfiguredFeature)
				.add(Registries.PLACED_FEATURE, ModConfiguredFeatures::bootstrapPlacedFeature)
				.add(Registries.PROCESSOR_LIST, TofuStructures::bootstrapProcessors)
				.add(Registries.STRUCTURE, TofuStructures::bootstrapStructures)
				.add(Registries.STRUCTURE_SET, TofuStructures::bootstrapSets)
				.add(Registries.TEMPLATE_POOL, TofuStructures::bootstrapPools)
				.add(Registries.MATERIAL_RULE, TofuMaterialRules::bootstrap)
				.add(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, TofuBiomeSources::bootstrapPreset)
				.add(Registries.NOISE_SETTINGS, TofuNoiseBuilder::bootstrap)
				.add(Registries.DIMENSION_TYPE, TofuDimensionTypes::bootstrap)
				.add(Registries.BIOME, TofuBiomes::bootstrap)
				.add(Registries.LEVEL_STEM, TofuLevelStems::bootstrapLevelStem)
				.add(Registries.TRIM_MATERIAL, TofuTrimMaterials::bootstrap)
				.add(Registries.DAMAGE_TYPE, TofuDamageTypes::bootstrap)
				.add(Registries.ENCHANTMENT, TofuEnchantments::bootstrap)
				.add(Registries.BANNER_PATTERN, TofuBannerPatterns::bootstrap)
				.add(Registries.WORLD_CLOCK, TofuWorldClocks::bootstrap)
				.add(Registries.TIMELINE, TofuTimelines::bootstrap)
				.add(TofunianVariants.TOFUNIAN_VARIANT_REGISTRY_KEY, TofunianVariants::bootstrap)
				.add(TofunianClothVariants.TOFUNIAN_CLOTH_VARIANT_REGISTRY_KEY, TofunianClothVariants::bootstrap)
				.add(Registries.VILLAGER_TRADE, TofuVillagerTrades::bootstrap)
				.add(Registries.TRADE_SET, TofunianTradeSets::bootstrap)
				.add(Registries.BLOCK_STATE_PROVIDER, TofuBlockStateProviders::bootstrap)
				.add(Registries.DISPENSE_BEHAVIOR, TofuDispenseBehaviors::bootstrap)
				.add(Registries.LOOT_TABLE, TofuLootTableProvider.create())
				.add(Registries.ADVANCEMENT, TofuAdvancementGenerator.create())
				.add(RecipeProvider.asBootstrap(CraftingGenerator::new));
	}
}