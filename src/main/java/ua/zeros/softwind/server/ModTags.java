package ua.zeros.softwind.server;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import ua.zeros.softwind.SoftWind;

public class ModTags {
    public static final TagKey<Item> FISHING_BITE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "fishing_bite"));
    public static final TagKey<Item> JACARANDA_LOGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "jacaranda_logs"));
    public static final TagKey<Item> WILLOW_LOGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "willow_logs"));
    public static final TagKey<Item> MAPLE_LOGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "maple_logs"));
    public static final TagKey<Item> FARLANDS_LOGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "farlands_logs"));

    public static final TagKey<Item> EGGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "eggs"));

    ///  EntityType tags  //////////////////////////////////////////////////////////////////////////////////////////////
    public static final TagKey<EntityType<?>> ENDERMAN_CAN_TAKE = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "enderman_can_take"));
}
