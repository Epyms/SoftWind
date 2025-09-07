package ua.zeros.softwind.changer;

import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.fml.common.Mod;

import java.util.Iterator;
import java.util.Set;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DisableItem {

    private static final Set<ItemLike> DISABLED_ITEM = Set.of(
            Items.SNIFFER_EGG,
            Items.SHIELD,
            Items.ECHO_SHARD,
            Items.RECOVERY_COMPASS, // Видалити з тегів предметів
            Items.PHANTOM_MEMBRANE, // Видалити з тегів предметів
            Items.TOTEM_OF_UNDYING, // Видалити з тегів предметів
            Items.BRUSH, // Видалити з тегів предметів
            Items.LINGERING_POTION, // Видалити з тегів предметів
            Items.BIG_DRIPLEAF, // Видалити з тегів предметів
            Items.WARPED_FUNGUS_ON_A_STICK, // Видалити з тегів предметів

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
            Items.SALMON_SPAWN_EGG, // Видалити з тегів предметів
            Items.SALMON_BUCKET, // Видалити з тегів предметів
            Items.TROPICAL_FISH_SPAWN_EGG, // Видалити з тегів предметів
            Items.TROPICAL_FISH_BUCKET, // Видалити з тегів предметів
            Items.PUFFERFISH_SPAWN_EGG, // Видалити з тегів предметів
            Items.PUFFERFISH_BUCKET, // Видалити з тегів предметів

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
            Items.SNIFFER_SPAWN_EGG, // Видалити з тегів предметів
            Items.CAMEL_SPAWN_EGG, // Видалити з тегів предметів
            Items.TRADER_LLAMA_SPAWN_EGG, // Видалити з тегів предметів
            Items.LLAMA_SPAWN_EGG, // Видалити з тегів предметів
            Items.PHANTOM_SPAWN_EGG, // Видалити з тегів предметів
            Items.WARDEN_SPAWN_EGG, // Видалити з тегів предметів
            Items.ENDERMITE_SPAWN_EGG, // Видалити з тегів предметів
            Items.VINDICATOR_SPAWN_EGG, // Видалити з тегів предметів
            Items.STRIDER_SPAWN_EGG, // Видалити з тегів предметів
            Items.RAVAGER_SPAWN_EGG, // Видалити з тегів предметів
            Items.ALLAY_SPAWN_EGG, // Видалити з тегів предметів

            // Стріли
            Items.SPECTRAL_ARROW, // Видалити з тегів предметів
            Items.TIPPED_ARROW, // Видалити з тегів предметів

            // Човни
            Items.SPRUCE_BOAT, // Видалити з тегів предметів
            Items.SPRUCE_CHEST_BOAT, // Видалити з тегів предметів
            Items.BIRCH_BOAT, // Видалити з тегів предметів
            Items.BIRCH_CHEST_BOAT, // Видалити з тегів предметів
            Items.JUNGLE_BOAT, // Видалити з тегів предметів
            Items.JUNGLE_CHEST_BOAT, // Видалити з тегів предметів
            Items.ACACIA_BOAT, // Видалити з тегів предметів
            Items.ACACIA_CHEST_BOAT, // Видалити з тегів предметів
            Items.DARK_OAK_BOAT, // Видалити з тегів предметів
            Items.DARK_OAK_CHEST_BOAT, // Видалити з тегів предметів
            Items.MANGROVE_BOAT, // Видалити з тегів предметів
            Items.MANGROVE_CHEST_BOAT, // Видалити з тегів предметів
            Items.CHERRY_BOAT, // Видалити з тегів предметів
            Items.CHERRY_CHEST_BOAT, // Видалити з тегів предметів

            // їжа
            Items.BEEF, // Видалити з тегів предметів
            Items.COOKED_BEEF, // Видалити з тегів предметів
            Items.MUTTON, // Видалити з тегів предметів
            Items.COOKED_MUTTON, // Видалити з тегів предметів
            Items.CHICKEN, // Видалити з тегів предметів
            Items.COOKED_CHICKEN, // Видалити з тегів предметів
            Items.RABBIT, // Видалити з тегів предметів
            Items.COOKED_RABBIT, // Видалити з тегів предметів
            Items.SALMON, // Видалити з тегів предметів
            Items.COOKED_SALMON, // Видалити з тегів предметів
            Items.TROPICAL_FISH, // Видалити з тегів предметів

            // Скалк
            Items.SCULK, // Видалити з тегів предметів
            Items.SCULK_CATALYST, // Видалити з тегів предметів
            Items.SCULK_SENSOR, // Видалити з тегів предметів
            Items.SCULK_SHRIEKER, // Видалити з тегів предметів
            Items.SCULK_VEIN, // Видалити з тегів предметів
            Items.CALIBRATED_SCULK_SENSOR, // Видалити з тегів предметів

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

    public static Iterator<ItemLike> getIterator() {
        return DISABLED_ITEM.iterator();
    }

    public static boolean isDisabled(ItemLike itemLike) {
        return (DISABLED_ITEM.contains(itemLike));
    }
}
