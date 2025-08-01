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

    public static final Rarity RED_RARITY = Rarity.create("red", ChatFormatting.RED);
    public static final RegistryObject<MagicStick> MAGIC_STICK = ITEMS.register("magic_stick", () -> new MagicStick(new Item.Properties().rarity(RED_RARITY)));
}