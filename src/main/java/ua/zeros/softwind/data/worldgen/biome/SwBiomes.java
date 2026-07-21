package ua.zeros.softwind.data.worldgen.biome;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.CavePlacements;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.placement.SwMiscOverworldPlacements;
import ua.zeros.softwind.data.worldgen.features.placement.SwVegetationPlacements;

import javax.annotation.Nullable;

public class SwBiomes {
    public static final ResourceKey<Biome> PALM_BEACH = register("palm_beach");
    public static final ResourceKey<Biome> MAPLE_FOREST = register("maple_forest");
    public static final ResourceKey<Biome> JACARANDA_GROVE = register("jacaranda_grove");
    public static final ResourceKey<Biome> SEASONAL_FOREST = register("seasonal_forest");
//    public static final ResourceKey<Biome> SNOWY_FOREST = register("snowy_forest");

    private static ResourceKey<Biome> register(String id) {
        return ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<Biome> context) {
        HolderGetter<PlacedFeature> holderPlaced = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<ConfiguredWorldCarver<?>> holderConfigured = context.lookup(Registries.CONFIGURED_CARVER);
//        context.register(PALM_BEACH, OverworldBiomes.beach(holderPlaced, holderConfigured, false, false));
        context.register(PALM_BEACH, beach(holderPlaced, holderConfigured, false, false));
        context.register(MAPLE_FOREST, mapleForest(holderPlaced, holderConfigured));
        context.register(JACARANDA_GROVE, jacarandaGrove(holderPlaced, holderConfigured));
        context.register(SEASONAL_FOREST, seasonalForest(holderPlaced, holderConfigured));
//        context.register(SNOWY_FOREST, snowyForest(holderPlaced, holderConfigured));
    }


    /// //////////////////////////
    private static final Music NORMAL_MUSIC = null;

    protected static int calculateSkyColor(float p_194844_) {
        float $$1 = p_194844_ / 3.0F;
        $$1 = Mth.clamp($$1, -1.0F, 1.0F);
        return Mth.hsvToRgb(0.62222224F - $$1 * 0.05F, 0.5F + $$1 * 0.1F, 1.0F);
    }

    private static void globalOverworldGeneration(BiomeGenerationSettings.Builder generationBuilder) {
        BiomeDefaultFeatures.addDefaultCarversAndLakes(generationBuilder);
        BiomeDefaultFeatures.addDefaultCrystalFormations(generationBuilder);
        BiomeDefaultFeatures.addDefaultMonsterRoom(generationBuilder);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(generationBuilder);
        BiomeDefaultFeatures.addDefaultSprings(generationBuilder);
        BiomeDefaultFeatures.addSurfaceFreezing(generationBuilder);
    }

    // порядок додавання features важливий
    public static Biome beach(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers, boolean hasPrecipitation, boolean snowy) {
        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        boolean flag = !snowy && !hasPrecipitation;
        if (flag) {
            spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.TURTLE, 5, 2, 5));
        }

        BiomeDefaultFeatures.commonSpawns(spawnSettings);
        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
        globalOverworldGeneration(builder);
        SwBiomes.addDefaultOres(builder);
//        BiomeDefaultFeatures.addDefaultSoftDisks(builder);
        BiomeDefaultFeatures.addDefaultFlowers(builder);
        BiomeDefaultFeatures.addDefaultGrass(builder);
        BiomeDefaultFeatures.addDefaultMushrooms(builder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(builder);

        // Пальми
        // softwind
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_REED);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.TREES_PALM);

        float f;
        if (hasPrecipitation) {
            f = 0.05F;
        } else if (snowy) {
            f = 0.2F;
        } else {
            f = 0.8F;
        }

        return biome(true, f, flag ? 0.4F : 0.3F, hasPrecipitation ? 4020182 : 4159204, 329011, null, null, spawnSettings, builder, NORMAL_MUSIC);
    }

    // порядок додавання features важливий
    public static Biome mapleForest(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers) {
        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
        globalOverworldGeneration(builder);

        Music music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FOREST);
        BiomeDefaultFeatures.addForestFlowers(builder);

        SwBiomes.addDefaultOres(builder);
//        BiomeDefaultFeatures.addDefaultSoftDisks(builder);
        BiomeDefaultFeatures.addDefaultFlowers(builder);
        BiomeDefaultFeatures.addForestGrass(builder);
        BiomeDefaultFeatures.addDefaultMushrooms(builder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(builder);

        // softwind
        builder.addFeature(GenerationStep.Decoration.LAKES, SwMiscOverworldPlacements.LAKE_WATER_SURFACE);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_REED);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.TREES_MAPLE_FOREST);

        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.farmAnimals(spawnSettings);
        BiomeDefaultFeatures.commonSpawns(spawnSettings);

        spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 5, 4, 4));

        return biome(true, 0.25F, 0.5F, spawnSettings, builder, music);
    }

    // порядок додавання features важливий
    public static Biome seasonalForest(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers) {
        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
        globalOverworldGeneration(builder);

        Music music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FOREST);
        BiomeDefaultFeatures.addForestFlowers(builder);

        SwBiomes.addDefaultOres(builder);
//        BiomeDefaultFeatures.addDefaultSoftDisks(builder);
        BiomeDefaultFeatures.addDefaultFlowers(builder);
        BiomeDefaultFeatures.addForestGrass(builder);
        BiomeDefaultFeatures.addDefaultMushrooms(builder);
//        BiomeDefaultFeatures.addDefaultExtraVegetation(builder);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_SUGAR_CANE);

        // softwind
        builder.addFeature(GenerationStep.Decoration.LAKES, SwMiscOverworldPlacements.LAKE_WATER_SURFACE);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_REED);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_LEAF);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_TRUE_MELON);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.TREES_SEASONAL_FOREST);

        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.farmAnimals(spawnSettings);
        BiomeDefaultFeatures.commonSpawns(spawnSettings);

        spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 5, 4, 4));

//        return biome(true, 1.9F, 0.65F, spawnSettings, builder, music);
        return biome(true, 0.8F, 0.8F, 4159204, 329011, 12177798, 14977074, spawnSettings, builder, music);
    }

    // порядок додавання features важливий
//    public static Biome snowyForest(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers) {
//        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
//        globalOverworldGeneration(builder);
//
//        Music music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FOREST);
//        BiomeDefaultFeatures.addForestFlowers(builder);
//
//        SwBiomes.addDefaultOres(builder);
////        BiomeDefaultFeatures.addDefaultSoftDisks(builder);
//        BiomeDefaultFeatures.addDefaultFlowers(builder);
//        BiomeDefaultFeatures.addForestGrass(builder);
//        BiomeDefaultFeatures.addDefaultMushrooms(builder);
//        BiomeDefaultFeatures.addDefaultExtraVegetation(builder);
//
//        // softwind
//        builder.addFeature(GenerationStep.Decoration.LAKES, SwMiscOverworldPlacements.LAKE_WATER_SURFACE);
//        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.TREES_SNOWY_FOREST);
//
//        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
//        BiomeDefaultFeatures.farmAnimals(spawnSettings);
//        BiomeDefaultFeatures.commonSpawns(spawnSettings);
//
//        spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 5, 4, 4));
//
////        return biome(true, 1.9F, 0.65F, spawnSettings, builder, music);
//        return biome(true, 0.0F, 0.5F, 4159204, 329011, 12177798, 16777215, spawnSettings, builder, music);
//    }

    // порядок додавання features важливий
    public static Biome jacarandaGrove(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers) {
        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.PIG, 1, 1, 2)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 2, 6)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.SHEEP, 2, 2, 4));
        BiomeDefaultFeatures.commonSpawns(spawnSettings);
        SwBiomes.globalOverworldGeneration(builder);
//        BiomeDefaultFeatures.addPlainGrass(builder); // Додає високу траву
        SwBiomes.addDefaultOres(builder);
//        BiomeDefaultFeatures.addDefaultSoftDisks(builder);

        builder.addFeature(GenerationStep.Decoration.LAKES, SwMiscOverworldPlacements.LAKE_WATER_SURFACE);

        // minecraft
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_GRASS_PLAIN);
//        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_CHERRY);

        // softwind
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_REED);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.PATCH_JACARANDA_LEAF_CARPET);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, SwVegetationPlacements.TREES_JACARANDA_FOREST);

        BiomeDefaultFeatures.addExtraEmeralds(builder);
        BiomeDefaultFeatures.addInfestedStone(builder);
        Music music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_CHERRY_GROVE);
        return biome(true, 0.8F, 0.8F, 4159204, 329011, 10601325, 10601325, spawnSettings, builder, music);
    }

//    public static Biome mapleForest(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers) {
//        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
//        globalOverworldGeneration(builder);
//        Music music;
//        if (flower) {
//            music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST);
//            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_FOREST_FLOWERS);
//        } else {
//            music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FOREST);
//            BiomeDefaultFeatures.addForestFlowers(builder);
//        }
//
//        BiomeDefaultFeatures.addDefaultOres(builder);
//        BiomeDefaultFeatures.addDefaultSoftDisks(builder);
//        if (flower) {
//            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.TREES_FLOWER_FOREST);
//            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_FLOWER_FOREST);
//            BiomeDefaultFeatures.addDefaultGrass(builder);
//        } else {
//            if (isBirch) {
//                if (oldGrowth) {
//                    BiomeDefaultFeatures.addTallBirchTrees(builder);
//                } else {
//                    BiomeDefaultFeatures.addBirchTrees(builder);
//                }
//            } else {
//                BiomeDefaultFeatures.addOtherBirchTrees(builder);
//            }
//
//            BiomeDefaultFeatures.addDefaultFlowers(builder);
//            BiomeDefaultFeatures.addForestGrass(builder);
//        }
//
//        BiomeDefaultFeatures.addDefaultMushrooms(builder);
//        BiomeDefaultFeatures.addDefaultExtraVegetation(builder);
//        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
//        BiomeDefaultFeatures.farmAnimals(spawnSettings);
//        BiomeDefaultFeatures.commonSpawns(spawnSettings);
//        if (flower) {
//            spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 4, 2, 3));
//        } else if (!isBirch) {
//            spawnSettings.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 5, 4, 4));
//        }
//
//        float f = isBirch ? 0.6F : 0.7F;
//        return biome(true, f, isBirch ? 0.6F : 0.8F, spawnSettings, builder, music);
//    }

//    public static Biome forest(HolderGetter<PlacedFeature> placedHolder, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers, boolean isBirch, boolean oldGrowth, boolean flower) {
//        BiomeGenerationSettings.Builder biomegenerationsettings$builder = new BiomeGenerationSettings.Builder(placedHolder, worldCarvers);
//        globalOverworldGeneration(biomegenerationsettings$builder);
//        Music music;
//        if (flower) {
//            music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST);
//            biomegenerationsettings$builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_FOREST_FLOWERS);
//        } else {
//            music = Musics.createGameMusic(SoundEvents.MUSIC_BIOME_FOREST);
//            BiomeDefaultFeatures.addForestFlowers(biomegenerationsettings$builder);
//        }
//
//        BiomeDefaultFeatures.addDefaultOres(biomegenerationsettings$builder);
//        BiomeDefaultFeatures.addDefaultSoftDisks(biomegenerationsettings$builder);
//        if (flower) {
//            biomegenerationsettings$builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.TREES_FLOWER_FOREST);
//            biomegenerationsettings$builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_FLOWER_FOREST);
//            BiomeDefaultFeatures.addDefaultGrass(biomegenerationsettings$builder);
//        } else {
//            if (isBirch) {
//                if (oldGrowth) {
//                    BiomeDefaultFeatures.addTallBirchTrees(biomegenerationsettings$builder);
//                } else {
//                    BiomeDefaultFeatures.addBirchTrees(biomegenerationsettings$builder);
//                }
//            } else {
//                BiomeDefaultFeatures.addOtherBirchTrees(biomegenerationsettings$builder);
//            }
//
//            BiomeDefaultFeatures.addDefaultFlowers(biomegenerationsettings$builder);
//            BiomeDefaultFeatures.addForestGrass(biomegenerationsettings$builder);
//        }
//
//        BiomeDefaultFeatures.addDefaultMushrooms(biomegenerationsettings$builder);
//        BiomeDefaultFeatures.addDefaultExtraVegetation(biomegenerationsettings$builder);
//        MobSpawnSettings.Builder mobspawnsettings$builder = new MobSpawnSettings.Builder();
//        BiomeDefaultFeatures.farmAnimals(mobspawnsettings$builder);
//        BiomeDefaultFeatures.commonSpawns(mobspawnsettings$builder);
//        if (flower) {
//            mobspawnsettings$builder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 4, 2, 3));
//        } else if (!isBirch) {
//            mobspawnsettings$builder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 5, 4, 4));
//        }
//
//        float f = isBirch ? 0.6F : 0.7F;
//        return biome(true, f, isBirch ? 0.6F : 0.8F, mobspawnsettings$builder, biomegenerationsettings$builder, music);
//    }




    // стандартний набір руд, але без міді
    public static void addDefaultOres(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_COAL_UPPER);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_COAL_LOWER);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_IRON_UPPER);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_IRON_MIDDLE);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_IRON_SMALL);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_GOLD);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_GOLD_LOWER);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_REDSTONE);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_REDSTONE_LOWER);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_DIAMOND);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_DIAMOND_LARGE);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_DIAMOND_BURIED);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_LAPIS);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_LAPIS_BURIED);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, CavePlacements.UNDERWATER_MAGMA);
    }


    ///  biome  ////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SuppressWarnings("SameParameterValue")
    private static Biome biome(boolean hasPrecipitation, float temperature, float downfall, MobSpawnSettings.Builder spawnSettings, BiomeGenerationSettings.Builder generationBuilder, @Nullable Music music) {
        return biome(hasPrecipitation, temperature, downfall, 4159204, 329011, null, null, spawnSettings, generationBuilder, music);
    }

    private static Biome biome(boolean hasPrecipitation, float temperature, float downfall, int waterColor, int waterFogColor, @Nullable Integer grassColorOverride, @Nullable Integer foliageColorOverride, MobSpawnSettings.Builder spawnSettings, BiomeGenerationSettings.Builder generationBuilder, @Nullable Music music) {
        BiomeSpecialEffects.Builder biomespecialeffects$builder = (new BiomeSpecialEffects.Builder()).waterColor(waterColor).waterFogColor(waterFogColor).fogColor(11194879).skyColor(7316991).ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS).backgroundMusic(music);
//        BiomeSpecialEffects.Builder biomespecialeffects$builder = (new BiomeSpecialEffects.Builder()).waterColor(waterColor).waterFogColor(waterFogColor).fogColor(11194879).skyColor(calculateSkyColor(temperature)).ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS).backgroundMusic(music);
        if (grassColorOverride != null) {
            biomespecialeffects$builder.grassColorOverride(grassColorOverride);
        }

        if (foliageColorOverride != null) {
            biomespecialeffects$builder.foliageColorOverride(foliageColorOverride);
        }

        return (new Biome.BiomeBuilder()).hasPrecipitation(hasPrecipitation).temperature(temperature).downfall(downfall).specialEffects(biomespecialeffects$builder.build()).mobSpawnSettings(spawnSettings.build()).generationSettings(generationBuilder.build()).build();
    }
}
