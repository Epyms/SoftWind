package ua.zeros.softwind.data.worldgen.structure;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.Structure;
import ua.zeros.softwind.SoftWind;

public interface SwBuiltinStructures {
    ResourceKey<Structure> VILLAGE = createKey("village");
//    ResourceKey<Structure> MINESHAFT_MESA = createKey("mineshaft_mesa");

    private static ResourceKey<Structure> createKey(String name) {
        return ResourceKey.create(Registries.STRUCTURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, name));
    }
}
