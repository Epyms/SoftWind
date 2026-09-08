package ua.zeros.softwind.tags;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import ua.zeros.softwind.SoftWind;

public class SwTags {
    ///  Item tags  ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static final TagKey<Item> FISHING_BITE = createItem("fishing_bite");
    public static final TagKey<Item> JACARANDA_LOGS = createItem("jacaranda_logs");
    public static final TagKey<Item> WILLOW_LOGS = createItem("willow_logs");
    public static final TagKey<Item> MAPLE_LOGS = createItem("maple_logs");
    public static final TagKey<Item> FARLANDS_LOGS = createItem("farlands_logs");
    public static final TagKey<Item> EGGS = createItem("eggs");
    public static final TagKey<Item> ELYTRA_REPAIRABLE = createItem("elytra_repairable");
    public static final TagKey<Item> TORCH_AMMO = createItem("torch_ammo");
    public static final TagKey<Item> KEEP_AFTER_DEATH = createItem("keep_after_death");

    ///  Block Tags  ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static final TagKey<Block> BRICK_BREAKABLE = createBlock("brick_breakable");
    public static final TagKey<Block> CAUSES_PERIODIC_GEYSER_ERUPTIONS = createBlock("causes_periodic_geyser_eruptions");
    public static final TagKey<Block> CAUSES_CONTINUOUS_GEYSER_ERUPTIONS = createBlock("causes_continuous_geyser_eruptions");
    public static final TagKey<Block> STOP_FREEZING = createBlock("stop_freezing");
    public static final TagKey<Block> SHEARS_MINEABLE = createBlock("shears_mineable");
    public static final TagKey<Block> DISABLE_WATERLOGGING = createBlock("disable_waterlogging");

    ///  Biome tags  ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static final TagKey<Biome> IS_DUCK_SPAWNABLE = createBiome("is_duck_spawnable");
    public static final TagKey<Biome> IS_GIANT_SPAWNABLE = createBiome("is_giant_spawnable");

    ///  EntityType tags  //////////////////////////////////////////////////////////////////////////////////////////////
    public static final TagKey<EntityType<?>> ENDERMAN_CAN_TAKE = createEntityType("enderman_can_take");
    public static final TagKey<EntityType<?>> NOT_AFFECTED_BY_GEYSERS = createEntityType("not_affected_by_geysers");


    private static TagKey<Item> createItem(String name) { return create(Registries.ITEM, name); }
    private static TagKey<Block> createBlock(String name) { return create(Registries.BLOCK, name); }
    private static TagKey<Biome> createBiome(String name) { return create(Registries.BIOME, name); }
    private static TagKey<EntityType<?>> createEntityType(String name) { return create(Registries.ENTITY_TYPE, name); }

    private static <T> TagKey<T> create(ResourceKey<? extends Registry<T>> tagKey, String name) {
        return TagKey.create(tagKey, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, name));
    }
}
