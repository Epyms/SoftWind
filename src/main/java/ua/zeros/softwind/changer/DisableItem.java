package ua.zeros.softwind.changer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.fml.common.Mod;
import ua.zeros.softwind.changer.data_config.DataLoader;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@SuppressWarnings("deprecation")
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DisableItem {

    private static final String TAG_DIRECTORY = "tags/items";

    private final Set<ItemLike> disabledItems;
    private Set<String> disabledItemId;
    private boolean initialized = false;

    private DisableItem() {
        Set<Item> vanillaItems = Set.of(
                Items.SNIFFER_EGG,
                Items.SHIELD,
                Items.ECHO_SHARD,
                Items.PHANTOM_MEMBRANE,
                Items.TOTEM_OF_UNDYING,
                Items.BRUSH,
                Items.LINGERING_POTION,
                Items.BIG_DRIPLEAF,
                Items.WARPED_FUNGUS_ON_A_STICK,

                Items.DISC_FRAGMENT_5,

                Items.SMALL_DRIPLEAF,

                // Квіти сніфера
                Items.PITCHER_PLANT,
                Items.PITCHER_POD,
                Items.TORCHFLOWER,
                Items.TORCHFLOWER_SEEDS,

                // Обтесена деревина
                Items.STRIPPED_OAK_WOOD,
                Items.STRIPPED_SPRUCE_WOOD,
                Items.STRIPPED_BIRCH_WOOD,
                Items.STRIPPED_JUNGLE_WOOD,
                Items.STRIPPED_ACACIA_WOOD,
                Items.STRIPPED_CHERRY_WOOD,
                Items.STRIPPED_CRIMSON_HYPHAE,
                Items.STRIPPED_WARPED_HYPHAE,

                // Деревина з корою зі всіх сторін
                Items.OAK_WOOD,
                Items.SPRUCE_WOOD,
                Items.BIRCH_WOOD,
                Items.JUNGLE_WOOD,
                Items.ACACIA_WOOD,
                Items.CHERRY_WOOD,
                Items.CRIMSON_HYPHAE,
                Items.WARPED_HYPHAE,

                // Таблички й деревина
                Items.MANGROVE_FENCE,
                Items.MANGROVE_BUTTON,
                Items.MANGROVE_DOOR,
                Items.MANGROVE_FENCE_GATE,
                Items.MANGROVE_HANGING_SIGN,
                Items.MANGROVE_LEAVES,
                Items.MANGROVE_LOG,
                Items.MANGROVE_PLANKS,
                Items.MANGROVE_PRESSURE_PLATE,
                Items.MANGROVE_PROPAGULE,
                Items.MANGROVE_ROOTS,
                Items.MANGROVE_SIGN,
                Items.MANGROVE_SLAB,
                Items.MANGROVE_STAIRS,
                Items.MANGROVE_TRAPDOOR,
                Items.MANGROVE_WOOD,
                Items.MUDDY_MANGROVE_ROOTS,
                Items.STRIPPED_MANGROVE_LOG,
                Items.STRIPPED_MANGROVE_WOOD,
                Items.DARK_OAK_BUTTON,
                Items.DARK_OAK_DOOR,
                Items.DARK_OAK_FENCE,
                Items.DARK_OAK_FENCE_GATE,
                Items.DARK_OAK_HANGING_SIGN,
                Items.DARK_OAK_LEAVES,
                Items.DARK_OAK_LOG,
                Items.DARK_OAK_PLANKS,
                Items.DARK_OAK_PRESSURE_PLATE,
                Items.DARK_OAK_SAPLING,
                Items.DARK_OAK_SIGN,
                Items.DARK_OAK_SLAB,
                Items.DARK_OAK_STAIRS,
                Items.DARK_OAK_TRAPDOOR,
                Items.DARK_OAK_WOOD,
                Items.STRIPPED_DARK_OAK_LOG,
                Items.STRIPPED_DARK_OAK_WOOD,

                // Підозрілі блоки з археології
                Items.SUSPICIOUS_SAND,
                Items.SUSPICIOUS_GRAVEL,

                // Гончарні черепки
                Items.ANGLER_POTTERY_SHERD,
                Items.ARCHER_POTTERY_SHERD,
                Items.ARMS_UP_POTTERY_SHERD,
                Items.BLADE_POTTERY_SHERD,
                Items.BREWER_POTTERY_SHERD,
                Items.BURN_POTTERY_SHERD,
                Items.DANGER_POTTERY_SHERD,
                Items.EXPLORER_POTTERY_SHERD,
                Items.FRIEND_POTTERY_SHERD,
                Items.HEART_POTTERY_SHERD,
                Items.HEARTBREAK_POTTERY_SHERD,
                Items.HOWL_POTTERY_SHERD,
                Items.MINER_POTTERY_SHERD,
                Items.MOURNER_POTTERY_SHERD,
                Items.PLENTY_POTTERY_SHERD,
                Items.PRIZE_POTTERY_SHERD,
                Items.SHEAF_POTTERY_SHERD,
                Items.SHELTER_POTTERY_SHERD,
                Items.SKULL_POTTERY_SHERD,
                Items.SNORT_POTTERY_SHERD,

                // Ковальські шаблони
                Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE,
                Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE,

                // Риба
                Items.SALMON_SPAWN_EGG,
                Items.SALMON_BUCKET,
                Items.TROPICAL_FISH_SPAWN_EGG,
                Items.TROPICAL_FISH_BUCKET,
//                Items.PUFFERFISH_SPAWN_EGG,
//                Items.PUFFERFISH_BUCKET,

                // Глазурована кераміка
                Items.WHITE_GLAZED_TERRACOTTA,
                Items.ORANGE_GLAZED_TERRACOTTA,
                Items.MAGENTA_GLAZED_TERRACOTTA,
                Items.LIGHT_BLUE_GLAZED_TERRACOTTA,
                Items.YELLOW_GLAZED_TERRACOTTA,
                Items.LIME_GLAZED_TERRACOTTA,
                Items.PINK_GLAZED_TERRACOTTA,
                Items.GRAY_GLAZED_TERRACOTTA,
                Items.LIGHT_GRAY_GLAZED_TERRACOTTA,
                Items.CYAN_GLAZED_TERRACOTTA,
                Items.PURPLE_GLAZED_TERRACOTTA,
                Items.BLUE_GLAZED_TERRACOTTA,
                Items.BROWN_GLAZED_TERRACOTTA,
                Items.GREEN_GLAZED_TERRACOTTA,
                Items.RED_GLAZED_TERRACOTTA,
                Items.BLACK_GLAZED_TERRACOTTA,

                // Яйця спавну мобів
                Items.SNIFFER_SPAWN_EGG,
                Items.CAMEL_SPAWN_EGG,
                Items.TRADER_LLAMA_SPAWN_EGG,
//            Items.LLAMA_SPAWN_EGG,
                Items.PHANTOM_SPAWN_EGG,
                Items.WARDEN_SPAWN_EGG,
                Items.ENDERMITE_SPAWN_EGG,
                Items.VINDICATOR_SPAWN_EGG,
                Items.STRIDER_SPAWN_EGG,
                Items.RAVAGER_SPAWN_EGG,
                Items.ALLAY_SPAWN_EGG,
                Items.PANDA_SPAWN_EGG,

                // Стріли
                Items.SPECTRAL_ARROW,
                Items.TIPPED_ARROW,

                // Човни
                Items.SPRUCE_BOAT,
                Items.SPRUCE_CHEST_BOAT,
                Items.BIRCH_BOAT,
                Items.BIRCH_CHEST_BOAT,
                Items.JUNGLE_BOAT,
                Items.JUNGLE_CHEST_BOAT,
                Items.ACACIA_BOAT,
                Items.ACACIA_CHEST_BOAT,
                Items.DARK_OAK_BOAT,
                Items.DARK_OAK_CHEST_BOAT,
                Items.MANGROVE_BOAT,
                Items.MANGROVE_CHEST_BOAT,
                Items.CHERRY_BOAT,
                Items.CHERRY_CHEST_BOAT,

                // їжа
                Items.BEEF,
                Items.COOKED_BEEF,
                Items.MUTTON,
                Items.COOKED_MUTTON,
                Items.CHICKEN,
                Items.COOKED_CHICKEN,
                Items.RABBIT,
                Items.COOKED_RABBIT,
                Items.SALMON,
                Items.COOKED_SALMON,
                Items.TROPICAL_FISH,

                // Скалк
                Items.SCULK,
                Items.SCULK_CATALYST,
                Items.SCULK_SENSOR,
                Items.SCULK_SHRIEKER,
                Items.SCULK_VEIN,
                Items.CALIBRATED_SCULK_SENSOR,

                // Мідь
                Items.COPPER_ORE,
                Items.DEEPSLATE_COPPER_ORE,
                Items.RAW_COPPER_BLOCK,
                Items.COPPER_BLOCK,
                Items.EXPOSED_COPPER,
                Items.WEATHERED_COPPER,
                Items.OXIDIZED_COPPER,
                Items.CUT_COPPER,
                Items.EXPOSED_CUT_COPPER,
                Items.WEATHERED_CUT_COPPER,
                Items.OXIDIZED_CUT_COPPER,
                Items.CUT_COPPER_STAIRS,
                Items.EXPOSED_CUT_COPPER_STAIRS,
                Items.WEATHERED_CUT_COPPER_STAIRS,
                Items.OXIDIZED_CUT_COPPER_STAIRS,
                Items.CUT_COPPER_SLAB,
                Items.EXPOSED_CUT_COPPER_SLAB,
                Items.WEATHERED_CUT_COPPER_SLAB,
                Items.OXIDIZED_CUT_COPPER_SLAB,
                Items.WAXED_COPPER_BLOCK,
                Items.WAXED_EXPOSED_COPPER,
                Items.WAXED_WEATHERED_COPPER,
                Items.WAXED_OXIDIZED_COPPER,
                Items.WAXED_CUT_COPPER,
                Items.WAXED_EXPOSED_CUT_COPPER,
                Items.WAXED_WEATHERED_CUT_COPPER,
                Items.WAXED_OXIDIZED_CUT_COPPER,
                Items.WAXED_CUT_COPPER_STAIRS,
                Items.WAXED_EXPOSED_CUT_COPPER_STAIRS,
                Items.WAXED_WEATHERED_CUT_COPPER_STAIRS,
                Items.WAXED_OXIDIZED_CUT_COPPER_STAIRS,
                Items.WAXED_CUT_COPPER_SLAB,
                Items.WAXED_EXPOSED_CUT_COPPER_SLAB,
                Items.WAXED_WEATHERED_CUT_COPPER_SLAB,
                Items.WAXED_OXIDIZED_CUT_COPPER_SLAB,
                Items.RAW_COPPER,
                Items.COPPER_INGOT
        );

        this.disabledItems = new HashSet<>(vanillaItems);
        DataLoader.addAllDisabledItems(this.disabledItems);
        this.disabledItemId = this.copyId();
    }

    private void initialize() {
        if (this.initialized) return;
        // Перевірка чи реєстр forge уже відпрацював, якщо так, то можна додавати усі модові предмети до списку
        if (!ModItems.BEAR_HIDE.isPresent()) return;

        if (SoftwindPlugin.IS_AETHER_LOADED && SoftwindPlugin.AETHER_INTEGRATION) {
            AetherCommon.setupDisabledItems(this.disabledItems);
        }

        this.disabledItemId.clear(); // очищення, щоб не було дублікатів
        this.disabledItemId = this.copyId();
        this.initialized = true;
    }

    private static DisableItem instance;
    public static DisableItem getInstance() {
        if (instance == null) instance = new DisableItem();
        return instance;
    }

    public static boolean isItemTagDirectory(String directory) {
        return TAG_DIRECTORY.equals(directory);
    }

    public Iterator<ItemLike> getIterator() {
        return this.disabledItems.iterator();
    }

    public boolean isDisabled(ItemLike itemLike) {
        if (!this.initialized) {
            this.initialize();
        }
        return this.disabledItems.contains(itemLike);
    }

    public boolean isDisabled(String id) {
        if (!this.initialized) this.initialize();
        return this.disabledItemId.contains(id);
    }

    private Set<String> copyId() {
        Set<String> set = new HashSet<>();
        this.disabledItems.forEach((item) -> set.add(BuiltInRegistries.ITEM.getKey((Item) item).toString()));
        return set;
    }

}
