package ua.zeros.softwind.data.worldgen.features.configured;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.*;
import net.minecraft.world.level.levelgen.feature.trunkplacers.DarkOakTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.data.worldgen.features.foliageplacers.PalmFoliagePlacer;
import ua.zeros.softwind.data.worldgen.features.treedecorators.CustomLeaveVineDecorator;
import ua.zeros.softwind.data.worldgen.features.treedecorators.LeafLitterDecorator;
import ua.zeros.softwind.data.worldgen.features.trunkplacers.PalmTrunkPlacer;
import ua.zeros.softwind.server.levelgen.feature.BetaBigTreeConfiguration;
import ua.zeros.softwind.server.levelgen.feature.SwGenFeatures;

import java.util.List;

public class SwTreeFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_FLOWERING_OAK = create("fancy_flowering_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_OAK = create("flowering_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_JACARANDA = create("fancy_jacaranda");
    public static final ResourceKey<ConfiguredFeature<?, ?>> JACARANDA = create("jacaranda");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILLOW = create("willow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_MAPLE = create("fancy_maple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAPLE = create("maple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PALM = create("palm");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_JUNGLE = create("mega_jungle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_BIRCH = create("yellow_birch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_YELLOW_BIRCH = create("fancy_yellow_birch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_SPRUCE_PODZOL = create("tall_spruce_podzol");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_SPRUCE = create("tall_spruce");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_CHERRY = create("fancy_cherry");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_CHERRY_BEES_005 = create("fancy_cherry_bees_005");

    // Осінні дерева з опалим листям
    public static final ResourceKey<ConfiguredFeature<?, ?>> SEASONAL_OAK_LEAF_LITTER = create("seasonal_oak_leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SEASONAL_OAK_LEAF_LITTER_BEES_005 = create("seasonal_oak_leaf_litter_bees_005");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_SEASONAL_OAK_LEAF_LITTER = create("fancy_seasonal_oak_leaf_litter_bees_002");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_005 = create("fancy_seasonal_oak_leaf_litter_bees_0002");
    // Осінні дерева без опалого листя
    public static final ResourceKey<ConfiguredFeature<?, ?>> SEASONAL_OAK = create("seasonal_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_SEASONAL_OAK = create("fancy_seasonal_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_SEASONAL_OAK_BEES_002 = create("fancy_seasonal_oak_bees_002");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_SEASONAL_OAK_BEES_0002 = create("fancy_seasonal_oak_bees_0002");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_BIRCH = create("fancy_birch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_BIRCH_BEES_005 = create("fancy_birch_bees_005");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_BIRCH_BEES_0002 = create("fancy_birch_bees_0002");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_ALPHA_OAK = create("fancy_alpha_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_ALPHA_OAK_BEES_002 = create("fancy_alpha_oak_bees_002");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ALPHA_OAK = create("alpha_oak");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BETA_BIG_OAK = create("beta_big_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BETA_BIG_OAK_BEES_0002 = create("beta_big_oak_bees_0002");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BETA_BIG_OAK_BEES_002 = create("beta_big_oak_bees_002");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BETA_BIG_OAK_BEES_005 = create("beta_big_oak_bees_005");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BETA_BIG_OAK_BEES = create("beta_big_oak_bees");

    private static ResourceKey<ConfiguredFeature<?, ?>> create(String id) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
//        FeatureUtils.register(context, BETA_BIG_OAK, SwGenFeatures.BETA_BIG_OAK_TREE.get(), new BetaBigTreeConfiguration(12, 1D, 1D, BlockStateProvider.simple(Blocks.OAK_LOG), BlockStateProvider.simple(Blocks.OAK_LEAVES), List.of()));

        BeehiveDecorator beehive0002 = new BeehiveDecorator(0.002F);
//        BeehiveDecorator beehive001 = new BeehiveDecorator(0.01F);
        BeehiveDecorator beehive002 = new BeehiveDecorator(0.02F);
        BeehiveDecorator beehive005 = new BeehiveDecorator(0.05F);
        BeehiveDecorator beehive1 = new BeehiveDecorator(1.0F);

        ///  Опале листя
        SimpleWeightedRandomList.Builder<BlockState> leafLitterBuilder = SimpleWeightedRandomList.builder();
        for(int i = 1; i <= 4; ++i) {
            for(Direction direction : Direction.Plane.HORIZONTAL) {
                leafLitterBuilder.add(SwBlocks.LEAF_LITTER.get().defaultBlockState().setValue(PinkPetalsBlock.AMOUNT, i).setValue(PinkPetalsBlock.FACING, direction), 1);
            }
        }
        LeafLitterDecorator leafLitterDecorator = new LeafLitterDecorator(new WeightedStateProvider(leafLitterBuilder.build()), new ProbabilityFeatureConfiguration(0.2F));

        // Пишні бета дуби
        FeatureUtils.register(context, BETA_BIG_OAK, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, List.of()));
        FeatureUtils.register(context, BETA_BIG_OAK_BEES_0002, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, List.of(beehive0002)));
        FeatureUtils.register(context, BETA_BIG_OAK_BEES_002, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, List.of(beehive002)));
        FeatureUtils.register(context, BETA_BIG_OAK_BEES_005, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, List.of(beehive005)));
        FeatureUtils.register(context, BETA_BIG_OAK_BEES, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, List.of(beehive1)));

        // Вишня
        FeatureUtils.register(context, FANCY_CHERRY, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.CHERRY_LOG, Blocks.CHERRY_LEAVES, List.of()));
        FeatureUtils.register(context, FANCY_CHERRY_BEES_005, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.CHERRY_LOG, Blocks.CHERRY_LEAVES, List.of(beehive005)));

        // Альфа дерева
        FeatureUtils.register(context, FANCY_ALPHA_OAK, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.ALPHA_LEAVES.get(), List.of()));
        FeatureUtils.register(context, FANCY_ALPHA_OAK_BEES_002, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.ALPHA_LEAVES.get(), List.of(beehive002)));
        FeatureUtils.register(context, ALPHA_OAK, Feature.TREE, createSimpleTree(Blocks.OAK_LOG, SwBlocks.ALPHA_LEAVES.get()).build());

        // Осінні дерева
        FeatureUtils.register(context, SEASONAL_OAK, Feature.TREE, createSimpleTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get()).build());
        FeatureUtils.register(context, FANCY_SEASONAL_OAK, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get(), List.of()));
        FeatureUtils.register(context, FANCY_SEASONAL_OAK_BEES_002, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get(), List.of(beehive002)));
        FeatureUtils.register(context, FANCY_SEASONAL_OAK_BEES_0002, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get(), List.of(beehive0002)));
        // з бджолами та опалим листям
        FeatureUtils.register(context, SEASONAL_OAK_LEAF_LITTER, Feature.TREE, createSimpleTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get()).decorators(List.of(leafLitterDecorator)).build());
        FeatureUtils.register(context, SEASONAL_OAK_LEAF_LITTER_BEES_005, Feature.TREE, createSimpleTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get()).decorators(List.of(leafLitterDecorator, beehive005)).build());
        FeatureUtils.register(context, FANCY_SEASONAL_OAK_LEAF_LITTER, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get(), List.of(leafLitterDecorator)));
        FeatureUtils.register(context, FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_005, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.OAK_LOG, SwBlocks.FALLING_LEAVES.get(), List.of(leafLitterDecorator, beehive005)));

        // Пишні берези
        FeatureUtils.register(context, FANCY_BIRCH, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, List.of()));
        FeatureUtils.register(context, FANCY_BIRCH_BEES_005, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, List.of(beehive005)));
        FeatureUtils.register(context, FANCY_BIRCH_BEES_0002, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, List.of(beehive0002)));

        // Модові пишні дерева
        FeatureUtils.register(context, FANCY_FLOWERING_OAK, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakRandomLeavesTree(SwBlocks.WILLOW_LOG.get(), Blocks.OAK_LEAVES, SwBlocks.FLOWERING_OAK_LEAVES.get(), List.of()));
        FeatureUtils.register(context, FANCY_JACARANDA, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(SwBlocks.JACARANDA_LOG.get(), SwBlocks.JACARANDA_LEAVES.get(), List.of()));
        FeatureUtils.register(context, FANCY_MAPLE, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(SwBlocks.MAPLE_LOG.get(), SwBlocks.MAPLE_LEAVES.get(), List.of()));
        FeatureUtils.register(context, FANCY_YELLOW_BIRCH, SwGenFeatures.BETA_BIG_OAK_TREE.get(), createBigBetaOakTree(Blocks.BIRCH_LOG, SwBlocks.YELLOW_BIRCH_LEAVES.get(), List.of()));

//        FeatureUtils.register(context, FANCY_FLOWERING_OAK, Feature.TREE, createSimpleFancyRandomLeavesTree(ModBlocks.WILLOW_LOG.get(), Blocks.OAK_LEAVES, ModBlocks.FLOWERING_OAK_LEAVES.get()).build());
        FeatureUtils.register(context, FLOWERING_OAK, Feature.TREE, createSimpleRandomLeavesTree(SwBlocks.WILLOW_LOG.get(), Blocks.OAK_LEAVES, SwBlocks.FLOWERING_OAK_LEAVES.get()).build());
//        FeatureUtils.register(context, FANCY_JACARANDA, Feature.TREE, createSimpleFancyTree(ModBlocks.JACARANDA_LOG.get(), ModBlocks.JACARANDA_LEAVES.get()).build());
        FeatureUtils.register(context, JACARANDA, Feature.TREE, createSimpleTree(SwBlocks.JACARANDA_LOG.get(), SwBlocks.JACARANDA_LEAVES.get()).build());
//        FeatureUtils.register(context, FANCY_MAPLE, Feature.TREE, createSimpleFancyTree(ModBlocks.MAPLE_LOG.get(), ModBlocks.MAPLE_LEAVES.get()).build());
        FeatureUtils.register(context, MAPLE, Feature.TREE, createSimpleTree(SwBlocks.MAPLE_LOG.get(), SwBlocks.MAPLE_LEAVES.get()).build());
//        FeatureUtils.register(context, FANCY_YELLOW_BIRCH, Feature.TREE, createSimpleFancyTree(Blocks.BIRCH_LOG, ModBlocks.YELLOW_BIRCH_LEAVES.get()).build());
        FeatureUtils.register(context, YELLOW_BIRCH, Feature.TREE, createSimpleTree(Blocks.BIRCH_LOG, SwBlocks.YELLOW_BIRCH_LEAVES.get()).build());

        // Цікаве дерево по формі
//        FeatureUtils.register(context, PALM_TREE, Feature.TREE, (new TreeConfiguration.TreeConfigurationBuilder(
//                BlockStateProvider.simple(Blocks.JUNGLE_LOG),
//                new ForkingTrunkPlacer(6, 7, 7),
//                BlockStateProvider.simple(ModBlocks.PALM_LEAVES.get()),
//                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F),
//                new TwoLayersFeatureSize(1, 0, 2)
//        )).ignoreVines().build());

        FeatureUtils.register(context, TALL_SPRUCE_PODZOL, Feature.TREE, (new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.SPRUCE_LOG),
                new StraightTrunkPlacer(14, 4, 2),
                BlockStateProvider.simple(Blocks.SPRUCE_LEAVES),
                new SpruceFoliagePlacer(UniformInt.of(2, 2), UniformInt.of(1, 1), UniformInt.of(2, 3)),
                new TwoLayersFeatureSize(2, 0, 4)
        )).ignoreVines().decorators(ImmutableList.of(new AlterGroundDecorator(BlockStateProvider.simple(Blocks.PODZOL)))).build());

        FeatureUtils.register(context, TALL_SPRUCE, Feature.TREE, (new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.SPRUCE_LOG),
                new StraightTrunkPlacer(14, 4, 2),
                BlockStateProvider.simple(Blocks.SPRUCE_LEAVES),
                new SpruceFoliagePlacer(UniformInt.of(2, 2), UniformInt.of(1, 1), UniformInt.of(2, 3)),
                new TwoLayersFeatureSize(2, 0, 4)
        )).ignoreVines().build());

        FeatureUtils.register(context, PALM, Feature.TREE, (new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.JUNGLE_LOG),
                new PalmTrunkPlacer(7, 5, 0, UniformInt.of(4, 5), new WeightedListInt(SimpleWeightedRandomList.<IntProvider>builder().add(ConstantInt.of(0), 20).add(UniformInt.of(0, 2), 15).add(UniformInt.of(0, 5), 5).build())),
                BlockStateProvider.simple(SwBlocks.PALM_LEAVES.get()),
                new PalmFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5)),
                new TwoLayersFeatureSize(1, 0, 2)
        )).ignoreVines().build());

        FeatureUtils.register(context, MEGA_JUNGLE, Feature.TREE, (new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.JUNGLE_LOG),
                new DarkOakTrunkPlacer(10, 2, 19),
                BlockStateProvider.simple(Blocks.JUNGLE_LEAVES),
                new FancyFoliagePlacer(ConstantInt.of(3), ConstantInt.of(1), 4),
                new TwoLayersFeatureSize(1, 1, 2)
        )).ignoreVines().decorators(ImmutableList.of(TrunkVineDecorator.INSTANCE, new LeaveVineDecorator(0.0F))).build());

        FeatureUtils.register(context, WILLOW, Feature.TREE, createStraightBlobTree(SwBlocks.WILLOW_LOG.get(), SwBlocks.WILLOW_LEAVES.get(), 5, 3, 0, 3).decorators(ImmutableList.of(new CustomLeaveVineDecorator(0.25F, SwBlocks.WILLOW_VINE.get()))).build());
    }

    // створення великого дуба з бети
    private static BetaBigTreeConfiguration createBigBetaOakTree(Block log, Block leaves, List<TreeDecorator> decorators) {
        return new BetaBigTreeConfiguration(12, 1D, 1D, BlockStateProvider.simple(log), BlockStateProvider.simple(leaves), decorators);
    }

    private static BetaBigTreeConfiguration createBigBetaOakRandomLeavesTree(Block log, Block leaves, Block leaves2, List<TreeDecorator> decorators) {
        return new BetaBigTreeConfiguration(12, 1D, 1D, BlockStateProvider.simple(log), new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(leaves.defaultBlockState(), 3).add(leaves2.defaultBlockState(), 1)), decorators);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createStraightBlobTree(Block p_195147_, Block p_195148_, int baseHeight, int heightRandA, int heightRandB, int foliageHeight) {
        return new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(p_195147_), new StraightTrunkPlacer(baseHeight, heightRandA, heightRandB), BlockStateProvider.simple(p_195148_), new BlobFoliagePlacer(ConstantInt.of(foliageHeight), ConstantInt.of(0), 3), new TwoLayersFeatureSize(1, 0, 1));
    }

    // створення звичайного малого дерева
    private static TreeConfiguration.TreeConfigurationBuilder createSimpleTree(Block log, Block leaves) {
        return createStraightBlobTree(log, leaves, 4, 2, 0, 2).ignoreVines();
    }

//    // створення пишного дерева, як великий дуб
//    private static TreeConfiguration.TreeConfigurationBuilder createSimpleFancyTree(Block log, Block leaves) {
//        return (new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(log), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(leaves), new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4), new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)))).ignoreVines();
//    }

    // створення квітучого дуба з випадковим квітучим листям
    private static TreeConfiguration.TreeConfigurationBuilder createSimpleRandomLeavesTree(Block log, Block leaves, Block leaves2) {
        return new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(log), new StraightTrunkPlacer(4, 2, 0), new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(leaves.defaultBlockState(), 3).add(leaves2.defaultBlockState(), 1)), new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3), new TwoLayersFeatureSize(1, 0, 1));
    }

//    private static TreeConfiguration.TreeConfigurationBuilder createSimpleFancyRandomLeavesTree(Block log, Block leaves, Block leaves2) {
//        return (new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(log), new FancyTrunkPlacer(3, 11, 0), new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(leaves.defaultBlockState(), 3).add(leaves2.defaultBlockState(), 1)), new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4), new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)))).ignoreVines();
//    }


//    private static TreeConfiguration.TreeConfigurationBuilder createOak() {
//        return createStraightBlobTree(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 4, 2, 0, 2).ignoreVines();
//    }
//
//    private static TreeConfiguration.TreeConfigurationBuilder createBirch() {
//        return createStraightBlobTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 0, 2).ignoreVines();
//    }
//
//    private static TreeConfiguration.TreeConfigurationBuilder createSuperBirch() {
//        return createStraightBlobTree(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 6, 2).ignoreVines();
//    }
//
//    private static TreeConfiguration.TreeConfigurationBuilder createJungleTree() {
//        return createStraightBlobTree(Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, 4, 8, 0, 2);
//    }
//
//    private static TreeConfiguration.TreeConfigurationBuilder createFancyOak() {
//        return (new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(Blocks.OAK_LEAVES), new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4), new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)))).ignoreVines();
//    }
//
//    private static TreeConfiguration.TreeConfigurationBuilder cherry() {
//        return (new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.CHERRY_LOG), new CherryTrunkPlacer(7, 1, 0, new WeightedListInt(SimpleWeightedRandomList.<IntProvider>builder().add(ConstantInt.of(1), 1).add(ConstantInt.of(2), 1).add(ConstantInt.of(3), 1).build()), UniformInt.of(2, 4), UniformInt.of(-4, -3), UniformInt.of(-1, 0)), BlockStateProvider.simple(Blocks.CHERRY_LEAVES), new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F), new TwoLayersFeatureSize(1, 0, 2))).ignoreVines();
//    }
}
