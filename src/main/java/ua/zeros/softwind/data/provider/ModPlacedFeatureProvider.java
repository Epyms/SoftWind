package ua.zeros.softwind.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import ua.zeros.softwind.SoftWind;

import java.util.Collections;
import java.util.concurrent.CompletableFuture;

// Клас для PlacedFeature, на майбутнє
@SuppressWarnings("ALL")
public class ModPlacedFeatureProvider extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder().add(Registries.PLACED_FEATURE, ModPlacedFeatureProvider::bootstrap);

    public ModPlacedFeatureProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton(SoftWind.MODID));
    }

    @Override
    public String getName() {
        return "Placed Features";
    }

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
//        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
//
//        ResourceKey<ConfiguredFeature<?, ?>> berryBushPatchKey = ResourceKey.create(
//                Registries.CONFIGURED_FEATURE,
//                new ResourceLocation(SoftWind.MODID, "patch_berry_bush")
//        );
//
//        ResourceKey<PlacedFeature> placedBerryBushKey = ResourceKey.create(
//                Registries.PLACED_FEATURE,
//                new ResourceLocation(SoftWind.MODID, "patch_berry_bush_placed")
//        );
//
//        context.register(
//                placedBerryBushKey,
//                new PlacedFeature(
//                        configuredFeatures.getOrThrow(berryBushPatchKey),
//                        List.of(
//                                CountPlacement.of(1), // 1 patch per chunk
//                                InSquarePlacement.spread(), // Randomize in chunk
//                                PlacementUtils.HEIGHTMAP_TOP_SOLID, // Place on surface
//                                BiomeFilter.biome() // Restrict to valid biomes
//                        )
//                )
//        );
    }
}
