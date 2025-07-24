package ua.zeros.softwind.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.block.SweetBerryBush;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

// Генерує ConfiguredFeature data для ванільних файлів генерації
public class VanillaConfiguredFeatureProvider extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder().add(Registries.CONFIGURED_FEATURE, VanillaConfiguredFeatureProvider::bootstrap);

    public VanillaConfiguredFeatureProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton("minecraft"));
    }

    @Override @NotNull
    public String getName() {
        return "Configured Features";
    }

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        // Реєстрація sweet_berry_bush patch
        ResourceKey<ConfiguredFeature<?, ?>> berryBushPatchKey = ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath("minecraft", "patch_berry_bush")
        );

        context.register(
                berryBushPatchKey,
                new ConfiguredFeature<>(
                        Feature.RANDOM_PATCH,
                        FeatureUtils.simplePatchConfiguration(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(
                                        BlockStateProvider.simple(
                                                ModBlocks.SWEET_BERRY_BUSH.get().defaultBlockState()
                                                        .setValue(SweetBerryBush.GROWING, true)
                                        )
                                ),
                                List.of(Blocks.GRASS_BLOCK) // встановлення на блок землі
                        )
                )
        );


    }
}