package ua.zeros.softwind.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.mixin.minecraft.composter.CompostablesAccessor;
import ua.zeros.softwind.server.ModFoodData;
import ua.zeros.softwind.server.ModMenuType;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SoftWind.MODID);

    public static final RegistryObject<Item> BEAR_HIDE = ITEMS.register("bear_hide", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOTH = ITEMS.register("cloth", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DUCK_EGG = ITEMS.register("duck_egg", () -> new DuckEgg(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> SLIME_BUCKET = ITEMS.register("slime_bucket", () -> new SlimeBucketItem(EntityType.SLIME, SoundEvents.SLIME_SQUISH_SMALL, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> STAR_FUEL = ITEMS.register("star_fuel", () -> new Item(new Item.Properties().stacksTo(1).fireResistant()));

    public static final RegistryObject<Item> LEAF_LITTER = registerBlock("leaf_litter", SwBlocks.LEAF_LITTER);
    public static final RegistryObject<Item> BIG_DANDELION = registerBlock("big_dandelion", SwBlocks.BIG_DANDELION);

    public static final RegistryObject<Item> PIPE = registerBlock("pipe", SwBlocks.PIPE);
    public static final RegistryObject<Item> MARIO_BRICKS = registerBlock("mario_bricks", SwBlocks.MARIO_BRICKS);
    public static final RegistryObject<Item> MARIO_BRICKS_STAIRS = registerBlock("mario_bricks_stairs", SwBlocks.MARIO_BRICKS_STAIRS);
    public static final RegistryObject<Item> PEDESTAL = registerBlock("pedestal", SwBlocks.PEDESTAL);
    public static final RegistryObject<Item> ENDERMAN_HEAD = ITEMS.register("enderman_head", () -> new StandingAndWallBlockItem(SwBlocks.ENDERMAN_HEAD.get(), SwBlocks.ENDERMAN_WALL_HEAD.get(), (new Item.Properties()).rarity(Rarity.UNCOMMON), Direction.DOWN));
    public static final RegistryObject<Item> ENDER_EYE_JAR = registerBlock("ender_eye_jar", SwBlocks.ENDER_EYE_JAR);

    public static final RegistryObject<Item> SULFUR = registerBlock("sulfur", SwBlocks.SULFUR);
    public static final RegistryObject<Item> POTENT_SULFUR = registerBlock("potent_sulfur", SwBlocks.POTENT_SULFUR);

    public static final RegistryObject<Item> OBSIDIAN_PRESSURE_PLATE = registerBlock("obsidian_pressure_plate", SwBlocks.OBSIDIAN_PRESSURE_PLATE);

    public static final RegistryObject<Item> BUBBLE_GUN = ITEMS.register("bubble_gun", () -> new BubblesGunItem(new Item.Properties().stacksTo(1)));

    ///  Вибухівка  ////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> DETONATOR = ITEMS.register("detonator", () -> new DetonatorItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DYNAMITE = ITEMS.register("dynamite", () -> new DynamiteItem(new Item.Properties().stacksTo(8)));
    public static final RegistryObject<Item> REMOTE_DYNAMITE = ITEMS.register("remote_dynamite", () -> new RemoteDynamiteItem(new Item.Properties().stacksTo(8)));

    ///  Альфа блоки ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> ALPHA_GRASS_BLOCK = registerBlock("alpha_grass_block", SwBlocks.ALPHA_GRASS_BLOCK);
    public static final RegistryObject<Item> ALPHA_SAPLING = registerBlock("alpha_sapling", SwBlocks.ALPHA_SAPLING);
    public static final RegistryObject<Item> ALPHA_LEAVES = registerBlock("alpha_leaves", SwBlocks.ALPHA_LEAVES);

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static final RegistryObject<Item> GOLDEN_BARS = registerBlock("golden_bars", SwBlocks.GOLDEN_BARS);

    public static final RegistryObject<Item> FAN_BLOCK = registerBlock("fan_block", SwBlocks.FAN_BLOCK);

    public static final RegistryObject<Item> ANDESITE_ORE = registerBlock("andesite_ore", SwBlocks.ANDESITE_ORE);
    public static final RegistryObject<Item> DIORITE_ORE = registerBlock("diorite_ore", SwBlocks.DIORITE_ORE);
    public static final RegistryObject<Item> GRANITE_ORE = registerBlock("granite_ore", SwBlocks.GRANITE_ORE);

    public static final RegistryObject<Item> CLOTH_BLOCK = registerBlock("cloth_block", SwBlocks.CLOTH);
    public static final RegistryObject<Item> FEATHER_BLOCK = registerBlock("feather_block", SwBlocks.FEATHER_BLOCK);
    public static final RegistryObject<Item> SWEET_BERRY_BUSH = registerBlock("sweet_berry_bush_stem", SwBlocks.SWEET_BERRY_BUSH);

    public static final RegistryObject<Item> CARVED_MELON = ITEMS.register("carved_melon", () -> new EndermanMaskItem(SwBlocks.CARVED_MELON.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACK_MELON_LANTERN = registerBlock("jack_melon_lantern", SwBlocks.JACK_MELON_LANTERN);
    public static final RegistryObject<Item> TRUE_MELON = registerBlock("true_melon", SwBlocks.TRUE_MELON);
    public static final RegistryObject<Item> CARVED_TRUE_MELON = ITEMS.register("carved_true_melon", () -> new EndermanMaskItem(SwBlocks.CARVED_TRUE_MELON.get(), new Item.Properties()));

    public static final RegistryObject<Item> JACK_TRUE_MELON_LANTERN = registerBlock("jack_true_melon_lantern", SwBlocks.JACK_TRUE_MELON_LANTERN);

    public static final RegistryObject<Item> ROUGH_BED = ITEMS.register("rough_bed", () -> new VillagerBedItem(Blocks.YELLOW_BED, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> TRUE_MELON_SEEDS = ITEMS.register("true_melon_seeds", () -> new ItemNameBlockItem(SwBlocks.TRUE_MELON_STEM.get(), new Item.Properties()));

    public static final RegistryObject<Item> WATER_GRASS = ITEMS.register("water_grass", () -> new DoubleHighBlockItem(SwBlocks.WATER_GRASS.get(), new Item.Properties()));
    public static final RegistryObject<Item> REED = ITEMS.register("reed", () -> new DoubleHighBlockItem(SwBlocks.REED.get(), new Item.Properties()));

    public static final RegistryObject<Item> ENDER_LENS = registerBlock("ender_lens", SwBlocks.ENDER_LENS);
    public static final RegistryObject<Item> CAGE_BOX = ITEMS.register("cage_box", () -> new CageBoxItem(SwBlocks.CAGE_BOX.get(), new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> GLASS_ITEM_FRAME = ITEMS.register("glass_item_frame", () -> new GlassItemFrameItem(ModEntityType.GLASS_ITEM_FRAME, new Item.Properties()));
    public static final RegistryObject<Item> GLOW_GLASS_ITEM_FRAME = ITEMS.register("glow_glass_item_frame", () -> new GlassItemFrameItem(ModEntityType.GLOW_GLASS_ITEM_FRAME, new Item.Properties()));

    public static final RegistryObject<Item> WOOLF_ARMOR_LEATHER = ITEMS.register("wolf_armor_leather", () -> new DyeableWolfArmorItem(7, "leather", new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WOOLF_ARMOR_TURTLE = ITEMS.register("wolf_armor_turtle", () -> new WolfArmorItem(15, "turtle", new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WOOLF_ARMOR_RUBY = ITEMS.register("wolf_armor_ruby", () -> new WolfArmorItem(20, "ruby", new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BOWL_OF_GLASS = ITEMS.register("bowl_of_glass", () -> new BowlFoodItem((new Item.Properties()).food(ModFoodData.BOWL_OF_GLASS).stacksTo(1)));
    public static final RegistryObject<Item> CHOCOLATE_BAR = ITEMS.register("chocolate_bar", () -> new Item((new Item.Properties()).food(ModFoodData.CHOCOLATE_BAR).stacksTo(3)));
    public static final RegistryObject<Item> COOKED_EGG = ITEMS.register("cooked_egg", () -> new Item((new Item.Properties()).food(ModFoodData.COOKED_EGG).stacksTo(1)));
    public static final RegistryObject<Item> ICECREAM = ITEMS.register("icecream", () -> new IcecreamItem((new Item.Properties()).food(ModFoodData.ICECREAM).stacksTo(3)));
    public static final RegistryObject<Item> MEAT_SANDWICH = ITEMS.register("meat_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.MEAT_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> FISH_SANDWICH = ITEMS.register("fish_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.FISH_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> EGG_SANDWICH = ITEMS.register("egg_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.EGG_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> HONEY_SANDWICH = ITEMS.register("honey_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.HONEY_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> CHOCOLATE_SANDWICH = ITEMS.register("chocolate_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.CHOCOLATE_SANDWICH).stacksTo(3)));

    public static final RegistryObject<Item> WINDOW = ITEMS.register("window", () -> new BlockItem(SwBlocks.WINDOW.get(), new Item.Properties()));
    public static final RegistryObject<Item> WINDOW_PANE = ITEMS.register("window_pane", () -> new BlockItem(SwBlocks.WINDOW_PANE.get(), new Item.Properties()));
    public static final RegistryObject<Item> GLASS_DOOR = ITEMS.register("glass_door", () -> new DoubleHighBlockItem(SwBlocks.GLASS_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> GLASS_TRAPDOOR = ITEMS.register("glass_trapdoor", () -> new BlockItem(SwBlocks.GLASS_TRAPDOOR.get(), new Item.Properties()));

    public static final RegistryObject<Item> CHERRY_LEAF_CARPET = ITEMS.register("cherry_leaf_carpet", () -> new PlaceOnWaterBlockItem(SwBlocks.CHERRY_LEAF_CARPET.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_LEAF_CARPET = ITEMS.register("jacaranda_leaf_carpet", () -> new PlaceOnWaterBlockItem(SwBlocks.JACARANDA_LEAF_CARPET.get(), new Item.Properties()));

    ///  Дерева  ///////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> YELLOW_BIRCH_LEAVES = ITEMS.register("yellow_birch_leaves", () -> new BlockItem(SwBlocks.YELLOW_BIRCH_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> FALLING_LEAVES = ITEMS.register("falling_leaves", () -> new BlockItem(SwBlocks.FALLING_LEAVES.get(), new Item.Properties()));

    public static final RegistryObject<Item> PALM_LEAVES = ITEMS.register("palm_leaves", () -> new BlockItem(SwBlocks.PALM_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> FLOWERING_OAK_LEAVES = ITEMS.register("flowering_oak_leaves", () -> new BlockItem(SwBlocks.FLOWERING_OAK_LEAVES.get(), new Item.Properties()));

    public static final RegistryObject<Item> JACARANDA_LEAVES = ITEMS.register("jacaranda_leaves", () -> new BlockItem(SwBlocks.JACARANDA_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_LOG = ITEMS.register("jacaranda_log", () -> new BlockItem(SwBlocks.JACARANDA_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_JACARANDA_LOG = ITEMS.register("stripped_jacaranda_log", () -> new BlockItem(SwBlocks.STRIPPED_JACARANDA_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_PLANKS = ITEMS.register("jacaranda_planks", () -> new BlockItem(SwBlocks.JACARANDA_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_SLAB = ITEMS.register("jacaranda_slab", () -> new BlockItem(SwBlocks.JACARANDA_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_STAIRS = ITEMS.register("jacaranda_stairs", () -> new BlockItem(SwBlocks.JACARANDA_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_FENCE = ITEMS.register("jacaranda_fence", () -> new BlockItem(SwBlocks.JACARANDA_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_GATE = ITEMS.register("jacaranda_fence_gate", () -> new BlockItem(SwBlocks.JACARANDA_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_DOOR = ITEMS.register("jacaranda_door", () -> new DoubleHighBlockItem(SwBlocks.JACARANDA_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_TRAPDOOR = ITEMS.register("jacaranda_trapdoor", () -> new BlockItem(SwBlocks.JACARANDA_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_PRESSURE_PLATE = ITEMS.register("jacaranda_pressure_plate", () -> new BlockItem(SwBlocks.JACARANDA_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_BUTTON = ITEMS.register("jacaranda_button", () -> new BlockItem(SwBlocks.JACARANDA_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_SIGN = ITEMS.register("jacaranda_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), SwBlocks.JACARANDA_SIGN.get(), SwBlocks.JACARANDA_WALL_SIGN.get()));
    public static final RegistryObject<Item> JACARANDA_HANGING_SIGN = ITEMS.register("jacaranda_hanging_sign", () -> new HangingSignItem(SwBlocks.JACARANDA_HANGING_SIGN.get(), SwBlocks.JACARANDA_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    public static final RegistryObject<Item> WILLOW_LEAVES = ITEMS.register("willow_leaves", () -> new BlockItem(SwBlocks.WILLOW_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_VINE = ITEMS.register("willow_vine", () -> new BlockItem(SwBlocks.WILLOW_VINE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_LOG = ITEMS.register("willow_log", () -> new BlockItem(SwBlocks.WILLOW_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_WILLOW_LOG = ITEMS.register("stripped_willow_log", () -> new BlockItem(SwBlocks.STRIPPED_WILLOW_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_PLANKS = ITEMS.register("willow_planks", () -> new BlockItem(SwBlocks.WILLOW_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_SLAB = ITEMS.register("willow_slab", () -> new BlockItem(SwBlocks.WILLOW_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_STAIRS = ITEMS.register("willow_stairs", () -> new BlockItem(SwBlocks.WILLOW_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_FENCE = ITEMS.register("willow_fence", () -> new BlockItem(SwBlocks.WILLOW_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_GATE = ITEMS.register("willow_fence_gate", () -> new BlockItem(SwBlocks.WILLOW_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_DOOR = ITEMS.register("willow_door", () -> new DoubleHighBlockItem(SwBlocks.WILLOW_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_TRAPDOOR = ITEMS.register("willow_trapdoor", () -> new BlockItem(SwBlocks.WILLOW_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_PRESSURE_PLATE = ITEMS.register("willow_pressure_plate", () -> new BlockItem(SwBlocks.WILLOW_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_BUTTON = ITEMS.register("willow_button", () -> new BlockItem(SwBlocks.WILLOW_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_SIGN = ITEMS.register("willow_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), SwBlocks.WILLOW_SIGN.get(), SwBlocks.WILLOW_WALL_SIGN.get()));
    public static final RegistryObject<Item> WILLOW_HANGING_SIGN = ITEMS.register("willow_hanging_sign", () -> new HangingSignItem(SwBlocks.WILLOW_HANGING_SIGN.get(), SwBlocks.WILLOW_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    public static final RegistryObject<Item> MAPLE_LEAVES = ITEMS.register("maple_leaves", () -> new BlockItem(SwBlocks.MAPLE_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_LOG = ITEMS.register("maple_log", () -> new BlockItem(SwBlocks.MAPLE_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_MAPLE_LOG = ITEMS.register("stripped_maple_log", () -> new BlockItem(SwBlocks.STRIPPED_MAPLE_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_PLANKS = ITEMS.register("maple_planks", () -> new BlockItem(SwBlocks.MAPLE_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_SLAB = ITEMS.register("maple_slab", () -> new BlockItem(SwBlocks.MAPLE_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_STAIRS = ITEMS.register("maple_stairs", () -> new BlockItem(SwBlocks.MAPLE_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_FENCE = ITEMS.register("maple_fence", () -> new BlockItem(SwBlocks.MAPLE_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_GATE = ITEMS.register("maple_fence_gate", () -> new BlockItem(SwBlocks.MAPLE_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_DOOR = ITEMS.register("maple_door", () -> new DoubleHighBlockItem(SwBlocks.MAPLE_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_TRAPDOOR = ITEMS.register("maple_trapdoor", () -> new BlockItem(SwBlocks.MAPLE_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_PRESSURE_PLATE = ITEMS.register("maple_pressure_plate", () -> new BlockItem(SwBlocks.MAPLE_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_BUTTON = ITEMS.register("maple_button", () -> new BlockItem(SwBlocks.MAPLE_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAPLE_SIGN = ITEMS.register("maple_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), SwBlocks.MAPLE_SIGN.get(), SwBlocks.MAPLE_WALL_SIGN.get()));
    public static final RegistryObject<Item> MAPLE_HANGING_SIGN = ITEMS.register("maple_hanging_sign", () -> new HangingSignItem(SwBlocks.MAPLE_HANGING_SIGN.get(), SwBlocks.MAPLE_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    public static final RegistryObject<Item> FARLANDS_LOG = ITEMS.register("farlands_log", () -> new BlockItem(SwBlocks.FARLANDS_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_FARLANDS_LOG = ITEMS.register("stripped_farlands_log", () -> new BlockItem(SwBlocks.STRIPPED_FARLANDS_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_PLANKS = ITEMS.register("farlands_planks", () -> new BlockItem(SwBlocks.FARLANDS_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_SLAB = ITEMS.register("farlands_slab", () -> new BlockItem(SwBlocks.FARLANDS_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_STAIRS = ITEMS.register("farlands_stairs", () -> new BlockItem(SwBlocks.FARLANDS_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_FENCE = ITEMS.register("farlands_fence", () -> new BlockItem(SwBlocks.FARLANDS_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_GATE = ITEMS.register("farlands_fence_gate", () -> new BlockItem(SwBlocks.FARLANDS_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_DOOR = ITEMS.register("farlands_door", () -> new DoubleHighBlockItem(SwBlocks.FARLANDS_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_TRAPDOOR = ITEMS.register("farlands_trapdoor", () -> new BlockItem(SwBlocks.FARLANDS_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_PRESSURE_PLATE = ITEMS.register("farlands_pressure_plate", () -> new BlockItem(SwBlocks.FARLANDS_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_BUTTON = ITEMS.register("farlands_button", () -> new BlockItem(SwBlocks.FARLANDS_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_SIGN = ITEMS.register("farlands_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), SwBlocks.FARLANDS_SIGN.get(), SwBlocks.FARLANDS_WALL_SIGN.get()));
    public static final RegistryObject<Item> FARLANDS_HANGING_SIGN = ITEMS.register("farlands_hanging_sign", () -> new HangingSignItem(SwBlocks.FARLANDS_HANGING_SIGN.get(), SwBlocks.FARLANDS_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    ///  Саджанці  /////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> FLOWERING_OAK_SAPLING = registerBlock("flowering_oak_sapling", SwBlocks.FLOWERING_OAK_SAPLING);
    public static final RegistryObject<Item> JACARANDA_SAPLING = registerBlock("jacaranda_sapling", SwBlocks.JACARANDA_SAPLING);
    public static final RegistryObject<Item> WILLOW_SAPLING = registerBlock("willow_sapling", SwBlocks.WILLOW_SAPLING);
    public static final RegistryObject<Item> MAPLE_SAPLING = registerBlock("maple_sapling", SwBlocks.MAPLE_SAPLING);
    public static final RegistryObject<Item> PALM_SAPLING = registerBlock("palm_sapling", SwBlocks.PALM_SAPLING);

    public static final RegistryObject<Item> LAPIS_BRICKS = registerBlock("lapis_bricks", SwBlocks.LAPIS_BRICKS);
    public static final RegistryObject<Item> LAPIS_BRICKS_STAIRS = registerBlock("lapis_bricks_stairs", SwBlocks.LAPIS_BRICKS_STAIRS);
    public static final RegistryObject<Item> LAPIS_BRICKS_SLAB = registerBlock("lapis_bricks_slab", SwBlocks.LAPIS_BRICKS_SLAB);
    public static final RegistryObject<Item> LAPIS_BRICKS_WALL = registerBlock("lapis_bricks_wall", SwBlocks.LAPIS_BRICKS_WALL);

    public static final RegistryObject<Item> STONE_BRICK_LAMP = registerBlock("stone_brick_lamp", SwBlocks.STONE_BRICK_LAMP);

    public static final RegistryObject<Item> BLACK_STOOL = registerBlock("black_stool", SwBlocks.BLACK_STOOL);
    public static final RegistryObject<Item> BLUE_STOOL = registerBlock("blue_stool", SwBlocks.BLUE_STOOL);
    public static final RegistryObject<Item> BROWN_STOOL = registerBlock("brown_stool", SwBlocks.BROWN_STOOL);
    public static final RegistryObject<Item> CYAN_STOOL = registerBlock("cyan_stool", SwBlocks.CYAN_STOOL);
    public static final RegistryObject<Item> GRAY_STOOL = registerBlock("gray_stool", SwBlocks.GRAY_STOOL);
    public static final RegistryObject<Item> GREEN_STOOL = registerBlock("green_stool", SwBlocks.GREEN_STOOL);
    public static final RegistryObject<Item> LIGHT_BLUE_STOOL = registerBlock("light_blue_stool", SwBlocks.LIGHT_BLUE_STOOL);
    public static final RegistryObject<Item> LIGHT_GRAY_STOOL = registerBlock("light_gray_stool", SwBlocks.LIGHT_GRAY_STOOL);
    public static final RegistryObject<Item> LIME_STOOL = registerBlock("lime_stool", SwBlocks.LIME_STOOL);
    public static final RegistryObject<Item> MAGENTA_STOOL = registerBlock("magenta_stool", SwBlocks.MAGENTA_STOOL);
    public static final RegistryObject<Item> ORANGE_STOOL = registerBlock("orange_stool", SwBlocks.ORANGE_STOOL);
    public static final RegistryObject<Item> PINK_STOOL = registerBlock("pink_stool", SwBlocks.PINK_STOOL);
    public static final RegistryObject<Item> PURPLE_STOOL = registerBlock("purple_stool", SwBlocks.PURPLE_STOOL);
    public static final RegistryObject<Item> RED_STOOL = registerBlock("red_stool", SwBlocks.RED_STOOL);
    public static final RegistryObject<Item> WHITE_STOOL = registerBlock("white_stool", SwBlocks.WHITE_STOOL);
    public static final RegistryObject<Item> YELLOW_STOOL = registerBlock("yellow_stool", SwBlocks.YELLOW_STOOL);

    ///  Наплічники  ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> GRIZZLY_BACKPACK = ITEMS.register("grizzly_backpack", () -> new DyeableBackpackItem(new Item.Properties().stacksTo(1), ModMenuType.BACKPACK_1X9, 1, 9));
    public static final RegistryObject<Item> IRON_BACKPACK = ITEMS.register("iron_backpack", () -> new BackpackItem(new Item.Properties().stacksTo(1), ModMenuType.BACKPACK_2X9, 2, 9));
    public static final RegistryObject<Item> GOLDEN_BACKPACK = ITEMS.register("golden_backpack", () -> new BackpackItem(new Item.Properties().stacksTo(1), ModMenuType.BACKPACK_3X9, 3, 9));
    public static final RegistryObject<Item> DIAMOND_BACKPACK = ITEMS.register("diamond_backpack", () -> new BackpackItem(new Item.Properties().stacksTo(1), ModMenuType.BACKPACK_5X9, 5, 9));
    public static final RegistryObject<Item> NETHER_BACKPACK = ITEMS.register("nether_backpack", () -> new BackpackItem(new Item.Properties().stacksTo(1), ModMenuType.BACKPACK_6X11, 6, 11));
    public static final RegistryObject<Item> ENDLESS_BACKPACK = ITEMS.register("endless_backpack", () -> new BackpackItem(new Item.Properties().stacksTo(1), ModMenuType.BACKPACK_6X15, 6, 15));

    /// Яйця спавну  ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> GRIZZLY_BEAR_SPAWN_EGG = ITEMS.register("grizzly_bear_spawn_egg", () -> new ForgeSpawnEggItem(ModEntityType.GRIZZLY_BEAR, FastColor.ARGB32.color(255, 126, 103, 75), FastColor.ARGB32.color(255, 83, 66, 44), new Item.Properties()));
    public static final RegistryObject<Item> PANDA_BEAR_SPAWN_EGG = ITEMS.register("panda_bear_spawn_egg", () -> new ForgeSpawnEggItem(ModEntityType.PANDA_BEAR, 15198183, 1776418, new Item.Properties()));
    public static final RegistryObject<Item> DUCK_SPAWN_EGG = ITEMS.register("duck_spawn_egg", () -> new ForgeSpawnEggItem(ModEntityType.DUCK, FastColor.ARGB32.color(255, 111, 97, 69), FastColor.ARGB32.color(255, 45, 57, 8), new Item.Properties()));
    public static final RegistryObject<Item> GIANT_SPAWN_EGG = ITEMS.register("giant_spawn_egg", () -> new ForgeSpawnEggItem(() -> EntityType.GIANT, 44975, 7969893, new Item.Properties()));

    ///  Шапочки  //////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Item> VILLAGER_HAT = ITEMS.register("villager_hat", () -> new HatItem(new Item.Properties().stacksTo(1)));

    ///  Блоки для компостера  /////////////////////////////////////////////////////////////////////////////////////////
    public static void registerCompostables() {
        CompostablesAccessor.add(0.65F, ModItems.CARVED_MELON.get());
        CompostablesAccessor.add(0.65F, ModItems.TRUE_MELON.get());
        CompostablesAccessor.add(0.65F, ModItems.CARVED_TRUE_MELON.get());
        CompostablesAccessor.add(0.3F, ModItems.TRUE_MELON_SEEDS.get());
        CompostablesAccessor.add(0.5F, ModItems.REED.get());
        CompostablesAccessor.add(0.5F, ModItems.WATER_GRASS.get());
        CompostablesAccessor.add(0.3F, ModItems.YELLOW_BIRCH_LEAVES.get());
        CompostablesAccessor.add(0.3F, ModItems.FALLING_LEAVES.get());
        CompostablesAccessor.add(0.3F, ModItems.FLOWERING_OAK_LEAVES.get());
        CompostablesAccessor.add(0.3F, ModItems.JACARANDA_LEAVES.get());
        CompostablesAccessor.add(0.3F, ModItems.WILLOW_LEAVES.get());
        CompostablesAccessor.add(0.5F, ModItems.WILLOW_VINE.get());
        CompostablesAccessor.add(0.3F, ModItems.MAPLE_LEAVES.get());
        CompostablesAccessor.add(0.3F, ModItems.PALM_LEAVES.get());
        CompostablesAccessor.add(0.3F, ModItems.ALPHA_LEAVES.get());
        CompostablesAccessor.add(0.2F, ModItems.CHERRY_LEAF_CARPET.get());
        CompostablesAccessor.add(0.2F, ModItems.JACARANDA_LEAF_CARPET.get());

        CompostablesAccessor.add(0.3F, ModItems.ALPHA_SAPLING.get());
        CompostablesAccessor.add(0.3F, ModItems.FLOWERING_OAK_SAPLING.get());
        CompostablesAccessor.add(0.3F, ModItems.JACARANDA_SAPLING.get());
        CompostablesAccessor.add(0.3F, ModItems.WILLOW_SAPLING.get());
        CompostablesAccessor.add(0.3F, ModItems.MAPLE_SAPLING.get());
        CompostablesAccessor.add(0.3F, ModItems.PALM_SAPLING.get());
    }

    public static final Rarity RED_RARITY = Rarity.create("red", ChatFormatting.RED);
    public static final RegistryObject<MagicStick> MAGIC_STICK = ITEMS.register("magic_stick", () -> new MagicStick(new Item.Properties().rarity(RED_RARITY)));

    private static RegistryObject<Item> registerBlock(String name, RegistryObject<Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
}