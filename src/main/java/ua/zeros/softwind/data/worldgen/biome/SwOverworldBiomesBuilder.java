package ua.zeros.softwind.data.worldgen.biome;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.*;

import java.util.function.Consumer;

public class SwOverworldBiomesBuilder {

    private SwOverworldBiomesBuilder() {}
    public static SwOverworldBiomesBuilder create() { return new SwOverworldBiomesBuilder(); }

    public void addBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer) {
        this.addInlandBiomes(pairConsumer);
    }

    // якщо ставити кастомну depth то ламається спавн тварин у біомах
    private void addInlandBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer) {
        this.addSurfaceBiome(pairConsumer, temperature(0.3F, 0.4F), humidity(-1.00F, -0.4F), continentalness(-0.20F, 0.16F), erosion(-0.06F, 0.435F), weirdness(-0.36F,  -0.1F), 0.0F, SwBiomes.PALM_BEACH);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 0.4F), humidity(-1.00F,  0.5F), continentalness(-0.20F, 0.16F), erosion(-0.06F, 0.435F), weirdness(-0.36F,  0.16F), 0.0F, SwBiomes.PALM_BEACH);
        this.addSurfaceBiome(pairConsumer, temperature(-0.04F, 0.0F), humidity(-0.20F,  0.07F), continentalness(-0.25F, -0.07F), erosion(0.3F, 0.45F), weirdness(-0.07F,  -0.03F), 0.0F, SwBiomes.PALM_BEACH);
        this.addSurfaceBiome(pairConsumer, temperature(0.42F, 0.55F), humidity(-0.07F,  0.6F), continentalness(-0.23F, -0.1F), erosion(-0.3F, 0.4F), weirdness(-0.28F,  -0.15F), 0.0F, SwBiomes.PALM_BEACH);

        this.addSurfaceBiome(pairConsumer, temperature(0.09F, 0.2F), humidity(0.3F,  0.7F), continentalness(0.183F, 0.64F), erosion(-0.3F, 0.43F), weirdness(0.2F,  0.4F), 0.0F, SwBiomes.JACARANDA_GROVE);

        this.addSurfaceBiome(pairConsumer, temperature(0.0F, 0.2F), humidity(0.1F,  1.0F), continentalness(0.2F, 0.8F), erosion(-0.22F, 0.2F), weirdness(-0.32F,  -0.05F), 0.0F, SwBiomes.MAPLE_FOREST);

        this.addSurfaceBiome(pairConsumer, temperature(-0.2F, 0.2F), humidity(-0.35F, 0.35F), continentalness(-0.455F, 0.03F), erosion(0.6F, 1.0F), weirdness(-1F, -0.93333334F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 0.6F), humidity(-0.35F, 0.35F), continentalness(-0.25F, 0.03F), erosion(0.45F, 1.0F), weirdness(-1F, -0.93333334F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(0.0F, 0.4F), humidity(0.0F, 0.35F), continentalness(-0.25F, 0.03F), erosion(-0.2225F, 0.45F), weirdness(-1F, -0.02F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.9F, -0.2F), humidity(0.0F, 0.35F), continentalness(-0.18F, 0.03F), erosion(-1.00F, -0.78F), weirdness(-1F, -0.7666667F), 0.0F, SwBiomes.SEASONAL_FOREST);

        this.addSurfaceBiome(pairConsumer, temperature(-0.22F, -0.095F), humidity(-0.80F, -0.13F), continentalness(-0.22F, 0.1F), erosion(-0.20F, 0.25F), weirdness(0.1F, 0.6F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-1.0F, -0.375F), weirdness(-0.05F, 0.05F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(-1.0F, -0.375F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-0.375F, 0.05F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 1.0F), erosion(0.05F, 0.45F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(0.45F, 0.55F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(0.45F, 0.55F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(-0.375F, -0.2225F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 0.3F), erosion(-0.375F, -0.2225F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.3F, 1.0F), erosion(-0.375F, -0.2225F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(-0.2225F, 0.05F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-0.2225F, 0.05F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.05F, 0.45F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(0.45F, 0.55F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(0.55F, 1.0F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(-1.0F, -0.375F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-0.375F, -0.2225F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.3F, 1.0F), erosion(-0.2225F, 0.05F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.05F, 0.45F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.4F, 0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-0.375F, -0.2225F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.3F, 1.0F), erosion(-0.2225F, 0.05F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.05F, 0.45F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(-1.0F, -0.375F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-0.375F, -0.2225F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.3F, 1.0F), erosion(-0.2225F, 0.05F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.05F, 0.45F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(-0.375F, -0.2225F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 0.3F), erosion(-0.375F, -0.2225F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.3F, 1.0F), erosion(-0.375F, -0.2225F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 0.03F), erosion(-0.2225F, 0.05F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(0.03F, 1.0F), erosion(-0.2225F, 0.05F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, 1.0F), erosion(0.05F, 0.45F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(0.45F, 0.55F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.19F, -0.11F), erosion(0.55F, 1.0F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, -0.45F), humidity(-1.0F, -0.35F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.9333F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);

        // замінено minecraft:mangrove_swamp
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(-1F, -0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(-0.05F, 0.05F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.05F, 0.2666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(0.2F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-0.11F, 1.0F), erosion(0.55F, 1.0F), weirdness(0.9333F, 1.0F), 0.0F, Biomes.SNOWY_SLOPES);

        // замінено minecraft:dark_forest
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.3F), erosion(-0.7799F, -0.375F), weirdness(-1F, -0.9333F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.7799F, -0.375F), weirdness(-1F, -0.9333F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.375F, -0.2225F), weirdness(-1F, -0.9333F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.375F, -0.2225F), weirdness(-1F, -0.9333F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.375F, -0.2225F), weirdness(-1F, -0.9333F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.2225F, 0.05F), weirdness(-1F, -0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.2225F, 0.05F), weirdness(-1F, -0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 1F), erosion(0.05F, 0.45F), weirdness(-1F, -0.9333F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(-1F, -0.9333F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(-1F, -0.375F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.7799F, -0.375F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.2225F, 0.05F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(-0.9333F, -0.7666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(0.45F, 0.55F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.55F, 1F), weirdness(-0.9333F, -0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.7799F, -0.375F), weirdness(-0.7666F, -0.5666F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(-0.7666F, -0.5666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(-0.7666F, -0.5666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(-0.7666F, -0.5666F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.2225F, 0.05F), weirdness(-0.7666F, -0.5666F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(-0.7666F, -0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.55F, 1F), weirdness(-0.7666F, -0.5666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(-1F, -0.375F), weirdness(-0.5666F, -0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.7799F, -0.375F), weirdness(-0.5666F, -0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(-0.5666F, -0.4F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(-0.5666F, -0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(-0.5666F, -0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.2225F, 0.05F), weirdness(-0.5666F, -0.4F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(-0.5666F, -0.4F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(0.45F, 0.55F), weirdness(-0.5666F, -0.4F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.55F, 1F), weirdness(-0.5666F, -0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.3F), erosion(-0.7799F, -0.375F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.7799F, -0.375F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.375F, -0.2225F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.375F, -0.2225F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.375F, -0.2225F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.2225F, 0.05F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.2225F, 0.05F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 1F), erosion(0.05F, 0.45F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(-0.4F, -0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-1F, -0.375F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-1F, -0.375F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.375F, 0.05F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, 0.05F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 1F), erosion(0.05F, 0.45F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(0.45F, 0.55F), weirdness(-0.2666F, -0.05F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-1F, -0.375F), weirdness(-0.05F, 0.05F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-1F, -0.375F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-1F, -0.375F), weirdness(0.05F, 0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.05F, 0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, 0.05F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 1F), erosion(0.05F, 0.45F), weirdness(0.05F, 0.2666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(0.45F, 0.55F), weirdness(0.05F, 0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.05F, 0.2666F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(0.45F, 0.55F), weirdness(0.05F, 0.2666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.3F), erosion(-0.7799F, -0.375F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.7799F, -0.375F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.375F, -0.2225F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.375F, -0.2225F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.SEASONAL_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.375F, -0.2225F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.2225F, 0.05F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.2225F, 0.05F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(0.2666F, 0.4F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(0.45F, 0.55F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(0.55F, 1F), weirdness(0.2666F, 0.4F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(-1F, -0.375F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.7799F, -0.375F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.2225F, 0.05F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.FLOWER_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.55F, 1F), weirdness(0.4F, 0.5666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.7799F, -0.375F), weirdness(0.5666F, 0.7666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(0.5666F, 0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.5666F, 0.7666F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(0.5666F, 0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(0.5666F, 0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.2225F, 0.05F), weirdness(0.5666F, 0.7666F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.55F, 1F), weirdness(0.5666F, 0.7666F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(-1F, -0.375F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.MAPLE_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.7799F, -0.375F), weirdness(0.7666F, 0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.375F, 0.05F), weirdness(0.7666F, 0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.375F, -0.2225F), weirdness(0.7666F, 0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
//        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.2225F, 0.05F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SNOWY_FOREST);
//        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.2225F, 0.05F), weirdness(0.7666F, 0.9333F), 0.0F, SwBiomes.SNOWY_FOREST);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(0.7666F, 0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.7666F, 0.9333F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.55F, 1F), weirdness(0.7666F, 0.9333F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.3F), erosion(-0.7799F, -0.375F), weirdness(0.9333F, 1F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.7799F, -0.375F), weirdness(0.9333F, 1F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(-0.375F, -0.2225F), weirdness(0.9333F, 1F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 0.3F), erosion(-0.375F, -0.2225F), weirdness(0.9333F, 1F), 0.0F, SwBiomes.JACARANDA_GROVE);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.3F, 1F), erosion(-0.375F, -0.2225F), weirdness(0.9333F, 1F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 0.03F), erosion(-0.2225F, 0.05F), weirdness(0.9333F, 1F), 0.0F, Biomes.SNOWY_TAIGA);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(0.03F, 1F), erosion(-0.2225F, 0.05F), weirdness(0.9333F, 1F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, 1F), erosion(0.05F, 0.45F), weirdness(0.9333F, 1F), 0.0F, Biomes.SNOWY_PLAINS);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(0.45F, 0.55F), weirdness(0.9333F, 1F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.11F, 0.03F), erosion(0.45F, 0.55F), weirdness(0.9333F, 1F), 0.0F, Biomes.SWAMP);
        this.addSurfaceBiome(pairConsumer, temperature(-0.15F, 0.2F), humidity(0.3F, 1F), continentalness(-0.19F, -0.11F), erosion(0.55F, 1F), weirdness(0.9333F, 1F), 0.0F, SwBiomes.SEASONAL_FOREST);

        ///  Mushrooms Fields  /////////////////////////////////////////////////////////////////////////////////////////
        this.addSurfaceBiome(pairConsumer, temperature(-1.0F, 1.0F), humidity(-1.0F, 1.0F), continentalness(-1.2F, -1.05F), erosion(-1.0F, 1.0F), weirdness(-1.0F, 1.0F), 0.0F, SwBiomes.SEASONAL_FOREST);
    }

    private void addSurfaceBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer, Climate.Parameter temperature, Climate.Parameter humidity, Climate.Parameter continentalness, Climate.Parameter erosion, Climate.Parameter weirdness, float offset, ResourceKey<Biome> biomeKey) {
        // temperature, humidity, continentalness, erosion, depth, weirdness, offset
        pairConsumer.accept(Pair.of(Climate.parameters(temperature, humidity, continentalness, erosion, Climate.Parameter.point(0.0F), weirdness, offset), biomeKey));
        pairConsumer.accept(Pair.of(Climate.parameters(temperature, humidity, continentalness, erosion, Climate.Parameter.point(1.0F), weirdness, offset), biomeKey));
    }

    private Climate.Parameter erosion(float min,  float max) { return Climate.Parameter.span(min, max); }
    private Climate.Parameter humidity(float min,  float max) { return Climate.Parameter.span(min, max); }
    private Climate.Parameter temperature(float min,  float max) { return Climate.Parameter.span(min, max); }
    private Climate.Parameter weirdness(float min,  float max) { return Climate.Parameter.span(min, max); }
    private Climate.Parameter continentalness(float min,  float max) { return Climate.Parameter.span(min, max); }
}
