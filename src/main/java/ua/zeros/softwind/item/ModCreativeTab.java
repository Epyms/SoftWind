package ua.zeros.softwind.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.enchantments.ModEnchantments;
import ua.zeros.softwind.registries.ProfessionVisualsType;

@SuppressWarnings("unused")
public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoftWind.MODID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MODE_TABS.register(SoftWind.MODID, () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(ModItems.CARVED_TRUE_MELON.get()::getDefaultInstance)
            .title(Component.translatable("tab." + SoftWind.MODID + ".main"))
            .displayItems((parameters, output) -> addToModCreativeTab(output)).build());

    private static void addToModCreativeTab(CreativeModeTab.Output output) {

        output.accept(ModItems.SULFUR.get());
        output.accept(ModItems.POTENT_SULFUR.get());
        output.accept(ModItems.PEDESTAL.get());
        output.accept(ModItems.ENDERMAN_HEAD.get());
        output.accept(ModItems.CLOTH_BLOCK.get());
//        output.accept(ModItems.MARIO_BRICKS.get());
//        output.accept(ModItems.MARIO_BRICKS_STAIRS.get());
        output.accept(ModItems.LEAF_LITTER.get());
        output.accept(ModItems.BIG_DANDELION.get());
        output.accept(ModItems.STAR_FUEL.get());
        output.accept(ModItems.FEATHER_BLOCK.get());
        output.accept(ModItems.GOLDEN_BARS.get());
        output.accept(ModItems.GLASS_ITEM_FRAME.get());
        output.accept(ModItems.GLOW_GLASS_ITEM_FRAME.get());
        output.accept(ModItems.ENDER_EYE_JAR.get());
        output.accept(ModItems.BUBBLE_GUN.get());

        output.accept(ModItems.DETONATOR.get());
        output.accept(ModItems.REMOTE_DYNAMITE.get());
        output.accept(ModItems.DYNAMITE.get());

        output.accept(ModItems.ENDER_LENS.get());
        output.accept(ModItems.CAGE_BOX.get());
        output.accept(ModItems.FAN_BLOCK.get());
        output.accept(ModItems.OBSIDIAN_PRESSURE_PLATE.get());

        output.accept(ModItems.ANDESITE_ORE.get());
        output.accept(ModItems.DIORITE_ORE.get());
        output.accept(ModItems.GRANITE_ORE.get());

        output.accept(ModItems.STONE_BRICK_LAMP.get());

        output.accept(ModItems.BEAR_HIDE.get());
        output.accept(ModItems.CLOTH.get());
        output.accept(ModItems.DUCK_EGG.get());
        output.accept(ModItems.SLIME_BUCKET.get());
        output.accept(ModItems.CARVED_MELON.get());
        output.accept(ModItems.JACK_MELON_LANTERN.get());
        output.accept(ModItems.TRUE_MELON.get());
        output.accept(ModItems.CARVED_TRUE_MELON.get());
        output.accept(ModItems.JACK_TRUE_MELON_LANTERN.get());

        output.accept(ModItems.SWEET_BERRY_BUSH.get());

        output.accept(ModItems.TRUE_MELON_SEEDS.get());

        output.accept(ModItems.ROUGH_BED.get());

        output.accept(ModItems.WATER_GRASS.get());
        output.accept(ModItems.REED.get());

        output.accept(ModItems.BOWL_OF_GLASS.get());
        output.accept(ModItems.CHOCOLATE_BAR.get());
        output.accept(ModItems.COOKED_EGG.get());
        output.accept(ModItems.ICECREAM.get());
        output.accept(ModItems.MEAT_SANDWICH.get());
        output.accept(ModItems.FISH_SANDWICH.get());
        output.accept(ModItems.EGG_SANDWICH.get());
        output.accept(ModItems.HONEY_SANDWICH.get());
        output.accept(ModItems.CHOCOLATE_SANDWICH.get());

        output.accept(ModItems.WOOLF_ARMOR_LEATHER.get());
        output.accept(ModItems.WOOLF_ARMOR_TURTLE.get());
        output.accept(ModItems.WOOLF_ARMOR_RUBY.get());

        output.accept(ModItems.WINDOW.get());
        output.accept(ModItems.WINDOW_PANE.get());
        output.accept(ModItems.GLASS_DOOR.get());
        output.accept(ModItems.GLASS_TRAPDOOR.get());

        output.accept(ModItems.CHERRY_LEAF_CARPET.get());
        output.accept(ModItems.JACARANDA_LEAF_CARPET.get());

        ///  Дерева  ///////////////////////////////////////////////////////////////////////////////////////////////////
        output.accept(ModItems.YELLOW_BIRCH_LEAVES.get());
        output.accept(ModItems.FALLING_LEAVES.get());

        output.accept(ModItems.PALM_LEAVES.get());
        output.accept(ModItems.PALM_SAPLING.get());

        output.accept(ModItems.JACARANDA_LEAVES.get());
        output.accept(ModItems.JACARANDA_LOG.get());
        output.accept(ModItems.STRIPPED_JACARANDA_LOG.get());
        output.accept(ModItems.JACARANDA_PLANKS.get());
        output.accept(ModItems.JACARANDA_SLAB.get());
        output.accept(ModItems.JACARANDA_STAIRS.get());
        output.accept(ModItems.JACARANDA_FENCE.get());
        output.accept(ModItems.JACARANDA_GATE.get());
        output.accept(ModItems.JACARANDA_DOOR.get());
        output.accept(ModItems.JACARANDA_TRAPDOOR.get());
        output.accept(ModItems.JACARANDA_PRESSURE_PLATE.get());
        output.accept(ModItems.JACARANDA_BUTTON.get());
        output.accept(ModItems.JACARANDA_SIGN.get());
        output.accept(ModItems.JACARANDA_HANGING_SIGN.get());
        output.accept(ModItems.JACARANDA_SAPLING.get());

        output.accept(ModItems.WILLOW_LEAVES.get());
        output.accept(ModItems.WILLOW_VINE.get());
        output.accept(ModItems.WILLOW_LOG.get());
        output.accept(ModItems.STRIPPED_WILLOW_LOG.get());
        output.accept(ModItems.WILLOW_PLANKS.get());
        output.accept(ModItems.WILLOW_SLAB.get());
        output.accept(ModItems.WILLOW_STAIRS.get());
        output.accept(ModItems.WILLOW_FENCE.get());
        output.accept(ModItems.WILLOW_GATE.get());
        output.accept(ModItems.WILLOW_DOOR.get());
        output.accept(ModItems.WILLOW_TRAPDOOR.get());
        output.accept(ModItems.WILLOW_PRESSURE_PLATE.get());
        output.accept(ModItems.WILLOW_BUTTON.get());
        output.accept(ModItems.WILLOW_SIGN.get());
        output.accept(ModItems.WILLOW_HANGING_SIGN.get());
        output.accept(ModItems.WILLOW_SAPLING.get());

        output.accept(ModItems.MAPLE_LEAVES.get());
        output.accept(ModItems.MAPLE_LOG.get());
        output.accept(ModItems.STRIPPED_MAPLE_LOG.get());
        output.accept(ModItems.MAPLE_PLANKS.get());
        output.accept(ModItems.MAPLE_SLAB.get());
        output.accept(ModItems.MAPLE_STAIRS.get());
        output.accept(ModItems.MAPLE_FENCE.get());
        output.accept(ModItems.MAPLE_GATE.get());
        output.accept(ModItems.MAPLE_DOOR.get());
        output.accept(ModItems.MAPLE_TRAPDOOR.get());
        output.accept(ModItems.MAPLE_PRESSURE_PLATE.get());
        output.accept(ModItems.MAPLE_BUTTON.get());
        output.accept(ModItems.MAPLE_SIGN.get());
        output.accept(ModItems.MAPLE_HANGING_SIGN.get());
        output.accept(ModItems.MAPLE_SAPLING.get());

        output.accept(ModItems.FARLANDS_LOG.get());
        output.accept(ModItems.STRIPPED_FARLANDS_LOG.get());
        output.accept(ModItems.FARLANDS_PLANKS.get());
        output.accept(ModItems.FARLANDS_SLAB.get());
        output.accept(ModItems.FARLANDS_STAIRS.get());
        output.accept(ModItems.FARLANDS_FENCE.get());
        output.accept(ModItems.FARLANDS_GATE.get());
        output.accept(ModItems.FARLANDS_DOOR.get());
        output.accept(ModItems.FARLANDS_TRAPDOOR.get());
        output.accept(ModItems.FARLANDS_PRESSURE_PLATE.get());
        output.accept(ModItems.FARLANDS_BUTTON.get());
        output.accept(ModItems.FARLANDS_SIGN.get());
        output.accept(ModItems.FARLANDS_HANGING_SIGN.get());

        output.accept(ModItems.FLOWERING_OAK_LEAVES.get());
        output.accept(ModItems.FLOWERING_OAK_SAPLING.get());

        output.accept(ModItems.ALPHA_GRASS_BLOCK.get());
        output.accept(ModItems.ALPHA_SAPLING.get());
        output.accept(ModItems.ALPHA_LEAVES.get());

        output.accept(ModItems.LAPIS_BRICKS.get());
        output.accept(ModItems.LAPIS_BRICKS_STAIRS.get());
        output.accept(ModItems.LAPIS_BRICKS_SLAB.get());
        output.accept(ModItems.LAPIS_BRICKS_WALL.get());

        output.accept(ModItems.BLACK_STOOL.get());
        output.accept(ModItems.BLUE_STOOL.get());
        output.accept(ModItems.BROWN_STOOL.get());
        output.accept(ModItems.CYAN_STOOL.get());
        output.accept(ModItems.GRAY_STOOL.get());
        output.accept(ModItems.GREEN_STOOL.get());
        output.accept(ModItems.LIGHT_BLUE_STOOL.get());
        output.accept(ModItems.LIGHT_GRAY_STOOL.get());
        output.accept(ModItems.LIME_STOOL.get());
        output.accept(ModItems.MAGENTA_STOOL.get());
        output.accept(ModItems.ORANGE_STOOL.get());
        output.accept(ModItems.PINK_STOOL.get());
        output.accept(ModItems.PURPLE_STOOL.get());
        output.accept(ModItems.RED_STOOL.get());
        output.accept(ModItems.WHITE_STOOL.get());
        output.accept(ModItems.YELLOW_STOOL.get());

        // Наплічники
        output.accept(ModItems.GRIZZLY_BACKPACK.get());
        output.accept(ModItems.IRON_BACKPACK.get());
        output.accept(ModItems.GOLDEN_BACKPACK.get());
        output.accept(ModItems.DIAMOND_BACKPACK.get());
        output.accept(ModItems.NETHER_BACKPACK.get());
        output.accept(ModItems.ENDLESS_BACKPACK.get());

        // Яйця спавна
        output.accept(ModItems.GRIZZLY_BEAR_SPAWN_EGG.get());
        output.accept(ModItems.PANDA_BEAR_SPAWN_EGG.get());
        output.accept(ModItems.DUCK_SPAWN_EGG.get());
        output.accept(ModItems.GIANT_SPAWN_EGG.get());

        addEnchantedBooks(output);
        addVillagerHats(output);

        output.accept(getMagickStick());
        output.accept(Items.DEBUG_STICK);
    }

    // просто щоб всі книги зачарування, що додаються модом також були в вкладці креативу мода
    private static void addEnchantedBooks(CreativeModeTab.Output output) {
        for (RegistryObject<Enchantment> entry : ModEnchantments.ENCHANTMENTS.getEntries()) {
            Enchantment enchantment = entry.get();
            for (int l = 1; l <= enchantment.getMaxLevel(); l++) {
                ItemStack itemStack = Items.ENCHANTED_BOOK.getDefaultInstance();
                EnchantedBookItem.addEnchantment(itemStack, new EnchantmentInstance(enchantment, l));
                output.accept(itemStack);
            }
        }
    }

    private static void addVillagerHats(CreativeModeTab.Output output) {
        ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getEntries().forEach(entry -> {
           ProfessionVisualsType visualsType = entry.getValue();
           if (visualsType.haveHat) output.accept(HatItem.getHatStack(visualsType));
        });
    }

    private static ItemStack getMagickStick() {
        ItemStack stack = new ItemStack(ModItems.MAGIC_STICK.get());
        stack.enchant(Enchantments.BLOCK_EFFICIENCY, 5);
        stack.enchant(Enchantments.SMITE, 5);
        stack.enchant(Enchantments.MOB_LOOTING, 3);
        stack.enchant(Enchantments.BLOCK_FORTUNE, 3);
        stack.enchant(Enchantments.KNOCKBACK, 1);

        String[] lore = {
                "",
                "ПКМ по мобу відображає його поточні цілі (goal)",
                "ПКМ по рослині миттєво вирощує її",
        };

        ListTag loreList = new ListTag();
        for (String line : lore) {
            loreList.add(net.minecraft.nbt.StringTag.valueOf(Component.Serializer.toJson(Component.literal(line))));
        }

        CompoundTag nbt = stack.getOrCreateTag();
        CompoundTag display = nbt.getCompound("display");
        display.put("Lore", loreList);
        nbt.put("display", display);

        return stack;
    }
}
