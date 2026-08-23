package ua.zeros.softwind.changer;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import ua.zeros.softwind.changer.data_config.DataLoader;

import java.util.HashSet;
import java.util.Set;

public class DisabledBiomes {
    private static final Set<ResourceKey<Biome>> DISABLED_BIOMES = new HashSet<>();

    private static void addAll() {
        Set<ResourceKey<Biome>> disabledBiomes = Set.of(
                Biomes.DARK_FOREST,
                Biomes.DEEP_DARK,
                Biomes.MANGROVE_SWAMP,
                Biomes.ICE_SPIKES
//            Biomes.MUSHROOM_FIELDS
        );

        DISABLED_BIOMES.addAll(disabledBiomes);
        DataLoader.addAllDisabledBiomes(DISABLED_BIOMES);
    }

    static {
        addAll();
    }

    public static boolean isDisabled(ResourceKey<Biome> biome) { return (DISABLED_BIOMES.contains(biome)); }
}
