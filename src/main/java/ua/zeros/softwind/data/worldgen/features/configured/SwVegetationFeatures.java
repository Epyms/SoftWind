package ua.zeros.softwind.data.worldgen.features.configured;

import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.TreePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.material.Fluids;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.block.ReedBlock;
import ua.zeros.softwind.block.WaterGrassBlock;
import ua.zeros.softwind.data.worldgen.features.placement.SwTreePlacements;

import java.util.List;

public class SwVegetationFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_REED = create("patch_reed");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WATER_GRASS = create("patch_water_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_PINE_TAIGA = create("trees_old_growth_pine_taiga");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_SPRUCE_TAIGA = create("trees_old_growth_spruce_taiga");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_JACARANDA_FOREST = create("trees_jacaranda_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_SEASONAL_FOREST = create("trees_seasonal_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_MAPLE_FOREST = create("trees_maple_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_CHERRY_FOREST = create("trees_cherry_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_FLOWER_FOREST = create("trees_flower_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_JUNGLE = create("trees_jungle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_SNOWY_FOREST = create("trees_snowy_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIRCH_FOREST = create("trees_birch_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIRCH_AND_OAK = create("trees_birch_and_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_OLD_GROWTH = create("patch_old_growth");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_POPPY = create("patch_poppy");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DANDELION = create("patch_dandelion");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_TRUE_MELON = create("patch_true_melon");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BROWN_MUSHROOM_CAVE = create("patch_brown_mushroom_cave");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATH_LEAF = create("patch_leaf");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BIG_DANDELION = create("patch_big_dandelion");


    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_CHERRY_LEAF_CARPET = create("patch_cherry_leaf_carpet");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_JACARANDA_LEAF_CARPET = create("patch_jacaranda_leaf_carpet");

    private static ResourceKey<ConfiguredFeature<?, ?>> create(String id) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
//        HolderGetter<ConfiguredFeature<?, ?>> holderConfigured = context.lookup(Registries.CONFIGURED_FEATURE);
        HolderGetter<PlacedFeature> holderPlaced = context.lookup(Registries.PLACED_FEATURE);
        Holder<PlacedFeature> fancyJacaranda = holderPlaced.getOrThrow(SwTreePlacements.FANCY_JACARANDA);
        Holder<PlacedFeature> fancyFloweringOak = holderPlaced.getOrThrow(SwTreePlacements.FANCY_FLOWERING_OAK);
//        Holder<PlacedFeature> cherryBees005 = holderPlaced.getOrThrow(TreePlacements.CHERRY_BEES_005);
        Holder<PlacedFeature> spruceChecked = holderPlaced.getOrThrow(TreePlacements.SPRUCE_CHECKED);
        Holder<PlacedFeature> fancyMaple = holderPlaced.getOrThrow(SwTreePlacements.FANCY_MAPLE);
        Holder<PlacedFeature> maple = holderPlaced.getOrThrow(SwTreePlacements.MAPLE);
        Holder<PlacedFeature> oak = holderPlaced.getOrThrow(TreePlacements.OAK_CHECKED);
        Holder<PlacedFeature> birch = holderPlaced.getOrThrow(TreePlacements.BIRCH_CHECKED);
//        Holder<PlacedFeature> fancyOakBees002 = holderPlaced.getOrThrow(TreePlacements.FANCY_OAK_BEES_002);
//        Holder<PlacedFeature> fancyOakBees0002 = holderPlaced.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002);
        Holder<PlacedFeature> oakBees002 = holderPlaced.getOrThrow(TreePlacements.OAK_BEES_002);
        Holder<PlacedFeature> birchBees002 = holderPlaced.getOrThrow(TreePlacements.BIRCH_BEES_002);
        Holder<PlacedFeature> birchBees0002 = holderPlaced.getOrThrow(TreePlacements.BIRCH_BEES_0002_PLACED);
        Holder<PlacedFeature> fancyBirchBees0002 = holderPlaced.getOrThrow(SwTreePlacements.FANCY_BIRCH_BEES_005);
        Holder<PlacedFeature> yellowBirch = holderPlaced.getOrThrow(SwTreePlacements.YELLOW_BIRCH);
        Holder<PlacedFeature> fancyYellowBirch = holderPlaced.getOrThrow(SwTreePlacements.FANCY_YELLOW_BIRCH);
        Holder<PlacedFeature> fancyOakChecked = holderPlaced.getOrThrow(TreePlacements.FANCY_OAK_CHECKED);
        Holder<PlacedFeature> jungleBush = holderPlaced.getOrThrow(TreePlacements.JUNGLE_BUSH);
        Holder<PlacedFeature> megaJungleTree = holderPlaced.getOrThrow(SwTreePlacements.MEGA_JUNGLE);

        Holder<PlacedFeature> seasonalOak = holderPlaced.getOrThrow(SwTreePlacements.SEASONAL_OAK_LEAF_LITTER);
        Holder<PlacedFeature> fancySeasonalOakBees002 = holderPlaced.getOrThrow(SwTreePlacements.FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_002);
        Holder<PlacedFeature> fancySeasonalOakBees0002 = holderPlaced.getOrThrow(SwTreePlacements.FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_0002);

        Holder<PlacedFeature> betaBigOak = holderPlaced.getOrThrow(SwTreePlacements.BETA_BIG_OAK);
        Holder<PlacedFeature> betaBigOakBees002 = holderPlaced.getOrThrow(SwTreePlacements.BETA_BIG_OAK_BEES_002);
        Holder<PlacedFeature> betaBigOakBees0002 = holderPlaced.getOrThrow(SwTreePlacements.BETA_BIG_OAK_BEES_0002);

        Holder<PlacedFeature> fancyCherryBees005 = holderPlaced.getOrThrow(SwTreePlacements.FANCY_CHERRY_BEES_005);

//        Holder<PlacedFeature> megaSpruceChecked = holderPlaced.getOrThrow(TreePlacements.MEGA_SPRUCE_CHECKED);
//        Holder<PlacedFeature> pineChecked = holderPlaced.getOrThrow(TreePlacements.PINE_CHECKED);
        Holder<PlacedFeature> tallSpruce = holderPlaced.getOrThrow(SwTreePlacements.TALL_SPRUCE);

        FeatureUtils.register(context, TREES_JACARANDA_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(fancyFloweringOak, 0.3F)), fancyJacaranda));
        FeatureUtils.register(context, TREES_SEASONAL_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(fancySeasonalOakBees0002, 0.05F), new WeightedPlacedFeature(fancySeasonalOakBees002, 0.2F), new WeightedPlacedFeature(maple, 0.2F), new WeightedPlacedFeature(yellowBirch, 0.3F), new WeightedPlacedFeature(fancyMaple, 0.1F), new WeightedPlacedFeature(fancyYellowBirch, 0.1F)), seasonalOak));
        FeatureUtils.register(context, TREES_MAPLE_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(spruceChecked, 0.1F), new WeightedPlacedFeature(fancyMaple, 0.3F)), maple));
        FeatureUtils.register(context, TREES_CHERRY_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(fancyFloweringOak, 0.3F)), fancyCherryBees005));
        FeatureUtils.register(context, TREES_FLOWER_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(birchBees002, 0.2F), new WeightedPlacedFeature(fancyFloweringOak, 0.2F), new WeightedPlacedFeature(betaBigOakBees002, 0.1F)), oakBees002));
        FeatureUtils.register(context, TREES_JUNGLE, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(fancyOakChecked, 0.2F), new WeightedPlacedFeature(jungleBush, 0.5F)), megaJungleTree));

        FeatureUtils.register(context, TREES_SNOWY_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(betaBigOak, 0.3F), new WeightedPlacedFeature(fancyOakChecked, 0.1F), new WeightedPlacedFeature(birch, 0.1F)), oak));
        FeatureUtils.register(context, TREES_BIRCH_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(birchBees0002, 0.2F), new WeightedPlacedFeature(fancyBirchBees0002, 0.2F)), birch));
        FeatureUtils.register(context, TREES_BIRCH_AND_OAK, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(birchBees0002, 0.2F), new WeightedPlacedFeature(betaBigOakBees0002, 0.1F)), betaBigOakBees0002));

        FeatureUtils.register(context, TREES_OLD_GROWTH_PINE_TAIGA, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(), tallSpruce));
        FeatureUtils.register(context, TREES_OLD_GROWTH_SPRUCE_TAIGA, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(tallSpruce, 0.33333334F), new WeightedPlacedFeature(tallSpruce, 0.33333334F)), spruceChecked));

        ///  Листя на землі  ///////////////////////////////////////////////////////////////////////////////////////////
        SimpleWeightedRandomList.Builder<BlockState> builder = SimpleWeightedRandomList.builder();
        for(int i = 1; i <= 4; ++i) {
            for(Direction direction : Direction.Plane.HORIZONTAL) {
                builder.add(SwBlocks.LEAF_LITTER.get().defaultBlockState().setValue(PinkPetalsBlock.AMOUNT, i).setValue(PinkPetalsBlock.FACING, direction), 1);
            }
        }
        FeatureUtils.register(context, PATH_LEAF, Feature.RANDOM_PATCH, new RandomPatchConfiguration(30, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(builder)))));


        ///  Кульбабки  ////////////////////////////////////////////////////////////////////////////////////////////////
        FeatureUtils.register(context, PATCH_BIG_DANDELION, Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(
                                new WeightedStateProvider(
                                        SimpleWeightedRandomList.<BlockState>builder()
                                                .add(SwBlocks.BIG_DANDELION.get().defaultBlockState(), 1)
                                                .add(Blocks.DANDELION.defaultBlockState(), 1)
                                                .build()
                                )
                        )
                )
        );


        ///  Килимки з листя  //////////////////////////////////////////////////////////////////////////////////////////
        FeatureUtils.register(context, PATCH_CHERRY_LEAF_CARPET, Feature.FLOWER, new RandomPatchConfiguration(96, 7, 7, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(SwBlocks.CHERRY_LEAF_CARPET.get())), BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        BlockPredicate.anyOf(
                                BlockPredicate.matchesFluids(new BlockPos(0, -1, 0), Fluids.WATER),
                                BlockPredicate.solid(new BlockPos(0, -1, 0))
                        )
                ))));

        FeatureUtils.register(context, PATCH_JACARANDA_LEAF_CARPET, Feature.FLOWER, new RandomPatchConfiguration(96, 7, 7, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(SwBlocks.JACARANDA_LEAF_CARPET.get())), BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        BlockPredicate.anyOf(
                                BlockPredicate.matchesFluids(new BlockPos(0, -1, 0), Fluids.WATER),
                                BlockPredicate.solid(new BlockPos(0, -1, 0))
                        )
                ))));


        ///  WaterGrass  ///////////////////////////////////////////////////////////////////////////////////////////////
        FeatureUtils.register(context, PATCH_WATER_GRASS, Feature.RANDOM_PATCH, new RandomPatchConfiguration(128, 10, 2, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(SwBlocks.WATER_GRASS.get().defaultBlockState().setValue(WaterGrassBlock.WATERLOGGED, true))),
                BlockPredicate.allOf(
                        BlockPredicate.matchesFluids(Fluids.WATER)
                )
        )));

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        FeatureUtils.register(context, PATCH_BROWN_MUSHROOM_CAVE, Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.BROWN_MUSHROOM))));
        FeatureUtils.register(context, PATCH_POPPY, Feature.FLOWER, new RandomPatchConfiguration(64, 7, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.POPPY)), BlockPredicate.ONLY_IN_AIR_PREDICATE)));
        FeatureUtils.register(context, PATCH_DANDELION, Feature.FLOWER, new RandomPatchConfiguration(64, 7, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.DANDELION)), BlockPredicate.ONLY_IN_AIR_PREDICATE)));
        FeatureUtils.register(context, PATCH_TRUE_MELON, Feature.RANDOM_PATCH, new RandomPatchConfiguration(96, 7, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(SwBlocks.TRUE_MELON.get().defaultBlockState(), 10)
                        .add(SwBlocks.CARVED_TRUE_MELON.get().defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.NORTH), 2)
                        .add(SwBlocks.CARVED_TRUE_MELON.get().defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.SOUTH), 2)
                        .add(SwBlocks.CARVED_TRUE_MELON.get().defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.EAST), 2)
                        .add(SwBlocks.CARVED_TRUE_MELON.get().defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.WEST), 2)
                )),
                BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), Blocks.GRASS_BLOCK))
        )));

        FeatureUtils.register(context, PATCH_OLD_GROWTH, Feature.RANDOM_PATCH, new RandomPatchConfiguration(50, 16, 16, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(Blocks.GRASS.defaultBlockState(), 50).add(Blocks.FERN.defaultBlockState(), 100))),
                BlockPredicate.ONLY_IN_AIR_PREDICATE
        )));

        FeatureUtils.register(context, PATCH_REED, Feature.RANDOM_PATCH, new RandomPatchConfiguration(64, 7, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(SwBlocks.REED.get().defaultBlockState().setValue(ReedBlock.WATERLOGGED, true))),
                BlockPredicate.allOf(
                        BlockPredicate.matchesFluids(Fluids.WATER),
                        BlockPredicate.matchesBlocks(new BlockPos(0, 1, 0), Blocks.AIR),
                        BlockPredicate.anyOf(
                                BlockPredicate.solid(new BlockPos(-1, 0, 0)),
                                BlockPredicate.solid(new BlockPos(-1, 0, 1)),
                                BlockPredicate.solid(new BlockPos(0, 0, 1)),
                                BlockPredicate.solid(new BlockPos(1, 0, 1)),
                                BlockPredicate.solid(new BlockPos(1, 0, 0)),
                                BlockPredicate.solid(new BlockPos(1, 0, -1)),
                                BlockPredicate.solid(new BlockPos(0, 0, -1)),
                                BlockPredicate.solid(new BlockPos(-1, 0, -1))
                        )
                )
        )));
    }
}
