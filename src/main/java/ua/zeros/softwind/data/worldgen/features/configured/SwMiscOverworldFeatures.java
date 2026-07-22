package ua.zeros.softwind.data.worldgen.features.configured;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.SulfurGaserDecorator;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.TreeLakeDecorator;
import ua.zeros.softwind.data.worldgen.features.placement.SwTreePlacements;
import ua.zeros.softwind.server.levelgen.feature.BetterLakeConfiguration;
import ua.zeros.softwind.server.levelgen.feature.SwGenFeatures;

import java.util.List;

@SuppressWarnings("deprecation")
public class SwMiscOverworldFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> LAKE_WATER = create("lake_water");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DECORATED_POT = create("patch_decorated_pot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BETTER_LAKE_WATER = create("better_lake_water");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OASIS = create("oasis");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SULFUR_GASER_LAKE = create("sulfur_gaser_lake");

    private static ResourceKey<ConfiguredFeature<?, ?>> create(String id) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<PlacedFeature> holderPlaced = context.lookup(Registries.PLACED_FEATURE);
        Holder<PlacedFeature> palm = holderPlaced.getOrThrow(SwTreePlacements.PALM);


        FeatureUtils.register(context, LAKE_WATER, Feature.LAKE, new LakeFeature.Configuration(BlockStateProvider.simple(Blocks.WATER.defaultBlockState()), BlockStateProvider.simple(Blocks.GRASS_BLOCK.defaultBlockState())));
        FeatureUtils.register(context, BETTER_LAKE_WATER, SwGenFeatures.BETTER_LAKE.get(),
                new BetterLakeConfiguration(
                        List.of(),
                        BlockStateProvider.simple(Blocks.WATER.defaultBlockState()),
                        BlockStateProvider.simple(Blocks.GRASS_BLOCK.defaultBlockState()),
                        BlockStateProvider.simple(Blocks.DIRT.defaultBlockState()),
                        3.0D, 4, true));

        FeatureUtils.register(context, OASIS, SwGenFeatures.BETTER_LAKE.get(),
                new BetterLakeConfiguration(
                        List.of(new TreeLakeDecorator(palm, 8, 3)),
                        BlockStateProvider.simple(Blocks.WATER.defaultBlockState()),
                        BlockStateProvider.simple(Blocks.GRASS_BLOCK.defaultBlockState()),
                        BlockStateProvider.simple(Blocks.DIRT.defaultBlockState()),
                        3.0D, 4, true));

        FeatureUtils.register(context, SULFUR_GASER_LAKE, SwGenFeatures.BETTER_LAKE.get(),
                new BetterLakeConfiguration(
                        List.of(new SulfurGaserDecorator(8, 30)),
                        BlockStateProvider.simple(Blocks.WATER.defaultBlockState()),
                        BlockStateProvider.simple(ModBlocks.SULFUR.get().defaultBlockState()),
                        BlockStateProvider.simple(ModBlocks.SULFUR.get().defaultBlockState()),
                        3.0D, 4, false));

        FeatureUtils.register(context, PATCH_DECORATED_POT, Feature.RANDOM_PATCH, new RandomPatchConfiguration(16, 6, 6, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.DECORATED_POT.defaultBlockState().setValue(BlockStateProperties.CRACKED, true))),
                BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        BlockPredicate.matchesBlocks(new BlockPos(0, 1, 0), Blocks.AIR),
                        BlockPredicate.not(BlockPredicate.matchesBlocks(new BlockPos(0, -1, 0), Blocks.DECORATED_POT)),
                        BlockPredicate.solid(new BlockPos(0, -1, 0))
                )
        )));
    }


}
