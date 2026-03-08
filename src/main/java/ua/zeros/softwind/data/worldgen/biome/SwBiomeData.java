package ua.zeros.softwind.data.worldgen.biome;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;

import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class SwBiomeData extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.BIOME, SwBiomeData::bootstrapBiome);
//            .add(Registries.PLACED_FEATURE, ModFeatures::bootstrapPlaced);

    public SwBiomeData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton(SoftWind.MODID));
    }

    @Override @NotNull
    public String getName() { return "ModBiomeData"; }

    public static void bootstrapBiome(BootstapContext<Biome> context) {
        SwBiomes.bootstrap(context);
    }
}

