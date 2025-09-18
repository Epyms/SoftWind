package ua.zeros.softwind.entity;

import net.minecraft.resources.ResourceLocation;
import ua.zeros.softwind.SoftWind;

import java.util.List;

// Для додавання фейкових моделей, щоб мати модель для рамки не маючи справжнього блоку
public class ModModelBakery {
    public static final List<ResourceLocation> STATIC_DEFINITIONS = List.of(
            ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "glass_item_frame"),
            ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "glow_glass_item_frame")
    );
}
