package baguchi.tofucraft.world.gen.placement;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.registry.TofuBlocks;
import baguchi.tofucraft.world.gen.features.ModTreeFeatures;
import baguchi.tofucraft.world.gen.features.ModVegetationFeatures;
import baguchi.tofucraft.world.gen.features.TofuWorldFeatures;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.heightproviders.VeryBiasedToBottomHeight;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountOnEveryLayerPlacement;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.EnvironmentScanPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.NoiseThresholdCountPlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.placement.SurfaceWaterDepthFilter;

import java.util.List;

public class TofuWorldPlacements {
	public static final PlacementModifier TREE_THRESHOLD = SurfaceWaterDepthFilter.forMaxDepth(0);

	public static final ResourceKey<PlacedFeature> ORE_KINU_TOFU = registerKey("ore_kinu_tofu");
	public static final ResourceKey<PlacedFeature> ORE_MINCED_TOFU = registerKey("ore_minced_tofu");

	public static final ResourceKey<PlacedFeature> ORE_TOFU_DIAMOND = registerKey("ore_tofu_diamond");
	public static final ResourceKey<PlacedFeature> ORE_TOFU_DIAMOND_MEDIUM = registerKey("ore_tofu_diamond_medium");
	public static final ResourceKey<PlacedFeature> ORE_TOFU_DIAMOND_LARGE = registerKey("ore_tofu_diamond_large");
	public static final ResourceKey<PlacedFeature> ORE_TOFU_DIAMOND_BURIED = registerKey("ore_tofu_diamond_buried");

	public static final ResourceKey<PlacedFeature> ORE_SOY_FORCE = registerKey("ore_soy_force");

	public static final ResourceKey<PlacedFeature> ORE_TOFUGEM = registerKey("ore_tofugem");
	public static final ResourceKey<PlacedFeature> ORE_TOFUGEM_LARGE = registerKey("ore_tofugem_large");

	public static final ResourceKey<PlacedFeature> ORE_TOFU_ANNIN_QUARTZ_SMALL = registerKey("ore_tofu_annin_quartz_small");
	public static final ResourceKey<PlacedFeature> ORE_TOFU_ANNIN_QUARTZ_LARGE = registerKey("ore_tofu_annin_quartz_large");


	public static final ResourceKey<PlacedFeature> TOFU_DELTA = registerKey("tofu_delta");
	public static final ResourceKey<PlacedFeature> TOFU_DELTA_UNDERGROUND = registerKey("tofu_delta_underground");

	public static final ResourceKey<PlacedFeature> PATCH_LEEK = registerKey("patch_leek");
	public static final ResourceKey<PlacedFeature> PATCH_LEEK_WASTE = registerKey("patch_leek_waste");
	public static final ResourceKey<PlacedFeature> PATCH_TOFU_FLOWER = registerKey("patch_tofu_flower");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_SPROUTS = registerKey("patch_wild_sprouts");

	public static final ResourceKey<PlacedFeature> LEEK_BONEMEAL = registerKey("leek_bonemeal");

	public static final ResourceKey<PlacedFeature> BIG_LEEK = registerKey("big_leek");

	public static final ResourceKey<PlacedFeature> BIG_SPROUT = registerKey("big_sprout");
	public static final ResourceKey<PlacedFeature> SPROUT_WATER_POOL = registerKey("sprout_water_pool");
	public static final ResourceKey<PlacedFeature> SPRING_DOUBANJIANG = registerKey("spring_doubanjiang");
	public static final ResourceKey<PlacedFeature> SPRING_SOYSAUCE = registerKey("spring_soysauce");


	public static final ResourceKey<PlacedFeature> TOFU_BUILDING = registerKey("tofu_building");

	public static final ResourceKey<PlacedFeature> PATCH_ZUNDA_TOFU_MUSHROOM = registerKey("patch_zunda_tofu_mushroom");

	public static final ResourceKey<PlacedFeature> BIG_ZUNDA_TOFU_MUSHROOM = registerKey("big_zunda_tofu_mushroom");

	public static final ResourceKey<PlacedFeature> TOFU_TREES_FOREST = registerKey("tofu_trees_forest");
	public static final ResourceKey<PlacedFeature> TOFU_TREES_PLAINS = registerKey("tofu_trees_plains");

	public static ResourceKey<PlacedFeature> registerKey(String name) {
		return ResourceKey.create(Registries.PLACED_FEATURE, TofuCraftReload.prefix(name));
	}

	public static void bootstrap(BootstrapContext<PlacedFeature> context) {
		HolderGetter<Feature> configuredFeature = context.lookup(Registries.FEATURE);

		PlacementUtils.register(context, ORE_KINU_TOFU, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_KINU_TOFU), commonOrePlacement(8, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top())));
		PlacementUtils.register(context, ORE_MINCED_TOFU, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_MINCED_TOFU), commonOrePlacement(16, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top())));

		PlacementUtils.register(context, ORE_TOFU_DIAMOND, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_DIAMOND_SMALL), commonOrePlacement(10, HeightRangePlacement.triangle(VerticalAnchor.aboveBottom(-80), VerticalAnchor.aboveBottom(80))));
		PlacementUtils.register(context, ORE_TOFU_DIAMOND_MEDIUM, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_DIAMOND_MEDIUM), commonOrePlacement(6, HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-4))));
		PlacementUtils.register(context, ORE_TOFU_DIAMOND_LARGE, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_DIAMOND_LARGE), rareOrePlacement(6, HeightRangePlacement.triangle(VerticalAnchor.aboveBottom(-80), VerticalAnchor.aboveBottom(80))));
		PlacementUtils.register(context, ORE_TOFU_DIAMOND_BURIED, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_DIAMOND_BURIED), commonOrePlacement(4, HeightRangePlacement.triangle(VerticalAnchor.aboveBottom(-80), VerticalAnchor.aboveBottom(80))));

		PlacementUtils.register(context, ORE_SOY_FORCE, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_SOY_FORCE), commonOrePlacement(18, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(64))));


		PlacementUtils.register(context, ORE_TOFUGEM, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_TOFUGEM_SMALL), commonOrePlacement(20, HeightRangePlacement.uniform(VerticalAnchor.absolute(136), VerticalAnchor.top())));
		PlacementUtils.register(context, ORE_TOFUGEM_LARGE, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_TOFUGEM_LARGE), commonOrePlacement(22, HeightRangePlacement.triangle(VerticalAnchor.absolute(-16), VerticalAnchor.absolute(60))));

		PlacementUtils.register(context, ORE_TOFU_ANNIN_QUARTZ_SMALL, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_TOFU_ANNIN_QUARTZ_SMALL), commonOrePlacement(5, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(42))));
		PlacementUtils.register(context, ORE_TOFU_ANNIN_QUARTZ_LARGE, configuredFeature.getOrThrow(TofuWorldFeatures.ORE_TOFU_ANNIN_QUARTZ_LARGE), commonOrePlacement(20, HeightRangePlacement.triangle(VerticalAnchor.aboveBottom(-64), VerticalAnchor.absolute(16))));

		PlacementUtils.register(
				context,
				SPRING_DOUBANJIANG,
				configuredFeature.getOrThrow(TofuWorldFeatures.SPRING_DOUBANJIANG),
				CountPlacement.of(20),
				InSquarePlacement.spread(),
				HeightRangePlacement.of(VeryBiasedToBottomHeight.of(VerticalAnchor.bottom(), VerticalAnchor.belowTop(8), 8)),
				BiomeFilter.biome()
		);
		PlacementUtils.register(
				context,
				SPRING_SOYSAUCE,
				configuredFeature.getOrThrow(TofuWorldFeatures.SPRING_SOYSAUCE),
				CountPlacement.of(24),
				InSquarePlacement.spread(),
				HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(16), VerticalAnchor.belowTop(16)),
				BiomeFilter.biome()
		);

		PlacementUtils.register(context, TOFU_DELTA, configuredFeature.getOrThrow(TofuWorldFeatures.TOFU_DELTA), CountOnEveryLayerPlacement.of(30), BiomeFilter.biome());
		PlacementUtils.register(context, TOFU_DELTA_UNDERGROUND, configuredFeature.getOrThrow(TofuWorldFeatures.TOFU_DELTA), CountPlacement.of(3), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(8), VerticalAnchor.aboveBottom(32)), BiomeFilter.biome());

		PlacementUtils.register(context, PATCH_WILD_SPROUTS, configuredFeature.getOrThrow(TofuWorldFeatures.WILD_SPROUTS),
				PlacementUtils.FULL_RANGE,
				BiomeFilter.biome(),
				CountPlacement.of(96),
				OffsetPlacement.ofTriangle(7, 3),
				BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));

		PlacementUtils.register(context, PATCH_TOFU_FLOWER, configuredFeature.getOrThrow(TofuWorldFeatures.TOFU_FLOWER), RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(),
				CountPlacement.of(24),
				OffsetPlacement.ofTriangle(7, 3),
				BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));
		PlacementUtils.register(context, PATCH_LEEK, configuredFeature.getOrThrow(TofuWorldFeatures.LEEK), NoiseThresholdCountPlacement.of(-0.8D, 5, 10), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(),
				CountPlacement.of(32),
				OffsetPlacement.ofTriangle(7, 3),
				BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));
		PlacementUtils.register(context, PATCH_LEEK_WASTE, configuredFeature.getOrThrow(TofuWorldFeatures.LEEK), CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(),
				CountPlacement.of(26),
				OffsetPlacement.ofTriangle(7, 3),
				BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));

		PlacementUtils.register(context, LEEK_BONEMEAL, configuredFeature.getOrThrow(TofuWorldFeatures.LEEK), PlacementUtils.isEmpty());

		PlacementUtils.register(context, BIG_LEEK, configuredFeature.getOrThrow(TofuWorldFeatures.BIG_LEEK), PlacementUtils.countExtra(3, 0.1F, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
		PlacementUtils.register(context, BIG_SPROUT, configuredFeature.getOrThrow(ModTreeFeatures.SPROUT),
				CountOnEveryLayerPlacement.of(5),
				BiomeFilter.biome());
		PlacementUtils.register(
				context,
				SPROUT_WATER_POOL,
				configuredFeature.getOrThrow(TofuWorldFeatures.SPROUT_WATER_POOL),
				CountPlacement.of(62),
				InSquarePlacement.spread(),
				PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT,
				EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_PREDICATE, 12),
				OffsetPlacement.vertical(ConstantInt.of(1)),
				BiomeFilter.biome()
		);


		PlacementUtils.register(context, TOFU_BUILDING, configuredFeature.getOrThrow(TofuWorldFeatures.TOFU_DRY_BUILDING), PlacementUtils.countExtra(2, 0.1F, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());

		PlacementUtils.register(context, PATCH_ZUNDA_TOFU_MUSHROOM, configuredFeature.getOrThrow(TofuWorldFeatures.ZUNDA_TOFU_MUSHROOM), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome(),
				CountPlacement.of(32),
				OffsetPlacement.ofTriangle(7, 3),
				BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE));
		PlacementUtils.register(context, BIG_ZUNDA_TOFU_MUSHROOM, configuredFeature.getOrThrow(ModVegetationFeatures.BIG_ZUNDA_TOFU_MUSHROOM), treePlacement(PlacementUtils.countExtra(1, 0.1F, 1), TofuBlocks.ZUNDA_TOFU_MUSHROOM.get()));

		PlacementUtils.register(context, TOFU_TREES_FOREST, configuredFeature.getOrThrow(ModVegetationFeatures.TOFU_TREES), treePlacement(PlacementUtils.countExtra(10, 0.1F, 1), TofuBlocks.SAPLING_TOFU.get()));
		PlacementUtils.register(context, TOFU_TREES_PLAINS, configuredFeature.getOrThrow(ModVegetationFeatures.TOFU_TREES), treePlacement(PlacementUtils.countExtra(0, 0.01F, 1), TofuBlocks.SAPLING_TOFU.get()));
	}

	private static ImmutableList.Builder<PlacementModifier> treePlacementBase(PlacementModifier p_195485_) {
		return ImmutableList.<PlacementModifier>builder().add(p_195485_).add(InSquarePlacement.spread()).add(TREE_THRESHOLD).add(PlacementUtils.HEIGHTMAP_OCEAN_FLOOR).add(BiomeFilter.biome());
	}

	public static List<PlacementModifier> treePlacement(PlacementModifier p_195480_) {
		return treePlacementBase(p_195480_).build();
	}

	public static List<PlacementModifier> treePlacement(PlacementModifier p_195482_, Block p_195483_) {
		return treePlacementBase(p_195482_).add(BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(p_195483_))).build();
	}

	private static List<PlacementModifier> orePlacement(PlacementModifier p_195347_, PlacementModifier p_195348_) {
		return List.of(p_195347_, InSquarePlacement.spread(), p_195348_, BiomeFilter.biome());
	}

	private static List<PlacementModifier> commonOrePlacement(int p_195344_, PlacementModifier p_195345_) {
		return orePlacement(CountPlacement.of(p_195344_), p_195345_);
	}

	private static List<PlacementModifier> rareOrePlacement(int p_195350_, PlacementModifier p_195351_) {
		return orePlacement(RarityFilter.onAverageOnceEvery(p_195350_), p_195351_);
	}
}
