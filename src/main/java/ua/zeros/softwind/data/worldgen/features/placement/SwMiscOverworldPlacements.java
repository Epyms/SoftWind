package ua.zeros.softwind.data.worldgen.features.placement;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.configured.SwMiscOverworldFeatures;

public class SwMiscOverworldPlacements {
    public static final ResourceKey<PlacedFeature> LAKE_WATER_SURFACE = create("lake_water_surface");
    public static final ResourceKey<PlacedFeature> LAKE_WATER_EXTRA = create("lake_water_surface_extra");
    public static final ResourceKey<PlacedFeature> LAKE_WATER_EXTRA_TWO = create("lake_water_surface_extra_two");

    private static ResourceKey<PlacedFeature> create(String id) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> holdergetter = context.lookup(Registries.CONFIGURED_FEATURE);
        Holder<ConfiguredFeature<?, ?>> lakeWater = holdergetter.getOrThrow(SwMiscOverworldFeatures.LAKE_WATER);

        PlacementUtils.register(context, LAKE_WATER_SURFACE, lakeWater, RarityFilter.onAverageOnceEvery(7), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, LAKE_WATER_EXTRA, lakeWater, RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
        PlacementUtils.register(context, LAKE_WATER_EXTRA_TWO, lakeWater, RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
    }

}
