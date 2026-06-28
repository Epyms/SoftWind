package ua.zeros.softwind.data.worldgen.structure;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureSpawnOverride;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.structure.structures.VillageStructure;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class SwStructures extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.STRUCTURE, SwStructures::bootstrapStructure)
            .add(Registries.STRUCTURE_SET, SwStructures::bootstrapSets);

    public SwStructures(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton(SoftWind.MODID));
    }

    @Override @NotNull
    public String getName() { return "ModStructures"; }

    static void bootstrapSets(BootstapContext<StructureSet> context) {
        HolderGetter<Structure> holdergetter = context.lookup(Registries.STRUCTURE);
//        context.register(SwBuiltinStructureSets.VILLAGES, new StructureSet(holdergetter.getOrThrow(SwBuiltinStructures.VILLAGE), new RandomSpreadStructurePlacement(34, 8, RandomSpreadType.TRIANGULAR, 10387312)));
        context.register(SwBuiltinStructureSets.VILLAGES, new StructureSet(holdergetter.getOrThrow(SwBuiltinStructures.VILLAGE), new RandomSpreadStructurePlacement(80, 20, RandomSpreadType.TRIANGULAR, 10387319)));
    }

    public static void bootstrapStructure(BootstapContext<Structure> context) {
        HolderGetter<Biome> holdergetter = context.lookup(Registries.BIOME);
        HolderGetter<StructureTemplatePool> poolHolder = context.lookup(Registries.TEMPLATE_POOL);
        context.register(SwBuiltinStructures.VILLAGE, new VillageStructure(structure(holdergetter.getOrThrow(BiomeTags.IS_OVERWORLD), TerrainAdjustment.NONE), poolHolder.getOrThrow(VillagePools.START)));
    }

    private static Structure.StructureSettings structure(HolderSet<Biome> biomeHolderSet, Map<MobCategory, StructureSpawnOverride> overrideMap, GenerationStep.Decoration decoration, TerrainAdjustment terrainAdjustment) {
        return new Structure.StructureSettings(biomeHolderSet, overrideMap, decoration, terrainAdjustment);
    }

    @SuppressWarnings("SameParameterValue")
    private static Structure.StructureSettings structure(HolderSet<Biome> biomeHolderSet, GenerationStep.Decoration decoration, TerrainAdjustment terrainAdjustment) {
        return structure(biomeHolderSet, Map.of(), decoration, terrainAdjustment);
    }

    private static Structure.StructureSettings structure(HolderSet<Biome> biomeHolderSet, TerrainAdjustment terrainAdjustment) {
        return structure(biomeHolderSet, Map.of(), GenerationStep.Decoration.SURFACE_STRUCTURES, terrainAdjustment);
    }
}

