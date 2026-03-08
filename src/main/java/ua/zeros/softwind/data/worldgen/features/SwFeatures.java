package ua.zeros.softwind.data.worldgen.features;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.configured.SwMiscOverworldFeatures;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;
import ua.zeros.softwind.data.worldgen.features.configured.SwVegetationFeatures;
import ua.zeros.softwind.data.worldgen.features.placement.SwMiscOverworldPlacements;
import ua.zeros.softwind.data.worldgen.features.placement.SwTreePlacements;
import ua.zeros.softwind.data.worldgen.features.placement.SwVegetationPlacements;

import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class SwFeatures extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, SwFeatures::bootstrapConfigured)
            .add(Registries.PLACED_FEATURE, SwFeatures::bootstrapPlaced);

    public SwFeatures(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton(SoftWind.MODID));
    }

    @Override @NotNull
    public String getName() { return "ModFeatures"; }


    public static void bootstrapConfigured(BootstapContext<ConfiguredFeature<?, ?>> context) {
        SwMiscOverworldFeatures.bootstrap(context);
        SwVegetationFeatures.bootstrap(context);
        SwTreeFeatures.bootstrap(context);
//        VanillaVegetationFeatures.bootstrap(context);
    }

    public static void bootstrapPlaced(BootstapContext<PlacedFeature> context) {
        SwMiscOverworldPlacements.bootstrap(context);
        SwVegetationPlacements.bootstrap(context);
        SwTreePlacements.bootstrap(context);
//        VanillaVegetationPlacements.bootstrap(context);
    }
}
