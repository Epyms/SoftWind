package ua.zeros.softwind.data.worldgen.structure;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.levelgen.pools.LimitedPoolElement;

public interface SwStructurePoolElementType<P extends StructurePoolElement> {
    StructurePoolElementType<LimitedPoolElement> LIMITED = register("limited_pool_element", LimitedPoolElement.CODEC);

    static <P extends StructurePoolElement> StructurePoolElementType<P> register(String id, Codec<P> codec) {
        return Registry.register(BuiltInRegistries.STRUCTURE_POOL_ELEMENT, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id), () -> codec);
    }

    /// Для ініціалізації
    static void register() {}
}
