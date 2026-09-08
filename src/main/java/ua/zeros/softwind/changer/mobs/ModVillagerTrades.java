package ua.zeros.softwind.changer.mobs;

import com.google.common.collect.*;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerDataHolder;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import ua.zeros.softwind.item.ModItems;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

@SuppressWarnings({"NullableProblems", "unused", "deprecation"})
public class ModVillagerTrades {

    // смарагд за предмет, 20 кількість, 16 maxUses, 2 досвід
    // new EmeraldForItems(Items.WHEAT, 20, 16, 2)
    // Предмети за смарагди 1 ціка в смарагдах, 16 кількість предметів, 1 досвід
    // new ItemsForEmeralds(Items.ARROW, 1, 16, 1)
    // new ItemsForItems(Items.BREAD, 1, Items.BEETROOT, 4, 3, 1)

    public static final Map<VillagerProfession, Int2ObjectMap<VillagerTrades.ItemListing[]>> TRADES = Util.make(Maps.newHashMap(), (mapHashMap) -> {
        mapHashMap.put(VillagerProfession.FARMER, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.BEETROOT_SEEDS, 1, 5, 3, 1), new ItemsForEmeralds(Items.POTATO, 1, 3, 3, 1), new ItemsForItems(Items.WHEAT, 4, Items.POTATO, 4, 3, 1), new ItemsForItems(Items.BREAD, 1, Items.BEETROOT, 4, 3, 1) },
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.PUMPKIN_PIE, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.APPLE, 1, 3, 3) },
                4, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.COOKIE, 1, 4, 3, 3), new ItemsForEmeralds(Items.CAKE, 4, 1, 3, 3)  }
        )));

        mapHashMap.put(VillagerProfession.FISHERMAN, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsAndItemsToItems(Items.COD, 1, Items.COD, 1, Items.COOKED_COD, 1, 3, 1), new ItemsForItems(Items.STRING, 10, Items.OAK_BOAT, 1, 3, 1) },
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(ModItems.REED.get(), 1, 3, 2), new ItemsForEmeralds(ModItems.FISH_SANDWICH.get(), 1, 3, 3, 2), new ItemsForEmeralds(Items.COD_BUCKET, 1, 1, 3, 2) },
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.FISHING_ROD, 2, 1, 3, 3), new ItemsForEmeralds(Items.BAMBOO_CHEST_RAFT, 1, 1, 3, 3) }
        )));

        mapHashMap.put(VillagerProfession.SHEPHERD, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.SHEARS, 2, 1, 3, 1) },
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.WHITE_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.ORANGE_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.MAGENTA_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.CYAN_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.BROWN_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.GREEN_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.YELLOW_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.LIME_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.RED_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.BLACK_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.PINK_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.GRAY_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.PURPLE_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.BLUE_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.LIGHT_BLUE_WOOL, 1, 16, 3, 2), new ItemsForEmeralds(Items.LIGHT_GRAY_WOOL, 1, 16, 3, 2) }
        )));

        mapHashMap.put(VillagerProfession.FLETCHER, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.FEATHER, 1, 8, 3, 1) },
                2, new VillagerTrades.ItemListing[]{new ItemsAndEmeraldsToItems(Items.GRAVEL, 10, Items.FLINT, 6, 3, 2), new ItemsForEmeralds(Items.BOW, 10, 1, 3, 2) },
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.CROSSBOW, 12, 1, 3, 2), new ItemsForEmeralds(Items.ARROW, 4, 10, 3, 2)}
        )));

        mapHashMap.put(VillagerProfession.LIBRARIAN, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.GLASS, 1, 5, 3, 1), new ItemsForEmeralds(Items.BOOKSHELF, 8, 1, 3, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.CLOCK, 4, 1, 3, 2), new ItemsForEmeralds(Items.COMPASS, 4, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.BOOK, 2, 1, 3, 3), new ItemsForEmeralds(Items.NAME_TAG, 5, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.CARTOGRAPHER, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.MAP, 2, 1, 3, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.COMPASS, 4, 1, 3, 2), new ItemsForEmeralds(Items.GLASS, 2, 16, 3, 2), new ItemsForEmeralds(Items.WHITE_BANNER, 3, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.ITEM_FRAME, 3, 1, 3, 3), new ItemsForEmeralds(Items.INK_SAC, 1, 8, 3, 3)},
                4, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.PAINTING, 3, 1, 3, 3), new ItemsForEmeralds(Items.NAME_TAG, 5, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.CLERIC, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.ROTTEN_FLESH, 1, 16, 1), new ItemsForEmeralds(Items.GLASS_BOTTLE, 1, 9, 1), new ItemsForEmeralds(Items.GOLD_INGOT, 2, 5, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.REDSTONE, 1, 2, 3, 2), new ItemsForEmeralds(Items.LAPIS_LAZULI, 1, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.GLOWSTONE, 4, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.ARMORER, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_HELMET, 2, 1, 3, 1), new ItemsForEmeralds(Items.IRON_BOOTS, 1, 1, 3, 1) },
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_CHESTPLATE, 3, 1, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.CHAINMAIL_HELMET, 10, 1, 3, 3), new ItemsForEmeralds(Items.CHAINMAIL_CHESTPLATE, 15, 1, 3, 3), new ItemsForEmeralds(Items.CHAINMAIL_LEGGINGS, 11, 1, 3, 3), new ItemsForEmeralds(Items.CHAINMAIL_BOOTS, 8, 1, 3, 3)},
                4, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_INGOT, 2, 5, 3), new ItemsForEmeralds(Items.DIAMOND_CHESTPLATE, 8, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.WEAPONSMITH, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_AXE, 5, 1, 3, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_SWORD, 1, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_INGOT, 2, 6, 3, 3), new ItemsForEmeralds(Items.DIAMOND_SWORD, 4, 1, 3, 3), new ItemsForEmeralds(Items.DIAMOND_AXE, 5, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.TOOLSMITH, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_SHOVEL, 1, 1, 3, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_PICKAXE, 2, 1, 3, 2), new ItemsForEmeralds(Items.IRON_HOE, 1, 1, 3, 2), new ItemsForEmeralds(Items.IRON_AXE, 4, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.IRON_INGOT, 2, 4, 3, 3), new ItemsForEmeralds(Items.DIAMOND_PICKAXE, 6, 1, 3, 3), new ItemsForEmeralds(Items.DIAMOND_SHOVEL, 3, 1, 3, 3), new ItemsForEmeralds(Items.DIAMOND_HOE, 3, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.BUTCHER, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.BONE_MEAL, 1, 16, 3, 1), new ItemsForEmeralds(Items.RABBIT_STEW, 1, 1, 3, 1), new ItemsForEmeralds(Items.BEETROOT_SOUP, 1, 1, 3, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(ModItems.EGG_SANDWICH.get(), 1, 3, 3, 2), new ItemsForEmeralds(ModItems.FEATHER_BLOCK.get(), 1, 8, 3, 2), new ItemsForEmeralds(ModItems.CAGE_BOX.get(), 2, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.LEATHER, 1, 5, 3, 3), new ItemsForEmeralds(ModItems.MEAT_SANDWICH.get(), 1, 3, 3, 3), new ItemsForEmeralds(ModItems.DUCK_EGG.get(), 1, 6, 3, 3), new ItemsForEmeralds(ModItems.BEAR_HIDE.get(), 1, 2, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.LEATHERWORKER, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.LEATHER_HELMET, 1, 1, 3, 1), new ItemsForEmeralds(Items.LEATHER_BOOTS, 1, 1, 3, 1), new ItemsForEmeralds(ModItems.WOOLF_ARMOR_LEATHER.get(), 2, 1, 3, 1) },
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.RABBIT_HIDE, 1, 4, 3, 2), new ItemsForEmeralds(Items.LEATHER_CHESTPLATE, 2, 1, 3, 2), new ItemsForEmeralds(Items.LEATHER_LEGGINGS, 2, 1, 3, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.LEATHER, 1, 6, 3, 3), new ItemsForEmeralds(Items.ITEM_FRAME, 2, 6, 3, 3), new ItemsForEmeralds(Items.LEATHER_HORSE_ARMOR, 6, 1, 3, 3)}
        )));

        mapHashMap.put(VillagerProfession.MASON, toIntMap(ImmutableMap.of(
                1, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.CLAY_BALL, 1, 8, 3, 1), new ItemsForEmeralds(Items.BRICK, 1, 16, 3, 1), new ItemsAndEmeraldsToItems(Items.COBBLESTONE, 64, Items.STONE, 32, 3, 1)},
                2, new VillagerTrades.ItemListing[]{new ItemsForEmeralds(Items.STONE, 1, 32, 3, 2), new ItemsForEmeralds(Items.CHISELED_STONE_BRICKS, 1, 5, 3, 2), new ItemsAndEmeraldsToItems(Items.STONE, 20, Items.DIORITE, 20, 5, 2), new ItemsAndEmeraldsToItems(Items.STONE, 20, Items.GRANITE, 20, 5, 2)},
                3, new VillagerTrades.ItemListing[]{new ItemsAndEmeraldsToItems(Items.STONE, 20, Items.ANDESITE, 20, 5, 3)}
        )));
    });

    public static final Int2ObjectMap<VillagerTrades.ItemListing[]> WANDERING_TRADER_TRADES = toIntMap(ImmutableMap.of(
            1, new VillagerTrades.ItemListing[]{
                    new ItemsForEmeralds(Items.OAK_SAPLING, 2, 1, 3, 1),
                    new ItemsForEmeralds(Items.SPRUCE_SAPLING, 2, 1, 3, 1),
                    new ItemsForEmeralds(Items.BIRCH_SAPLING, 2, 1, 3, 1),
                    new ItemsForEmeralds(Items.JUNGLE_SAPLING, 2, 1, 3, 1),
                    new ItemsForEmeralds(Items.ACACIA_SAPLING, 2, 1, 3, 1),
                    new ItemsForEmeralds(Items.CHERRY_SAPLING, 3, 1, 3, 1),
                    new ItemsForEmeralds(ModItems.PALM_SAPLING.get(), 3, 1, 3, 1),
                    new ItemsForEmeralds(ModItems.WILLOW_SAPLING.get(), 3, 1, 3, 1),
                    new ItemsForEmeralds(Items.BROWN_MUSHROOM, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.RED_MUSHROOM, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.FERN, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.DEAD_BUSH, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.DANDELION, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.POPPY, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.BLUE_ORCHID, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.ALLIUM, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.RED_TULIP, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.ORANGE_TULIP, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.WHITE_TULIP, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.PINK_TULIP, 1, 4, 3, 1),
                    new ItemsForEmeralds(Items.VERDANT_FROGLIGHT,     4, 2, 3, 1),
                    new ItemsForEmeralds(Items.PEARLESCENT_FROGLIGHT, 4, 2, 3, 1),
                    new ItemsForEmeralds(Items.OCHRE_FROGLIGHT,       4, 2, 3, 1),
                    new ItemsForEmeralds(ModItems.FARLANDS_LOG.get(),      16, 32, 1, 1),
                    new ItemsForEmeralds(ModItems.ALPHA_GRASS_BLOCK.get(), 32, 1,  1, 1),
                    new ItemsForEmeralds(ModItems.ALPHA_SAPLING.get(),     32, 1,  1, 1),
                    new DecoratedPotForEmeralds(10, 1, 1)
            },
            2, new VillagerTrades.ItemListing[]{
                    new ItemsForItems(Items.NETHER_STAR, 1, Items.MUSIC_DISC_5, 1, 1, 3),
                    new ItemsForEmeralds(ModItems.BLACK_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.BLUE_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.BROWN_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.CYAN_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.GRAY_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.GREEN_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.LIGHT_BLUE_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.LIGHT_GRAY_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.LIME_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.MAGENTA_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.ORANGE_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.PINK_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.PURPLE_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.RED_STOOL.get(), 4, 1, 4, 3),
                    new ItemsForEmeralds(ModItems.YELLOW_STOOL.get(), 4, 1, 4, 3),
            }
    ));

    private static Int2ObjectMap<VillagerTrades.ItemListing[]> toIntMap(ImmutableMap<Integer, VillagerTrades.ItemListing[]> p_35631_) {
        return new Int2ObjectOpenHashMap<>(p_35631_);
    }

    ///  Оздоблені горщики  ////////////////////////////////////////////////////////////////////////////////////////////
        record DecoratedPotForEmeralds(int price, int maxUses, int villagerXp) implements VillagerTrades.ItemListing {
            // Hardcoded id декоративних черепків, потрібно, тому що предмети черепків видалені з гри й тому з тегу ItemTags.DECORATED_POT_SHERDS
            private final static List<String> sherds = List.of(
                    "minecraft:angler_pottery_sherd",
                    "minecraft:archer_pottery_sherd",
                    "minecraft:arms_up_pottery_sherd",
                    "minecraft:blade_pottery_sherd",
                    "minecraft:brewer_pottery_sherd",
                    "minecraft:burn_pottery_sherd",
                    "minecraft:danger_pottery_sherd",
                    "minecraft:explorer_pottery_sherd",
                    "minecraft:friend_pottery_sherd",
                    "minecraft:heart_pottery_sherd",
                    "minecraft:heartbreak_pottery_sherd",
                    "minecraft:howl_pottery_sherd",
                    "minecraft:miner_pottery_sherd",
                    "minecraft:mourner_pottery_sherd",
                    "minecraft:plenty_pottery_sherd",
                    "minecraft:prize_pottery_sherd",
                    "minecraft:sheaf_pottery_sherd",
                    "minecraft:shelter_pottery_sherd",
                    "minecraft:skull_pottery_sherd",
                    "minecraft:snort_pottery_sherd"
            );

            public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
                ItemStack price = new ItemStack(Items.EMERALD, this.price);
                ItemStack itemStack = new ItemStack(Items.DECORATED_POT);

                CompoundTag itemStackTag = new CompoundTag();
                CompoundTag blockEntityTag = new CompoundTag();
                ListTag sherdTagList = new ListTag();

                // З ймовірністю 1% буде продаватися горщик з єдиним оздобленням на всі 4 сторони
                if (randomSource.nextFloat() < 0.01F) {
                    StringTag pattern = StringTag.valueOf(sherds.get(randomSource.nextInt(0, sherds.size())));
                    sherdTagList.add(pattern);
                    sherdTagList.add(pattern);
                    sherdTagList.add(pattern);
                    sherdTagList.add(pattern);
                } else {
                    for (int i = 0; i < 4; i++) {
                        sherdTagList.add(StringTag.valueOf(sherds.get(randomSource.nextInt(0, sherds.size()))));
                    }
                }

                blockEntityTag.put("sherds", sherdTagList);
                itemStackTag.put("BlockEntityTag", blockEntityTag);
                itemStack.setTag(itemStackTag);

                return new MerchantOffer(price, itemStack, this.maxUses, this.villagerXp, 0.2F);
            }

            private static DyeItem getRandomDye(RandomSource randomSource) {
                return DyeItem.byColor(DyeColor.byId(randomSource.nextInt(16)));
            }
        }

    ///  Фарбована броня  //////////////////////////////////////////////////////////////////////////////////////////////
    static class DyedArmorForEmeralds implements VillagerTrades.ItemListing {
        private final Item item;
        private final int value;
        private final int maxUses;
        private final int villagerXp;

        public DyedArmorForEmeralds(Item p_35639_, int p_35640_) {
            this(p_35639_, p_35640_, 12, 1);
        }

        public DyedArmorForEmeralds(Item item, int value, int maxUses, int xp) {
            this.item = item;
            this.value = value;
            this.maxUses = maxUses;
            this.villagerXp = xp;
        }

        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            ItemStack itemstack = new ItemStack(Items.EMERALD, this.value);
            ItemStack itemstack1 = new ItemStack(this.item);
            if (this.item instanceof DyeableArmorItem) {
                List<DyeItem> list = Lists.newArrayList();
                list.add(getRandomDye(randomSource));
                if (randomSource.nextFloat() > 0.7F) {
                    list.add(getRandomDye(randomSource));
                }

                if (randomSource.nextFloat() > 0.8F) {
                    list.add(getRandomDye(randomSource));
                }

                itemstack1 = DyeableLeatherItem.dyeArmor(itemstack1, list);
            }

            return new MerchantOffer(itemstack, itemstack1, this.maxUses, this.villagerXp, 0.2F);
        }

        private static DyeItem getRandomDye(RandomSource randomSource) {
            return DyeItem.byColor(DyeColor.byId(randomSource.nextInt(16)));
        }
    }

    static class EmeraldForItems implements VillagerTrades.ItemListing {
        private final Item item;
        private final int cost;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public EmeraldForItems(ItemLike itemLike, int cost, int maxUses, int xp) {
            this.item = itemLike.asItem();
            this.cost = cost;
            this.maxUses = maxUses;
            this.villagerXp = xp;
            this.priceMultiplier = 0.05F;
        }

        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            ItemStack itemstack = new ItemStack(this.item, this.cost);
            return new MerchantOffer(itemstack, new ItemStack(Items.EMERALD), this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class ItemsForItems implements VillagerTrades.ItemListing {
        private final Item item;
        private final int cost;
        private final Item itemTo;
        private final int costTo;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public ItemsForItems(ItemLike itemLike, int cost, ItemLike itemLikeTo, int cost2, int maxUses, int xp) {
            this.item = itemLike.asItem();
            this.cost = cost;
            this.itemTo = itemLikeTo.asItem();
            this.costTo = cost2;
            this.maxUses = maxUses;
            this.villagerXp = xp;
            this.priceMultiplier = 0.05F;
        }

        public MerchantOffer getOffer(Entity p_219682_, RandomSource p_219683_) {
            ItemStack itemstack = new ItemStack(this.item, this.cost);
            ItemStack itemstack2 = new ItemStack(this.itemTo, this.costTo);
            return new MerchantOffer(itemstack, itemstack2, this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class EmeraldsForVillagerTypeItem implements VillagerTrades.ItemListing {
        private final Map<VillagerType, Item> trades;
        private final int cost;
        private final int maxUses;
        private final int villagerXp;

        public EmeraldsForVillagerTypeItem(int cost, int maxUses, int xp, Map<VillagerType, Item> trades) {
            if (Boolean.FALSE) // FORGE: Modders can add custom villager types, so remove this validation, weird condition is to make the compiler not strip this dead code, breaking some mixins
                BuiltInRegistries.VILLAGER_TYPE.stream().filter((p_35680_) -> !trades.containsKey(p_35680_)).findAny().ifPresent((p_258962_) -> {
                    throw new IllegalStateException("Missing trade for villager type: " + BuiltInRegistries.VILLAGER_TYPE.getKey(p_258962_));
                });
            this.trades = trades;
            this.cost = cost;
            this.maxUses = maxUses;
            this.villagerXp = xp;
        }

        @Nullable
        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            if (entity instanceof VillagerDataHolder) {
                Item item = this.trades.get(((VillagerDataHolder)entity).getVillagerData().getType());
                if (item == null) return null; // FORGE: Account for modded villager types by returning null if there is no trade
                ItemStack itemstack = new ItemStack(item, this.cost);
                return new MerchantOffer(itemstack, new ItemStack(Items.EMERALD), this.maxUses, this.villagerXp, 0.05F);
            } else {
                return null;
            }
        }
    }

    static class EnchantBookForEmeralds implements VillagerTrades.ItemListing {
        private final int villagerXp;

        public EnchantBookForEmeralds(int xp) {
            this.villagerXp = xp;
        }

        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            List<Enchantment> list = BuiltInRegistries.ENCHANTMENT.stream().filter(Enchantment::isTradeable).toList();
            Enchantment enchantment = list.get(randomSource.nextInt(list.size()));
            int i = Mth.nextInt(randomSource, enchantment.getMinLevel(), enchantment.getMaxLevel());
            ItemStack itemstack = EnchantedBookItem.createForEnchantment(new EnchantmentInstance(enchantment, i));
            int j = 2 + randomSource.nextInt(5 + i * 10) + 3 * i;
            if (enchantment.isTreasureOnly()) {
                j *= 2;
            }

            if (j > 64) {
                j = 64;
            }

            return new MerchantOffer(new ItemStack(Items.EMERALD, j), new ItemStack(Items.BOOK), itemstack, 12, this.villagerXp, 0.2F);
        }
    }

    static class EnchantedItemForEmeralds implements VillagerTrades.ItemListing {
        private final ItemStack itemStack;
        private final int baseEmeraldCost;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public EnchantedItemForEmeralds(Item item, int baseEmeraldCost, int maxUses, int xp) {
            this(item, baseEmeraldCost, maxUses, xp, 0.05F);
        }

        public EnchantedItemForEmeralds(Item item, int baseEmeraldCost, int maxUses, int xp, float priceMultiplier) {
            this.itemStack = new ItemStack(item);
            this.baseEmeraldCost = baseEmeraldCost;
            this.maxUses = maxUses;
            this.villagerXp = xp;
            this.priceMultiplier = priceMultiplier;
        }

        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            int i = 5 + randomSource.nextInt(15);
            ItemStack itemstack = EnchantmentHelper.enchantItem(randomSource, new ItemStack(this.itemStack.getItem()), i, false);
            int j = Math.min(this.baseEmeraldCost + i, 64);
            ItemStack itemstack1 = new ItemStack(Items.EMERALD, j);
            return new MerchantOffer(itemstack1, itemstack, this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class ItemsAndEmeraldsToItems implements VillagerTrades.ItemListing {
        private final ItemStack fromItem;
        private final int fromCount;
        private final int emeraldCost;
        private final ItemStack toItem;
        private final int toCount;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public ItemsAndEmeraldsToItems(ItemLike itemLike, int fromCount, Item toItem, int toCount, int maxUses, int xp) {
            this(itemLike, fromCount, 1, toItem, toCount, maxUses, xp);
        }

        public ItemsAndEmeraldsToItems(ItemLike itemLike, int fromCount, int emeraldCost, Item toItem, int toCount, int maxUses, int xp) {
            this.fromItem = new ItemStack(itemLike);
            this.fromCount = fromCount;
            this.emeraldCost = emeraldCost;
            this.toItem = new ItemStack(toItem);
            this.toCount = toCount;
            this.maxUses = maxUses;
            this.villagerXp = xp;
            this.priceMultiplier = 0.05F;
        }

        @Nullable
        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            return new MerchantOffer(new ItemStack(Items.EMERALD, this.emeraldCost), new ItemStack(this.fromItem.getItem(), this.fromCount), new ItemStack(this.toItem.getItem(), this.toCount), this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class ItemsAndItemsToItems implements VillagerTrades.ItemListing {
        private final ItemStack fromItem;
        private final int fromCount;
        private final ItemStack fromItem2;
        private final int fromCount2;
        private final ItemStack toItem;
        private final int toCount;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public ItemsAndItemsToItems(ItemLike itemLike, int fromCount, ItemLike itemLike2, int fromCount2, Item toItem, int toCount, int maxUses, int xp) {
            this.fromItem = new ItemStack(itemLike);
            this.fromCount = fromCount;
            this.fromItem2 = new ItemStack(itemLike2);
            this.fromCount2 = fromCount2;
            this.toItem = new ItemStack(toItem);
            this.toCount = toCount;
            this.maxUses = maxUses;
            this.villagerXp = xp;
            this.priceMultiplier = 0.05F;
        }

        @Nullable
        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            return new MerchantOffer(new ItemStack(this.fromItem.getItem(), this.fromCount), new ItemStack(this.fromItem2.getItem(), this.fromCount2), new ItemStack(this.toItem.getItem(), this.toCount), this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class ItemsForEmeralds implements VillagerTrades.ItemListing {
        private final ItemStack itemStack;
        private final int emeraldCost;
        private final int numberOfItems;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public ItemsForEmeralds(Block block, int emeraldCost, int numberOfItems, int maxUses, int villagerXp) {
            this(new ItemStack(block), emeraldCost, numberOfItems, maxUses, villagerXp);
        }

        public ItemsForEmeralds(Item item, int emeraldCost, int numberOfItems, int villagerXp) {
            this(new ItemStack(item), emeraldCost, numberOfItems, 12, villagerXp);
        }

        public ItemsForEmeralds(Item item, int emeraldCost, int numberOfItems, int maxUses, int villagerXp) {
            this(new ItemStack(item), emeraldCost, numberOfItems, maxUses, villagerXp);
        }

        public ItemsForEmeralds(ItemStack itemStack, int emeraldCost, int numberOfItems, int maxUses, int villagerXp) {
            this(itemStack, emeraldCost, numberOfItems, maxUses, villagerXp, 0.05F);
        }

        public ItemsForEmeralds(ItemStack itemStack, int emeraldCost, int numberOfItems, int maxUses, int villagerXp, float priceMultiplier) {
            this.itemStack = itemStack;
            this.emeraldCost = emeraldCost;
            this.numberOfItems = numberOfItems;
            this.maxUses = maxUses;
            this.villagerXp = villagerXp;
            this.priceMultiplier = priceMultiplier;
        }

        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            return new MerchantOffer(new ItemStack(Items.EMERALD, this.emeraldCost), new ItemStack(this.itemStack.getItem(), this.numberOfItems), this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class SuspiciousStewForEmerald implements VillagerTrades.ItemListing {
        final MobEffect effect;
        final int duration;
        final int xp;
        private final float priceMultiplier;

        public SuspiciousStewForEmerald(MobEffect mobEffect, int duration, int xp) {
            this.effect = mobEffect;
            this.duration = duration;
            this.xp = xp;
            this.priceMultiplier = 0.05F;
        }

        @Nullable
        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            ItemStack itemstack = new ItemStack(Items.SUSPICIOUS_STEW, 1);
            SuspiciousStewItem.saveMobEffect(itemstack, this.effect, this.duration);
            return new MerchantOffer(new ItemStack(Items.EMERALD, 1), itemstack, 12, this.xp, this.priceMultiplier);
        }
    }

    static class TippedArrowForItemsAndEmeralds implements VillagerTrades.ItemListing {
        private final ItemStack toItem;
        private final int toCount;
        private final int emeraldCost;
        private final int maxUses;
        private final int villagerXp;
        private final Item fromItem;
        private final int fromCount;
        private final float priceMultiplier;

        public TippedArrowForItemsAndEmeralds(Item item, int fromCount, Item p_35795_, int toCount, int emeraldCost, int maxUses, int xp) {
            this.toItem = new ItemStack(p_35795_);
            this.emeraldCost = emeraldCost;
            this.maxUses = maxUses;
            this.villagerXp = xp;
            this.fromItem = item;
            this.fromCount = fromCount;
            this.toCount = toCount;
            this.priceMultiplier = 0.05F;
        }

        public MerchantOffer getOffer(Entity p_219705_, RandomSource p_219706_) {
            ItemStack itemstack = new ItemStack(Items.EMERALD, this.emeraldCost);
            List<Potion> list = BuiltInRegistries.POTION.stream().filter((p_35804_) -> !p_35804_.getEffects().isEmpty() && PotionBrewing.isBrewablePotion(p_35804_)).toList();
            Potion potion = list.get(p_219706_.nextInt(list.size()));
            ItemStack itemstack1 = PotionUtils.setPotion(new ItemStack(this.toItem.getItem(), this.toCount), potion);
            return new MerchantOffer(itemstack, new ItemStack(this.fromItem, this.fromCount), itemstack1, this.maxUses, this.villagerXp, this.priceMultiplier);
        }
    }

    static class TreasureMapForEmeralds implements VillagerTrades.ItemListing {
        private final int emeraldCost;
        private final TagKey<Structure> destination;
        private final String displayName;
        private final MapDecoration.Type destinationType;
        private final int maxUses;
        private final int villagerXp;

        public TreasureMapForEmeralds(int emeraldCost, TagKey<Structure> destination, String displayName, MapDecoration.Type destinationType, int maxUses, int villagerXp) {
            this.emeraldCost = emeraldCost;
            this.destination = destination;
            this.displayName = displayName;
            this.destinationType = destinationType;
            this.maxUses = maxUses;
            this.villagerXp = villagerXp;
        }

        @Nullable
        public MerchantOffer getOffer(Entity entity, RandomSource randomSource) {
            if (!(entity.level() instanceof ServerLevel serverlevel)) {
                return null;
            } else {
                BlockPos blockpos = serverlevel.findNearestMapStructure(this.destination, entity.blockPosition(), 100, true);
                if (blockpos != null) {
                    ItemStack itemstack = MapItem.create(serverlevel, blockpos.getX(), blockpos.getZ(), (byte)2, true, true);
                    MapItem.renderBiomePreviewMap(serverlevel, itemstack);
                    MapItemSavedData.addTargetDecoration(itemstack, blockpos, "+", this.destinationType);
                    itemstack.setHoverName(Component.translatable(this.displayName));
                    return new MerchantOffer(new ItemStack(Items.EMERALD, this.emeraldCost), new ItemStack(Items.COMPASS), itemstack, this.maxUses, this.villagerXp, 0.2F);
                } else {
                    return null;
                }
            }
        }
    }
    
    
}
