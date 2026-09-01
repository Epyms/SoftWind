package ua.zeros.softwind.entity;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.WoodType;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.SwWoodType;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SwSheets {

    public static final Map<WoodType, Material> SIGN_MATERIALS = SwWoodType.values().collect(Collectors.toMap(Function.identity(), SwSheets::createSignMaterial));
    public static final Map<WoodType, Material> HANGING_SIGN_MATERIALS = SwWoodType.values().collect(Collectors.toMap(Function.identity(), SwSheets::createHangingSignMaterial));

    public static Material getSignMaterial(WoodType woodType) {
        return SIGN_MATERIALS.get(woodType);
    }

    public static Material getHangingSignMaterial(WoodType woodType) {
        return HANGING_SIGN_MATERIALS.get(woodType);
    }

    private static Material createSignMaterial(WoodType woodType) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, woodType.name());
        return new Material(Sheets.SIGN_SHEET, ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "entity/signs/" + location.getPath()));
    }

    private static Material createHangingSignMaterial(WoodType woodType) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, woodType.name());
        return new Material(Sheets.SIGN_SHEET, ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "entity/signs/hanging/" + location.getPath()));
    }
}
