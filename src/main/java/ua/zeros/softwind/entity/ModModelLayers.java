package ua.zeros.softwind.entity;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.WoodType;
import ua.zeros.softwind.SoftWind;

public class ModModelLayers {
    public static ModelLayerLocation createSignModelName(WoodType woodType) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, woodType.name());
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "sign/" + location.getPath()), "main");
    }

    public static ModelLayerLocation createHangingSignModelName(WoodType woodType) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, woodType.name());
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "hanging_sign/" + location.getPath()), "main");
    }
}
