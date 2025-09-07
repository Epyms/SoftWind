package ua.zeros.softwind.item;

import net.minecraft.ChatFormatting;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.server.ModFoodData;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SoftWind.MODID);

    public static final RegistryObject<Item> BEER_HIDE = ITEMS.register("beer_hide", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOTH = ITEMS.register("cloth", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ANDESITE_ORE = ITEMS.register("andesite_ore", () -> new BlockItem(ModBlocks.ANDESITE_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> DIORITE_ORE = ITEMS.register("diorite_ore", () -> new BlockItem(ModBlocks.DIORITE_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> GRANITE_ORE = ITEMS.register("granite_ore", () -> new BlockItem(ModBlocks.GRANITE_ORE.get(), new Item.Properties()));

    public static final RegistryObject<Item> CLOTH_BLOCK = ITEMS.register("cloth_block", () -> new BlockItem(ModBlocks.CLOTH.get(), new Item.Properties()));
    public static final RegistryObject<Item> CARVED_MELON = ITEMS.register("carved_melon", () -> new BlockItem(ModBlocks.CARVED_MELON.get(), new Item.Properties()));
    public static final RegistryObject<Item> SWEET_BERRY_BUSH = ITEMS.register("sweet_berry_bush_stem", () -> new BlockItem(ModBlocks.SWEET_BERRY_BUSH.get(), new Item.Properties()));

    public static final RegistryObject<Item> TRUE_MELON = ITEMS.register("true_melon", () -> new BlockItem(ModBlocks.TRUE_MELON.get(), new Item.Properties()));
    public static final RegistryObject<Item> CARVED_TRUE_MELON = ITEMS.register("carved_true_melon", () -> new BlockItem(ModBlocks. CARVED_TRUE_MELON.get(), new Item.Properties()));

    public static final RegistryObject<Item> ROUGH_BED = ITEMS.register("rough_bed", () -> new VillagerBedItem(Blocks.RED_BED, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> TRUE_MELON_SEEDS = ITEMS.register("true_melon_seeds", () -> new ItemNameBlockItem(ModBlocks.TRUE_MELON_STEM.get(), new Item.Properties()));

    public static final RegistryObject<Item> REED = ITEMS.register("reed", () -> new DoubleHighBlockItem(ModBlocks.REED.get(), new Item.Properties()));

    public static final RegistryObject<Item> ENDER_LENS = ITEMS.register("ender_lens", () -> new BlockItem(ModBlocks.ENDER_LENS.get(), new Item.Properties()));

    public static final RegistryObject<Item> WOOLF_ARMOR_LEATHER = ITEMS.register("wolf_armor_leather", () -> new DyeableWolfArmorItem(7, "leather", new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WOOLF_ARMOR_IRON = ITEMS.register("wolf_armor_iron", () -> new WolfArmorItem(15, "iron", new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WOOLF_ARMOR_GOLDEN = ITEMS.register("wolf_armor_golden", () -> new WolfArmorItem(11, "golden", new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WOOLF_ARMOR_DIAMONDS = ITEMS.register("wolf_armor_diamonds", () -> new WolfArmorItem(20, "diamonds", new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WOOLF_ARMOR_RUBY = ITEMS.register("wolf_armor_ruby", () -> new WolfArmorItem(20, "ruby", new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BOWL_OF_GLASS = ITEMS.register("bowl_of_glass", () -> new BowlFoodItem((new Item.Properties()).food(ModFoodData.BOWL_OF_GLASS).stacksTo(1)));
    public static final RegistryObject<Item> CHOCOLATE_BAR = ITEMS.register("chocolate_bar", () -> new Item((new Item.Properties()).food(ModFoodData.CHOCOLATE_BAR).stacksTo(3)));
    public static final RegistryObject<Item> COOKED_EGG = ITEMS.register("cooked_egg", () -> new Item((new Item.Properties()).food(ModFoodData.COOKED_EGG).stacksTo(1)));
    public static final RegistryObject<Item> ICECREAM = ITEMS.register("icecream", () -> new Item((new Item.Properties()).food(ModFoodData.ICECREAM).stacksTo(3)));
    public static final RegistryObject<Item> MEAT_SANDWICH = ITEMS.register("meat_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.MEAT_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> FISH_SANDWICH = ITEMS.register("fish_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.FISH_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> EGG_SANDWICH = ITEMS.register("egg_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.EGG_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> HONEY_SANDWICH = ITEMS.register("honey_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.HONEY_SANDWICH).stacksTo(3)));
    public static final RegistryObject<Item> CHOCOLATE_SANDWICH = ITEMS.register("chocolate_sandwich", () -> new Item((new Item.Properties()).food(ModFoodData.CHOCOLATE_SANDWICH).stacksTo(3)));

    public static final RegistryObject<Item> WINDOW = ITEMS.register("window", () -> new BlockItem(ModBlocks.WINDOW.get(), new Item.Properties()));
    public static final RegistryObject<Item> WINDOW_PANE = ITEMS.register("window_pane", () -> new BlockItem(ModBlocks.WINDOW_PANE.get(), new Item.Properties()));
    public static final RegistryObject<Item> GLASS_DOOR = ITEMS.register("glass_door", () -> new DoubleHighBlockItem(ModBlocks.GLASS_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> GLASS_TRAPDOOR = ITEMS.register("glass_trapdoor", () -> new BlockItem(ModBlocks.GLASS_TRAPDOOR.get(), new Item.Properties()));


    public static final RegistryObject<Item> JACARANDA_LEAVES = ITEMS.register("jacaranda_leaves", () -> new BlockItem(ModBlocks.JACARANDA_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_LOG = ITEMS.register("jacaranda_log", () -> new BlockItem(ModBlocks.JACARANDA_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_JACARANDA_LOG = ITEMS.register("stripped_jacaranda_log", () -> new BlockItem(ModBlocks.STRIPPED_JACARANDA_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_PLANKS = ITEMS.register("jacaranda_planks", () -> new BlockItem(ModBlocks.JACARANDA_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_SLAB = ITEMS.register("jacaranda_slab", () -> new BlockItem(ModBlocks.JACARANDA_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_STAIRS = ITEMS.register("jacaranda_stairs", () -> new BlockItem(ModBlocks.JACARANDA_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_FENCE = ITEMS.register("jacaranda_fence", () -> new BlockItem(ModBlocks.JACARANDA_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_GATE = ITEMS.register("jacaranda_fence_gate", () -> new BlockItem(ModBlocks.JACARANDA_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_DOOR = ITEMS.register("jacaranda_door", () -> new DoubleHighBlockItem(ModBlocks.JACARANDA_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_TRAPDOOR = ITEMS.register("jacaranda_trapdoor", () -> new BlockItem(ModBlocks.JACARANDA_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_PRESSURE_PLATE = ITEMS.register("jacaranda_pressure_plate", () -> new BlockItem(ModBlocks.JACARANDA_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_BUTTON = ITEMS.register("jacaranda_button", () -> new BlockItem(ModBlocks.JACARANDA_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> JACARANDA_SIGN = ITEMS.register("jacaranda_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), ModBlocks.JACARANDA_SIGN.get(), ModBlocks.JACARANDA_WALL_SIGN.get()));
    public static final RegistryObject<Item> JACARANDA_HANGING_SIGN = ITEMS.register("jacaranda_hanging_sign", () -> new HangingSignItem(ModBlocks.JACARANDA_HANGING_SIGN.get(), ModBlocks.JACARANDA_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    public static final RegistryObject<Item> WILLOW_LEAVES = ITEMS.register("willow_leaves", () -> new BlockItem(ModBlocks.WILLOW_LEAVES.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_VINE = ITEMS.register("willow_vine", () -> new BlockItem(ModBlocks.WILLOW_VINE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_LOG = ITEMS.register("willow_log", () -> new BlockItem(ModBlocks.WILLOW_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_WILLOW_LOG = ITEMS.register("stripped_willow_log", () -> new BlockItem(ModBlocks.STRIPPED_WILLOW_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_PLANKS = ITEMS.register("willow_planks", () -> new BlockItem(ModBlocks.WILLOW_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_SLAB = ITEMS.register("willow_slab", () -> new BlockItem(ModBlocks.WILLOW_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_STAIRS = ITEMS.register("willow_stairs", () -> new BlockItem(ModBlocks.WILLOW_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_FENCE = ITEMS.register("willow_fence", () -> new BlockItem(ModBlocks.WILLOW_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_GATE = ITEMS.register("willow_fence_gate", () -> new BlockItem(ModBlocks.WILLOW_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_DOOR = ITEMS.register("willow_door", () -> new DoubleHighBlockItem(ModBlocks.WILLOW_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_TRAPDOOR = ITEMS.register("willow_trapdoor", () -> new BlockItem(ModBlocks.WILLOW_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_PRESSURE_PLATE = ITEMS.register("willow_pressure_plate", () -> new BlockItem(ModBlocks.WILLOW_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_BUTTON = ITEMS.register("willow_button", () -> new BlockItem(ModBlocks.WILLOW_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> WILLOW_SIGN = ITEMS.register("willow_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), ModBlocks.WILLOW_SIGN.get(), ModBlocks.WILLOW_WALL_SIGN.get()));
    public static final RegistryObject<Item> WILLOW_HANGING_SIGN = ITEMS.register("willow_hanging_sign", () -> new HangingSignItem(ModBlocks.WILLOW_HANGING_SIGN.get(), ModBlocks.WILLOW_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    public static final RegistryObject<Item> FARLANDS_LOG = ITEMS.register("farlands_log", () -> new BlockItem(ModBlocks.FARLANDS_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> STRIPPED_FARLANDS_LOG = ITEMS.register("stripped_farlands_log", () -> new BlockItem(ModBlocks.STRIPPED_FARLANDS_LOG.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_PLANKS = ITEMS.register("farlands_planks", () -> new BlockItem(ModBlocks.FARLANDS_PLANKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_SLAB = ITEMS.register("farlands_slab", () -> new BlockItem(ModBlocks.FARLANDS_SLAB.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_STAIRS = ITEMS.register("farlands_stairs", () -> new BlockItem(ModBlocks.FARLANDS_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_FENCE = ITEMS.register("farlands_fence", () -> new BlockItem(ModBlocks.FARLANDS_FENCE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_GATE = ITEMS.register("farlands_fence_gate", () -> new BlockItem(ModBlocks.FARLANDS_GATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_DOOR = ITEMS.register("farlands_door", () -> new DoubleHighBlockItem(ModBlocks.FARLANDS_DOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_TRAPDOOR = ITEMS.register("farlands_trapdoor", () -> new BlockItem(ModBlocks.FARLANDS_TRAPDOOR.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_PRESSURE_PLATE = ITEMS.register("farlands_pressure_plate", () -> new BlockItem(ModBlocks.FARLANDS_PRESSURE_PLATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_BUTTON = ITEMS.register("farlands_button", () -> new BlockItem(ModBlocks.FARLANDS_BUTTON.get(), new Item.Properties()));
    public static final RegistryObject<Item> FARLANDS_SIGN = ITEMS.register("farlands_sign", () -> new SignItem((new Item.Properties()).stacksTo(16), ModBlocks.FARLANDS_SIGN.get(), ModBlocks.FARLANDS_WALL_SIGN.get()));
    public static final RegistryObject<Item> FARLANDS_HANGING_SIGN = ITEMS.register("farlands_hanging_sign", () -> new HangingSignItem(ModBlocks.FARLANDS_HANGING_SIGN.get(), ModBlocks.FARLANDS_WALL_HANGING_SIGN.get(), (new Item.Properties()).stacksTo(16)));

    public static final Rarity RED_RARITY = Rarity.create("red", ChatFormatting.RED);
    public static final RegistryObject<MagicStick> MAGIC_STICK = ITEMS.register("magic_stick", () -> new MagicStick(new Item.Properties().rarity(RED_RARITY)));
}