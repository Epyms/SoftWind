package ua.zeros.softwind.entity;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.WoodType;
import ua.zeros.softwind.SoftWind;

@SuppressWarnings("SameParameterValue")
public class SwModelLayers {
    public static ModelLayerLocation createSignModelName(WoodType woodType) {
        String woodName = woodType.name();
        if (woodName.contains("aether:")) woodName = "aether";
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, woodName);
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "sign/" + location.getPath()), "main");
    }

    public static ModelLayerLocation createHangingSignModelName(WoodType woodType) {
        String woodName = woodType.name();
        if (woodName.contains("aether:")) woodName = "aether";
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, woodName);
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "hanging_sign/" + location.getPath()), "main");
    }

    public static final ModelLayerLocation WOLF_ARMOR = register("woolf_armor");
    public static final ModelLayerLocation FARMER_HAT = register("farmer_hat");
    public static final ModelLayerLocation VILLAGER_BED_HEAD = register("villager_bed_head");
    public static final ModelLayerLocation VILLAGER_BED_FOOT = register("villager_bed_foot");
//    public static final ModelLayerLocation VILLAGER_PROFESSION = register("profession");

    public static final ModelLayerLocation ENDERMAN_HEAD = register("enderman_head");

    private static ModelLayerLocation register(String id) {
        return register(id, "main");
    }

    private static ModelLayerLocation register(String id, String p_171297_) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id), p_171297_);
    }
}
