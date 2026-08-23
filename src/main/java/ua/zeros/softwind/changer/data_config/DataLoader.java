package ua.zeros.softwind.changer.data_config;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.logging.Level;

@SuppressWarnings("deprecation")
public class DataLoader extends DataBase {
    public final Set<String> DISABLED_ITEMS_ID = new HashSet<>();
    public final Set<String> DISABLED_EFFECTS_ID = new HashSet<>();
    public final Set<String> DISABLED_BIOMES_ID = new HashSet<>();
    public final Set<String> DISABLED_ENCHANTMENTS_ID = new HashSet<>();
    public final Set<String> DISABLED_ENTITY_ID = new HashSet<>();
    public final Set<String> DISABLED_BLOCK_ENTITY_RENDERER_ID = new HashSet<>();

    public final Map<String, DataLoader.ItemData> ITEM_OVERRIDES = new HashMap<>();

    private static DataLoader INSTANCE;

    public DataLoader() {
        super();

        Map<String, Set<String>> entryMap = Map.of(
                "disabled_items.json", this.DISABLED_ITEMS_ID,
                "disabled_mob_effects.json", this.DISABLED_EFFECTS_ID,
                "disabled_biomes.json", this.DISABLED_BIOMES_ID,
                "disabled_enchantments.json", this.DISABLED_ENCHANTMENTS_ID,
                "disabled_entity.json", this.DISABLED_ENTITY_ID,
                "disabled_block_entity_renderer.json", this.DISABLED_BLOCK_ENTITY_RENDERER_ID
        );

        entryMap.forEach(this::loadFlat);
        String itemOverridesFileName = "item_stack_overrides.json";
        this.loadItemOverrides(itemOverridesFileName, this.ITEM_OVERRIDES);
        INSTANCE = this;
    }

    static {
        new DataLoader();
    }

    public static DataLoader getInstance() {
        return INSTANCE;
    }

    public static void addAllDisabledItems(Set<ItemLike> disabledItems) {
        getInstance().DISABLED_ITEMS_ID.forEach(id -> disabledItems.add(getFromRegistry(BuiltInRegistries.ITEM, id)));
    }

    public static void addAllDisabledEffects(Set<MobEffect> disabledEffects) {
        getInstance().DISABLED_EFFECTS_ID.forEach(id -> disabledEffects.add(getFromRegistry(BuiltInRegistries.MOB_EFFECT, id)));
    }

    public static void addAllDisabledBiomes(Set<ResourceKey<Biome>> disabledBiomes) {
        getInstance().DISABLED_EFFECTS_ID.forEach(id -> disabledBiomes.add(ResourceKey.create(Registries.BIOME, ResourceLocation.bySeparator(id, ':'))));
    }

    public static void addAllDisabledEnchantments(Set<Enchantment> disabledEnchantments) {
        getInstance().DISABLED_ENCHANTMENTS_ID.forEach(id -> disabledEnchantments.add(getFromRegistry(BuiltInRegistries.ENCHANTMENT, id)));
    }

    public static void addAllDisabledEntity(Set<EntityType<?>> disabledEntity) {
        getInstance().DISABLED_ENTITY_ID.forEach(id -> {
            EntityType<?> type = getFromRegistry(BuiltInRegistries.ENTITY_TYPE, id);
            System.out.println("type: " + type);
            disabledEntity.add(type);
        });
//        getInstance().DISABLED_ENTITY_ID.forEach(id -> disabledEntity.add(getFromRegistry(BuiltInRegistries.ENTITY_TYPE, id)));
    }

    public static void addAllDisabledBlockEntityRenderer(Set<BlockEntityType<? extends BlockEntity>> disabledRenderers) {
        getInstance().DISABLED_BLOCK_ENTITY_RENDERER_ID.forEach(id -> disabledRenderers.add(getFromRegistry(BuiltInRegistries.BLOCK_ENTITY_TYPE, id)));
    }

    private static <T> T getFromRegistry(Registry<T> registry, String id) {
        return registry.get(ResourceLocation.bySeparator(id, ':'));
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static class ConfigData {
        public List<DataLoader.ItemData> _example = List.of(
                new DataLoader.ItemData("minecraft:iron_sword", 500, 8.5, null),
                new DataLoader.ItemData("minecraft:snowball", null, null, 64)
        );
        public List<DataLoader.ItemData> items = new ArrayList<>();
    }

    public static class ItemData {
        public String id;
        public Integer durability;
        public Double attack;
        public Integer stackSize;

        public ItemData(String id, Integer durability, Double attack, Integer stackSize) {
            this.id = id;
            this.durability = durability;
            this.attack = attack;
            this.stackSize = stackSize;
        }
    }

    public static void onChange(BiConsumer<Item, Integer> durability, BiConsumer<Item, Float> attackDamage, BiConsumer<Item, Integer> stackSize) {
        getInstance().ITEM_OVERRIDES.forEach((id, itemData) -> {
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.bySeparator(id, ':'));
            if (item != null) {
                if (itemData.durability != null) durability.accept(item, itemData.durability);
                if (itemData.attack != null)     attackDamage.accept(item, itemData.attack.floatValue());
                if (itemData.stackSize != null)  stackSize.accept(item, itemData.stackSize);
            } else {
                getInstance().logger.log(Level.WARNING, "Item " + id + " was not found!");
            }
        });
    }
}
