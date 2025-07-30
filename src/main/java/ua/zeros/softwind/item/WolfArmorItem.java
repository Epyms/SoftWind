package ua.zeros.softwind.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import ua.zeros.softwind.SoftWind;

public class WolfArmorItem extends Item {
    private static final String TEX_FOLDER = "textures/entity/wolf/armor/";
    private final int protection;
    private final ResourceLocation texture;

    public WolfArmorItem(int protection, String name, Item.Properties properties) {
        this(protection, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, TEX_FOLDER + "wolf_armor_" + name + ".png"), properties);
    }

    public WolfArmorItem(int protection, ResourceLocation resourceLocation, Item.Properties properties) {
        super(properties);
        this.protection = protection;
        this.texture = resourceLocation;
    }

    public ResourceLocation getTexture() {
        return texture;
    }
    public int getProtection() { return this.protection; }
}
