package ua.zeros.softwind.data.worldgen.features.placement;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;
import ua.zeros.softwind.data.worldgen.features.configured.SwVegetationFeatures;

import java.util.List;

// Ця генерація data використовується для генерації в біомах
public class SwVegetationPlacements {
    public static final ResourceKey<PlacedFeature> TREES_OLD_GROWTH_PINE_TAIGA = create("trees_old_growth_pine_taiga");
    public static final ResourceKey<PlacedFeature> TREES_OLD_GROWTH_SPRUCE_TAIGA = create("trees_old_growth_spruce_taiga");
    public static final ResourceKey<PlacedFeature> TREES_JACARANDA_FOREST = create("trees_jacaranda_forest");
    public static final ResourceKey<PlacedFeature> TREES_BIRCH_AND_OAK = create("trees_birch_and_oak");
    public static final ResourceKey<PlacedFeature> TREES_JUNGLE = create("trees_jungle");
    public static final ResourceKey<PlacedFeature> TREES_FLOWER_FOREST = create("trees_flower_forest");
    public static final ResourceKey<PlacedFeature> TREES_SAVANNA = create("trees_savanna");
    public static final ResourceKey<PlacedFeature> TREES_TAIGA = create("trees_taiga");
    public static final ResourceKey<PlacedFeature> TREES_SWAMP = create("trees_swamp");
    public static final ResourceKey<PlacedFeature> TREES_SEASONAL_FOREST = create("trees_seasonal_forest");
    public static final ResourceKey<PlacedFeature> TREES_MAPLE_FOREST = create("trees_maple_forest");
    public static final ResourceKey<PlacedFeature> TREES_CHERRY_FOREST = create("trees_cherry_forest");
    public static final ResourceKey<PlacedFeature> TREES_PALM = create("trees_palm");
    public static final ResourceKey<PlacedFeature> TREES_SNOWY_FOREST = create("trees_snowy_forest");
    public static final ResourceKey<PlacedFeature> TREES_BIRCH_FOREST = create("trees_birch_forest");
    public static final ResourceKey<PlacedFeature> PATCH_WATER_GRASS = create("patch_water_grass");
    public static final ResourceKey<PlacedFeature> PATCH_REED = create("patch_reed");
    public static final ResourceKey<PlacedFeature> PATCH_OLD_GROWTH = create("patch_old_growth");
    public static final ResourceKey<PlacedFeature> PATCH_POPPY = create("patch_poppy");
    public static final ResourceKey<PlacedFeature> PATCH_DANDELION = create("patch_dandelion");
    public static final ResourceKey<PlacedFeature> PATCH_TRUE_MELON = create("patch_true_melon");
    public static final ResourceKey<PlacedFeature> PATCH_BROWN_MUSHROOM_CAVE = create("patch_brown_mushroom_cave");
    public static final ResourceKey<PlacedFeature> PATCH_CHERRY_LEAF_CARPET = create("patch_cherry_leaf_carpet");
    public static final ResourceKey<PlacedFeature> PATCH_JACARANDA_LEAF_CARPET = create("patch_jacaranda_leaf_carpet");
    public static final ResourceKey<PlacedFeature> PATCH_LEAF = create("patch_leaf");
    public static final ResourceKey<PlacedFeature> PATCH_BIG_DANDELION = create("patch_big_dandelion");


    private static final PlacementModifier TREE_THRESHOLD = SurfaceWaterDepthFilter.forMaxDepth(0);

    private static ResourceKey<PlacedFeature> create(String id) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> holdergetter = context.lookup(Registries.CONFIGURED_FEATURE);
        Holder<ConfiguredFeature<?, ?>> palmTree = holdergetter.getOrThrow(SwTreeFeatures.PALM);
        Holder<ConfiguredFeature<?, ?>> reedPath = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_REED);
        Holder<ConfiguredFeature<?, ?>> waterGrassPath = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_WATER_GRASS);
        Holder<ConfiguredFeature<?, ?>> treesJacarandaForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_JACARANDA_FOREST);
        Holder<ConfiguredFeature<?, ?>> treesMapleForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_MAPLE_FOREST);
        Holder<ConfiguredFeature<?, ?>> treesCherryForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_CHERRY_FOREST);
        Holder<ConfiguredFeature<?, ?>> treesSeasonalForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_SEASONAL_FOREST);

        Holder<ConfiguredFeature<?, ?>> treesOldGrownPineTaiga = holdergetter.getOrThrow(SwVegetationFeatures.TREES_OLD_GROWTH_PINE_TAIGA);
        Holder<ConfiguredFeature<?, ?>> treesOldGrowthSpruceTaiga = holdergetter.getOrThrow(SwVegetationFeatures.TREES_OLD_GROWTH_SPRUCE_TAIGA);
        Holder<ConfiguredFeature<?, ?>> treesBirchAndOak = holdergetter.getOrThrow(SwVegetationFeatures.TREES_BIRCH_AND_OAK);
        Holder<ConfiguredFeature<?, ?>> treesJungle = holdergetter.getOrThrow(SwVegetationFeatures.TREES_JUNGLE);
        Holder<ConfiguredFeature<?, ?>> treesSwampOak = holdergetter.getOrThrow(TreeFeatures.SWAMP_OAK);
        Holder<ConfiguredFeature<?, ?>> treesTaiga = holdergetter.getOrThrow(VegetationFeatures.TREES_TAIGA);
        Holder<ConfiguredFeature<?, ?>> treesSavanna = holdergetter.getOrThrow(VegetationFeatures.TREES_SAVANNA);

        Holder<ConfiguredFeature<?, ?>> treesFlowerForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_FLOWER_FOREST);
        Holder<ConfiguredFeature<?, ?>> treesSnowyForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_SNOWY_FOREST);
        Holder<ConfiguredFeature<?, ?>> treesBirchForest = holdergetter.getOrThrow(SwVegetationFeatures.TREES_BIRCH_FOREST);

        Holder<ConfiguredFeature<?, ?>> patchOldGrowth = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_OLD_GROWTH);
        Holder<ConfiguredFeature<?, ?>> patchPoppy = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_POPPY);
        Holder<ConfiguredFeature<?, ?>> patchDandelion = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_DANDELION);
        Holder<ConfiguredFeature<?, ?>> patchTrueMelon = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_TRUE_MELON);
        Holder<ConfiguredFeature<?, ?>> patchBrownMushroomCave = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_BROWN_MUSHROOM_CAVE);

        Holder<ConfiguredFeature<?, ?>> patchCherryLeafCarped = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_CHERRY_LEAF_CARPET);
        Holder<ConfiguredFeature<?, ?>> patchJacarandaLeafCarped = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_JACARANDA_LEAF_CARPET);

        Holder<ConfiguredFeature<?, ?>> patchLeaf = holdergetter.getOrThrow(SwVegetationFeatures.PATH_LEAF);
        Holder<ConfiguredFeature<?, ?>> patchBigDandelion = holdergetter.getOrThrow(SwVegetationFeatures.PATCH_BIG_DANDELION);

        PlacementUtils.register(context, TREES_PALM, palmTree, treePlacementPalm(PlacementUtils.countExtra(2, 0.1F, 1)));
        PlacementUtils.register(context, TREES_OLD_GROWTH_PINE_TAIGA, treesOldGrownPineTaiga, treePlacement(weights(3, 1, 2)));
        PlacementUtils.register(context, TREES_OLD_GROWTH_SPRUCE_TAIGA, treesOldGrowthSpruceTaiga, treePlacement(weights(10, 1, 9)));
        PlacementUtils.register(context, TREES_CHERRY_FOREST, treesCherryForest, treePlacement(weights(9, 5, 7), Blocks.CHERRY_SAPLING));
        PlacementUtils.register(context, TREES_MAPLE_FOREST, treesMapleForest, treePlacement(PlacementUtils.countExtra(10, 0.1F, 1), ModBlocks.MAPLE_SAPLING.get()));
        PlacementUtils.register(context, TREES_SEASONAL_FOREST, treesSeasonalForest, treePlacement(weights(15, 8, 8)));
        PlacementUtils.register(context, TREES_JACARANDA_FOREST, treesJacarandaForest, treePlacement(weights(9, 5, 7)));
        PlacementUtils.register(context, TREES_BIRCH_AND_OAK, treesBirchAndOak, treePlacement(clampedNormal(10, 7, 2, 16)));
        PlacementUtils.register(context, TREES_JUNGLE, treesJungle, treePlacement(clampedNormal(20, 6, 10, 25)));
        PlacementUtils.register(context, TREES_FLOWER_FOREST, treesFlowerForest, treePlacement(clampedNormal(6, 6, 2, 16)));
        PlacementUtils.register(context, TREES_SAVANNA, treesSavanna, treePlacement(clampedNormal(1, 1, 0, 4)));
        PlacementUtils.register(context, TREES_TAIGA, treesTaiga, treePlacement(clampedNormal(10, 7, 2, 16)));
        PlacementUtils.register(context, TREES_SWAMP, treesSwampOak, treePlacement(clampedNormal(2, 2, 0, 4), Blocks.OAK_SAPLING));
        PlacementUtils.register(context, TREES_SNOWY_FOREST, treesSnowyForest, treePlacement(PlacementUtils.countExtra(10, 0.1F, 1)));
        PlacementUtils.register(context, TREES_BIRCH_FOREST, treesBirchForest, treePlacement(PlacementUtils.countExtra(10, 0.1F, 1)));

        PlacementUtils.register(context, PATCH_WATER_GRASS, waterGrassPath, CountPlacement.of(8), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_REED, reedPath, RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_OLD_GROWTH, patchOldGrowth, NoiseThresholdCountPlacement.of(-0.8, 5, 10), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_POPPY, patchPoppy, weights(0, 1, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_DANDELION, patchDandelion, weights(0, 1, 1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_TRUE_MELON, patchTrueMelon, RarityFilter.onAverageOnceEvery(300), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());


//        PlacementUtils.register(context, PATCH_CHERRY_LEAF_CARPET, patchCherryLeafCarped, NoiseThresholdCountPlacement.of(-0.8F, 5, 10), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());
//        PlacementUtils.register(context, PATCH_JACARANDA_LEAF_CARPET, patchJacarandaLeafCarped, NoiseThresholdCountPlacement.of(-0.8F, 5, 10), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());

        PlacementUtils.register(context, PATCH_CHERRY_LEAF_CARPET, patchCherryLeafCarped, RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_JACARANDA_LEAF_CARPET, patchJacarandaLeafCarped, RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());

        PlacementUtils.register(context, PATCH_LEAF, patchLeaf, NoiseThresholdCountPlacement.of(-0.8D, 5, 10), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());
        PlacementUtils.register(context, PATCH_BIG_DANDELION, patchBigDandelion, RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());



        PlacementUtils.register(context, PATCH_BROWN_MUSHROOM_CAVE, patchBrownMushroomCave, getMushroomPlacement());
    }

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private static List<PlacementModifier> getMushroomPlacement() {
        ImmutableList.Builder<PlacementModifier> builder = ImmutableList.builder();
        builder.add(CountPlacement.of(2));
        builder.add(InSquarePlacement.spread());
        builder.add(HeightRangePlacement.uniform(VerticalAnchor.absolute(10), VerticalAnchor.absolute(60)));
        builder.add(BiomeFilter.biome());
        return builder.build();
    }

    private static ImmutableList.Builder<PlacementModifier> treePlacementBase(PlacementModifier placementModifier) {
        return ImmutableList.<PlacementModifier>builder().add(placementModifier).add(InSquarePlacement.spread()).add(TREE_THRESHOLD).add(PlacementUtils.HEIGHTMAP_OCEAN_FLOOR).add(BiomeFilter.biome());
    }

    public static List<PlacementModifier> treePlacement(PlacementModifier placementModifier) {
        return treePlacementBase(placementModifier).build();
    }

    public static List<PlacementModifier> treePlacement(PlacementModifier placementModifier, Block sapling) {
        return treePlacementBase(placementModifier).add(BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(sapling.defaultBlockState(), BlockPos.ZERO))).build();
    }

    public static List<PlacementModifier> treePlacementPalm(PlacementModifier placementModifier) {
        return treePlacementBase(placementModifier).add(BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(BlockPos.ZERO.below(), Blocks.SAND))).build();
    }

    ///  Weights  //////////////////////////////////////////////////////////////////////////////////////////////////////
    public static PlacementModifier clampedNormal(int mean, int deviation, int min_inclusive, int max_inclusive) {
        return CountPlacement.of(ClampedNormalInt.of(mean, deviation, min_inclusive, max_inclusive));
    }

    public static PlacementModifier weights(int count, int weight, int count1) {
        return weights(count, weight, count1, 1);
    }

    public static PlacementModifier weights(int count, int weight, int count1, int weight1) {
        SimpleWeightedRandomList<IntProvider> simpleweightedrandomlist = SimpleWeightedRandomList.<IntProvider>builder().add(ConstantInt.of(count), weight).add(ConstantInt.of(count1), weight1).build();
        return CountPlacement.of(new WeightedListInt(simpleweightedrandomlist));
    }
}
