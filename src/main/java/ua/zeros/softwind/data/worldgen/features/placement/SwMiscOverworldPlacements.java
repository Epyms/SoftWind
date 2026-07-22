package ua.zeros.softwind.data.worldgen.features.placement;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.configured.SwMiscOverworldFeatures;

public class SwMiscOverworldPlacements {
    public static final ResourceKey<PlacedFeature> LAKE_WATER_SURFACE = create("lake_water_surface");

//    public static final ResourceKey<PlacedFeature> BETTER_LAKE_WATER_SURFACE = create("better_lake_water_surface");
    public static final ResourceKey<PlacedFeature> OASIS = create("oasis");
    public static final ResourceKey<PlacedFeature> SULFUR_GASER_LAKE = create("sulfur_gaser_lake");

    public static final ResourceKey<PlacedFeature> LAKE_WATER_EXTRA = create("lake_water_surface_extra");
    public static final ResourceKey<PlacedFeature> LAKE_WATER_EXTRA_TWO = create("lake_water_surface_extra_two");
    public static final ResourceKey<PlacedFeature> PATCH_DECORATED_POT = create("patch_decorated_pot");

    private static ResourceKey<PlacedFeature> create(String id) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> holdergetter = context.lookup(Registries.CONFIGURED_FEATURE);
//        Holder<ConfiguredFeature<?, ?>> lakeWater = holdergetter.getOrThrow(SwMiscOverworldFeatures.LAKE_WATER);
        Holder<ConfiguredFeature<?, ?>> patchDecoratedPot = holdergetter.getOrThrow(SwMiscOverworldFeatures.PATCH_DECORATED_POT);

        Holder<ConfiguredFeature<?, ?>> betterLakeWater = holdergetter.getOrThrow(SwMiscOverworldFeatures.BETTER_LAKE_WATER);
        Holder<ConfiguredFeature<?, ?>> oasis = holdergetter.getOrThrow(SwMiscOverworldFeatures.OASIS);
        Holder<ConfiguredFeature<?, ?>> sulfurGaserLake = holdergetter.getOrThrow(SwMiscOverworldFeatures.SULFUR_GASER_LAKE);

        // RarityFilter.onAverageOnceEvery(50) це ймовірність, одне озеро на ~50 чанків
        PlacementUtils.register(context, OASIS, oasis, RarityFilter.onAverageOnceEvery(50), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, SULFUR_GASER_LAKE, sulfurGaserLake, RarityFilter.onAverageOnceEvery(100), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, LAKE_WATER_SURFACE, betterLakeWater, RarityFilter.onAverageOnceEvery(7), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());

//        PlacementUtils.register(context, LAKE_WATER_SURFACE, lakeWater, RarityFilter.onAverageOnceEvery(7), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, LAKE_WATER_EXTRA, betterLakeWater, RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, LAKE_WATER_EXTRA_TWO, betterLakeWater, RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());

        PlacementUtils.register(context, PATCH_DECORATED_POT, patchDecoratedPot,
                CountPlacement.of(5),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(40)), // Висота на якій генерується
                BiomeFilter.biome());
    }
}
