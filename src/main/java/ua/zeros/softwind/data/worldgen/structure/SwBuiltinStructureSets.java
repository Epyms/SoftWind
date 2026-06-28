package ua.zeros.softwind.data.worldgen.structure;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import ua.zeros.softwind.SoftWind;

public interface SwBuiltinStructureSets {
    ResourceKey<StructureSet> VILLAGES = register("villages");

    private static ResourceKey<StructureSet> register(String id) {
        return ResourceKey.create(Registries.STRUCTURE_SET, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    /// Для ініціалізації
    static void register() {}
}
