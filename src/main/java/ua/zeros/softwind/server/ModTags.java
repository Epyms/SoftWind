package ua.zeros.softwind.server;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import ua.zeros.softwind.SoftWind;

public class ModTags {
    public static final TagKey<Item> FISHING_BITE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "fishing_bite"));
}
