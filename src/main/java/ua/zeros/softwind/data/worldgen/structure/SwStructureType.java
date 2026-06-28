package ua.zeros.softwind.data.worldgen.structure;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.structure.structures.VillageStructure;

public interface SwStructureType {
    StructureType<VillageStructure> VILLAGE = register("village", VillageStructure.CODEC);


    private static <S extends Structure> StructureType<S> register(String name, Codec<S> codec) {
        return Registry.register(BuiltInRegistries.STRUCTURE_TYPE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, name), () -> codec);
    }

    /// Для ініціалізації
    static void register() {}
}
