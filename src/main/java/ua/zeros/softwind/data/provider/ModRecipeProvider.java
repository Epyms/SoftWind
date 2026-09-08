package ua.zeros.softwind.data.provider;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.data.custom.ShapedBackpackRecipeBuilder;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.tags.SwTags;

import java.util.List;
import java.util.function.Consumer;

@SuppressWarnings({"NullableProblems", "unused", "SameParameterValue"})
public class ModRecipeProvider extends RecipeProvider {


    public ModRecipeProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        List<Item> colors = List.of(Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE, Items.CYAN_DYE, Items.GRAY_DYE, Items.GREEN_DYE, Items.LIGHT_BLUE_DYE, Items.LIGHT_GRAY_DYE, Items.LIME_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.PINK_DYE, Items.PURPLE_DYE, Items.RED_DYE, Items.YELLOW_DYE, Items.WHITE_DYE);

        ///  Двері, зміна кількості дверей які створюються  ////////////////////////////////////////////////////////////
        this.doorRecipe(consumer, Items.OAK_PLANKS, "has_oak_planks", Items.OAK_DOOR);
        this.doorRecipe(consumer, Items.SPRUCE_PLANKS, "has_spruce_planks", Items.SPRUCE_DOOR);
        this.doorRecipe(consumer, Items.BIRCH_PLANKS, "has_birch_planks", Items.BIRCH_DOOR);
        this.doorRecipe(consumer, Items.JUNGLE_PLANKS, "has_jungle_planks", Items.JUNGLE_DOOR);
        this.doorRecipe(consumer, Items.ACACIA_PLANKS, "has_acacia_planks", Items.ACACIA_DOOR);
        this.doorRecipe(consumer, Items.DARK_OAK_PLANKS, "has_dark_oak_planks", Items.DARK_OAK_DOOR);
        this.doorRecipe(consumer, Items.MANGROVE_PLANKS, "has_mangrove_planks", Items.MANGROVE_DOOR);
        this.doorRecipe(consumer, Items.CHERRY_PLANKS, "has_cherry_planks", Items.CHERRY_DOOR);
        this.doorRecipe(consumer, Items.BAMBOO_PLANKS, "has_bamboo_planks", Items.BAMBOO_DOOR);
        this.doorRecipe(consumer, Items.CRIMSON_PLANKS, "has_crimson_planks", Items.CRIMSON_DOOR);
        this.doorRecipe(consumer, Items.WARPED_PLANKS, "has_warped_planks", Items.WARPED_DOOR);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.IRON_DOOR, 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.IRON_INGOT));
        ///  Люки, зміна кількості люків які створюються  //////////////////////////////////////////////////////////////
        this.trapdoorRecipe(consumer, Items.OAK_PLANKS, "has_oak_planks", Items.OAK_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.SPRUCE_PLANKS, "has_spruce_planks", Items.SPRUCE_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.BIRCH_PLANKS, "has_birch_planks", Items.BIRCH_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.JUNGLE_PLANKS, "has_jungle_planks", Items.JUNGLE_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.ACACIA_PLANKS, "has_acacia_planks", Items.ACACIA_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.DARK_OAK_PLANKS, "has_dark_oak_planks", Items.DARK_OAK_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.MANGROVE_PLANKS, "has_mangrove_planks", Items.MANGROVE_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.CHERRY_PLANKS, "has_cherry_planks", Items.CHERRY_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.BAMBOO_PLANKS, "has_bamboo_planks", Items.BAMBOO_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.CRIMSON_PLANKS, "has_crimson_planks", Items.CRIMSON_TRAPDOOR);
        this.trapdoorRecipe(consumer, Items.WARPED_PLANKS, "has_warped_planks", Items.WARPED_TRAPDOOR);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModItems.OBSIDIAN_PRESSURE_PLATE.get(), 1)
                .pattern("##")
                .define('#', Items.OBSIDIAN)
                .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Items.LODESTONE, 1)
                .pattern("###")
                .pattern("#I#")
                .pattern("###")
                .define('#', Items.CHISELED_STONE_BRICKS)
                .define('I', Items.NETHERITE_SCRAP)
                .unlockedBy("has_netherite_scrap", has(Items.NETHERITE_SCRAP))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.LODESTONE));

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.PEDESTAL.get(), 1)
                .pattern("###")
                .pattern(" B ")
                .pattern("###")
                .define('#', Items.COBBLESTONE_SLAB)
                .define('B', Items.COBBLESTONE)
                .unlockedBy("has_cobblestone", has(Items.COBBLESTONE_SLAB))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModItems.ENDER_EYE_JAR.get(), 1)
                .pattern("#W#")
                .pattern("#E#")
                .pattern("###")
                .define('#', Items.GLASS)
                .define('E', Items.ENDER_EYE)
                .define('W', ItemTags.PLANKS)
                .unlockedBy("has_ender_eye", has(Items.ENDER_EYE))
                .save(consumer);

        /// Булькодувка  ///////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BUBBLE_GUN.get(), 1)
                .pattern("I")
                .pattern("S")
                .define('I', Items.IRON_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_iron_ingot_eye", has(Items.IRON_INGOT))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, ModItems.BUBBLE_GUN.get(), 1)
                .requires(ModItems.BUBBLE_GUN.get())
                .requires(Items.WATER_BUCKET)
                .unlockedBy("has_water_bucket", has(Items.WATER_BUCKET))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, ModItems.BUBBLE_GUN.get(), "_from_water_bucket"));

//        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModItems.PIPE.get(), 1)
//                .pattern("#P#")
//                .pattern("#P#")
//                .pattern("#P#")
//                .define('#', Items.GOLD_INGOT)
//                .define('P', Items.GLASS_PANE)
//                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
//                .save(consumer);

        ///  Ліжка  ////////////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Items.RED_BED, 1)
                .pattern("CCW")
                .pattern("###")
                .define('C', ModItems.CLOTH.get())
                .define('W', ItemTags.WOOL)
                .define('#', ItemTags.PLANKS)
                .unlockedBy("has_cloth", has(ModItems.CLOTH.get()))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.RED_BED));

        List<Item> beds = List.of(Items.BLACK_BED, Items.BLUE_BED, Items.BROWN_BED, Items.CYAN_BED, Items.GRAY_BED, Items.GREEN_BED, Items.LIGHT_BLUE_BED, Items.LIGHT_GRAY_BED, Items.LIME_BED, Items.MAGENTA_BED, Items.ORANGE_BED, Items.PINK_BED, Items.PURPLE_BED, Items.RED_BED, Items.YELLOW_BED, Items.WHITE_BED);
        ModRecipeProvider.colorBlockWithDye(consumer, colors, beds, "bed");

        ///  Вибухівка  ////////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.TNT, 1)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.DYNAMITE.get())
                .unlockedBy("has_dynamite", has(ModItems.DYNAMITE.get()))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.TNT));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, ModItems.DYNAMITE.get(), 9)
                .requires(Items.TNT)
                .unlockedBy("has_tnt", has(Items.TNT))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModItems.REMOTE_DYNAMITE.get(), 4)
                .pattern("HEH")
                .pattern("PTP")
                .pattern("HFH")
                .define('H', Items.HONEY_BOTTLE)
                .define('P', Items.PAPER)
                .define('T', Items.TNT)
                .define('E', Items.ENDER_PEARL)
                .define('F', Items.FIRE_CHARGE)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModItems.DETONATOR.get(), 1)
                .pattern("R")
                .pattern("I")
                .pattern("E")
                .define('R', Items.REDSTONE)
                .define('I', Items.IRON_INGOT)
                .define('E', Items.ENDER_PEARL)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.BEACON, 1)
                .pattern("GGG")
                .pattern("GSG")
                .pattern("RRR")
                .define('G', Tags.Items.GLASS)
                .define('S', Items.NETHER_STAR)
                .define('R', Items.NETHERITE_INGOT)
                .unlockedBy("has_netherite", has(Items.NETHERITE_INGOT))
                .save(consumer);

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ImmutableList<Item> listSlabs = ImmutableList.of(
                Items.OAK_SLAB,
                Items.SPRUCE_SLAB,
                Items.BIRCH_SLAB,
                Items.JUNGLE_SLAB,
                Items.ACACIA_SLAB,
                Items.CHERRY_SLAB,
                Items.MANGROVE_SLAB,
//                Blocks.BAMBOO_SLAB,
                Items.BAMBOO_MOSAIC_SLAB,
                Items.STONE_SLAB,
                Items.SMOOTH_STONE_SLAB,
                Items.SANDSTONE_SLAB,
                Items.CUT_STANDSTONE_SLAB,
//                Blocks.PETRIFIED_OAK_SLAB,
                Items.COBBLESTONE_SLAB,
                Items.BRICK_SLAB,
                Items.STONE_BRICK_SLAB,
                Items.MUD_BRICK_SLAB,
                Items.NETHER_BRICK_SLAB,
//                Blocks.QUARTZ_SLAB,
                Items.RED_SANDSTONE_SLAB,
                Items.CUT_RED_SANDSTONE_SLAB,
//                Blocks.PURPUR_SLAB,

                Items.POLISHED_GRANITE_SLAB,
                Items.SMOOTH_RED_SANDSTONE_SLAB,
                Items.MOSSY_STONE_BRICK_SLAB,
                Items.POLISHED_DIORITE_SLAB,
                Items.MOSSY_COBBLESTONE_SLAB,
                Items.END_STONE_BRICK_SLAB,
                Items.SMOOTH_SANDSTONE_SLAB,
                Items.SMOOTH_QUARTZ_SLAB,
                Items.GRANITE_SLAB,
                Items.ANDESITE_SLAB,
                Items.RED_NETHER_BRICK_SLAB,
                Items.POLISHED_ANDESITE_SLAB,
                Items.DIORITE_SLAB,

                Items.CRIMSON_SLAB,
                Items.WARPED_SLAB,

                Items.BLACKSTONE_SLAB,
                Items.POLISHED_BLACKSTONE_BRICK_SLAB,
                Items.POLISHED_BLACKSTONE_SLAB,

                ModItems.JACARANDA_SLAB.get(),
                ModItems.WILLOW_SLAB.get(),
                ModItems.MAPLE_SLAB.get(),
                ModItems.FARLANDS_SLAB.get(),
                ModItems.LAPIS_BRICKS_SLAB.get()
        );

        ImmutableList<Item> listBlocks = ImmutableList.of(
                Items.OAK_PLANKS,
                Items.SPRUCE_PLANKS,
                Items.BIRCH_PLANKS,
                Items.JUNGLE_PLANKS,
                Items.ACACIA_PLANKS,
                Items.CHERRY_PLANKS,
                Items.MANGROVE_PLANKS,
//                Blocks.BAMBOO_SLAB,
                Items.BAMBOO_MOSAIC,
                Items.STONE,
                Items.SMOOTH_STONE,
                Items.SANDSTONE,
                Items.CUT_SANDSTONE,
//                Blocks.PETRIFIED_OAK_SLAB,
                Items.COBBLESTONE,
                Items.BRICKS,
                Items.STONE_BRICKS,
                Items.MUD_BRICKS,
                Items.NETHER_BRICKS,
//                Blocks.QUARTZ_SLAB,
                Items.RED_SANDSTONE,
                Items.CUT_RED_SANDSTONE,
//                Blocks.PURPUR_SLAB,

                Items.POLISHED_GRANITE,
                Items.SMOOTH_RED_SANDSTONE,
                Items.MOSSY_STONE_BRICKS,
                Items.POLISHED_DIORITE,
                Items.MOSSY_COBBLESTONE,
                Items.END_STONE_BRICKS,
                Items.SMOOTH_SANDSTONE,
                Items.SMOOTH_QUARTZ,
                Items.GRANITE,
                Items.ANDESITE,
                Items.RED_NETHER_BRICKS,
                Items.POLISHED_ANDESITE,
                Items.DIORITE,

                Items.CRIMSON_PLANKS,
                Items.WARPED_PLANKS,

                Items.BLACKSTONE,
                Items.POLISHED_BLACKSTONE_BRICKS,
                Items.POLISHED_BLACKSTONE,

                ModItems.JACARANDA_PLANKS.get(),
                ModItems.WILLOW_PLANKS.get(),
                ModItems.MAPLE_PLANKS.get(),
                ModItems.FARLANDS_PLANKS.get(),
                ModItems.LAPIS_BRICKS.get()
        );

        for (int i = 0; i < listSlabs.size(); ++i) {
            Item ingredient = listSlabs.get(i);
            Item result =  listBlocks.get(i);

            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, 1)
                    .pattern("#")
                    .pattern("#")
                    .define('#', ingredient)
                    .unlockedBy("has_slab_" + BuiltInRegistries.ITEM.getKey(ingredient).getPath(), has(ingredient))
                    .save(consumer, getRecipeResourceLocation(SoftWind.MODID, result, "_from_slabs"));
        }

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.MAP, 1)
                .pattern("###")
                .pattern("#S#")
                .pattern("###")
                .define('#', Items.PAPER)
                .define('S', Items.INK_SAC)
                .unlockedBy("has_ink_sac", has(Items.INK_SAC))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.LEATHER_HORSE_ARMOR, 1)
                .pattern("# #")
                .pattern("###")
                .pattern("#L#")
                .define('#', Items.LEATHER)
                .define('L', Items.LEAD)
                .unlockedBy("has_leather", has(Items.LEATHER))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.CHERRY_LEAF_CARPET.get(), 3)
                .pattern("##")
                .define('#', Items.CHERRY_LEAVES)
                .unlockedBy("has_cherry_leaves", has(Items.CHERRY_LEAVES))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.JACARANDA_LEAF_CARPET.get(), 3)
                .pattern("##")
                .define('#', ModItems.JACARANDA_LEAVES.get())
                .unlockedBy("has_jacaranda_leaves", has(ModItems.JACARANDA_LEAVES.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.RECOVERY_COMPASS, 1)
                .pattern("###")
                .pattern("#C#")
                .pattern("###")
                .define('#', Items.SOUL_SAND)
                .define('C', Items.COMPASS)
                .unlockedBy("has_soul_sand", has(Items.SOUL_SAND))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CAGE_BOX.get(), 1)
                .pattern("PIP")
                .pattern("I I")
                .pattern("PIP")
                .define('P', Items.PAPER)
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModItems.FAN_BLOCK.get(), 1)
                .pattern("#I#")
                .pattern("#R#")
                .pattern("###")
                .define('I', Items.IRON_INGOT)
                .define('R', Items.REDSTONE)
                .define('#', ItemTags.PLANKS)
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(consumer);




        ///  Рубінова броня та інструменти  ////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_HELMET, 1)
                .pattern("XXX")
                .pattern("X X")
                .define('X', Items.NETHERITE_BLOCK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_HELMET));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_CHESTPLATE, 1)
                .pattern("X X")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', Items.NETHERITE_BLOCK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_CHESTPLATE));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_LEGGINGS, 1)
                .pattern("XXX")
                .pattern("X X")
                .pattern("X X")
                .define('X', Items.NETHERITE_BLOCK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_LEGGINGS));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_BOOTS, 1)
                .pattern("X X")
                .pattern("X X")
                .define('X', Items.NETHERITE_BLOCK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_BOOTS));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_SWORD, 1)
                .pattern("X")
                .pattern("X")
                .pattern("S")
                .define('X', Items.NETHERITE_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_SWORD));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_SHOVEL, 1)
                .pattern("X")
                .pattern("S")
                .pattern("S")
                .define('X', Items.NETHERITE_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_SHOVEL));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_PICKAXE, 1)
                .pattern("XXX")
                .pattern(" S ")
                .pattern(" S ")
                .define('X', Items.NETHERITE_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_PICKAXE));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
                .pattern("XX")
                .pattern("XS")
                .pattern(" S")
                .define('X', Items.NETHERITE_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_AXE));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
                .pattern("XX")
                .pattern(" S")
                .pattern(" S")
                .define('X', Items.NETHERITE_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy("has_netherite_block", has(Items.NETHERITE_BLOCK))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.NETHERITE_HOE));

        ////  Перенесені рецепти зі збірки  ////////////////////////////////////////////////////////////////////////////
        oneToOneConversionRecipe(consumer, Items.LIGHT_BLUE_DYE, Blocks.PEONY, "light_blue_dye", 2);


        ///  Звичайні колоди з обтесаних колод  ////////////////////////////////////////////////////////////////////////
        ImmutableList<Item> listStrippedLogs = ImmutableList.of(
                Items.STRIPPED_OAK_LOG,
                Items.STRIPPED_SPRUCE_LOG,
                Items.STRIPPED_BIRCH_LOG,
                Items.STRIPPED_JUNGLE_LOG,
                Items.STRIPPED_ACACIA_LOG,
                Items.STRIPPED_CHERRY_LOG,
                Items.STRIPPED_BAMBOO_BLOCK,
                Items.STRIPPED_CRIMSON_STEM,
                Items.STRIPPED_WARPED_STEM
        );

        ImmutableList<Item> listLogs = ImmutableList.of(
                Items.OAK_LOG,
                Items.SPRUCE_LOG,
                Items.BIRCH_LOG,
                Items.JUNGLE_LOG,
                Items.ACACIA_LOG,
                Items.CHERRY_LOG,
                Items.BAMBOO_BLOCK,
                Items.CRIMSON_STEM,
                Items.WARPED_STEM
        );

        for (int i = 0; i <  listStrippedLogs.size(); ++i) {
            Item ingredient = listStrippedLogs.get(i);
            Item result = listLogs.get(i);

            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, result, 1)
                    .requires(ingredient).requires(Items.BONE_MEAL)
                    .unlockedBy("has_bone_meal", has(Items.BONE_MEAL))
                    .save(consumer, getRecipeResourceLocation(SoftWind.MODID, result, "_from_stripped"));
        }

        ///  Блок пір'я  ///////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FEATHER_BLOCK.get(), 1)
                .pattern("##")
                .pattern("##")
                .define('#', Items.FEATHER)
                .unlockedBy("has_feather", has(Items.FEATHER))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.FEATHER, 4).requires(ModItems.FEATHER_BLOCK.get())
                .unlockedBy("has_feather_block", has(ModItems.FEATHER_BLOCK.get()))
                .save(consumer);

        ///  Лампа з кам'яної цегли  ///////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.STONE_BRICK_LAMP.get(), 3)
                .pattern("###")
                .pattern("GTG")
                .pattern("###")
                .define('#', Items.STONE_BRICKS)
                .define('G', Items.GLASS)
                .define('T', Items.TORCH)
                .unlockedBy("has_glass", has(Items.GLASS))
                .save(consumer);

        ///  Качине яйце  //////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, Items.CAKE, 1)
                .pattern("###")
                .pattern("SES")
                .pattern("WWW")
                .define('#', Items.MILK_BUCKET)
                .define('S', Items.SUGAR)
                .define('E', SwTags.EGGS)
                .define('W', Items.WHEAT)
                .unlockedBy("has_chicken_egg", has(SwTags.EGGS))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Items.PUMPKIN_PIE, 1).requires(Items.PUMPKIN).requires(Items.SUGAR).requires(SwTags.EGGS)
                .unlockedBy("has_carved_pumpkin", has(Items.CARVED_PUMPKIN)).unlockedBy("has_pumpkin", has(Items.PUMPKIN))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.JACK_MELON_LANTERN.get(), 1)
                .pattern("M")
                .pattern("T")
                .define('T', Items.TORCH)
                .define('M', ModItems.CARVED_MELON.get())
                .unlockedBy("has_carved_melon_egg", has(ModItems.CARVED_MELON.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.JACK_TRUE_MELON_LANTERN.get(), 1)
                .pattern("M")
                .pattern("T")
                .define('T', Items.TORCH)
                .define('M', ModItems.CARVED_TRUE_MELON.get())
                .unlockedBy("has_carved_true_melon_egg", has(ModItems.CARVED_TRUE_MELON.get()))
                .save(consumer);

//
//        SimpleCookingRecipeBuilder.smelting(
//                        Ingredient.of(ModItems.DUCK_EGG.get()),
//                        RecipeCategory.FOOD,
//                        ModItems.COOKED_EGG.get(), 1.0F, 200)
//                .unlockedBy("has_egg", has(Items.EGG)).unlockedBy("has_duck_egg", has(ModItems.DUCK_EGG.get()))
//                .save(consumer);

        ///  Заміна міді  //////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.LIGHTNING_ROD, 1)
                .pattern("#")
                .pattern("#")
                .pattern("#")
                .define('#', Items.GOLD_INGOT)
                .unlockedBy("has_gold", has(Items.GOLD_INGOT))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.LIGHTNING_ROD));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.SPYGLASS, 1)
                .pattern("Y")
                .pattern("#")
                .pattern("#")
                .define('#', Items.GOLD_INGOT)
                .define('Y', Items.AMETHYST_SHARD)
                .unlockedBy("has_amethyst", has(Items.AMETHYST_SHARD))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.SPYGLASS));

        ///  BOAT  /////////////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.OAK_BOAT, 1)
                .pattern("# #")
                .pattern("###")
                .define('#', ItemTags.PLANKS)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, Items.OAK_BOAT));

        ///  FOOD  /////////////////////////////////////////////////////////////////////////////////////////////////////
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BOWL_OF_GLASS.get(), 1)
                .requires(Items.GLASS).requires(Items.BOWL)
                .unlockedBy("has_bowl", has(Items.BOWL))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.CHOCOLATE_BAR.get(), 1)
                .pattern("XY#")
                .define('#', Items.MILK_BUCKET)
                .define('X', Items.COCOA_BEANS)
                .define('Y', Items.SUGAR)
                .unlockedBy("has_cocoa_beans", has(Items.COCOA_BEANS))
                .save(consumer);

        SimpleCookingRecipeBuilder.smelting(
                Ingredient.of(SwTags.EGGS),
                RecipeCategory.FOOD,
                ModItems.COOKED_EGG.get(), 1.0F, 200)
                .unlockedBy("has_chicken_egg", has(SwTags.EGGS))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.ICECREAM.get(), 1)
                .pattern("XY#")
                .pattern("S  ")
                .define('#', Items.MILK_BUCKET)
                .define('X', ModItems.CHOCOLATE_BAR.get())
                .define('Y', Tags.Items.RODS_WOODEN)
                .define('S', Items.SNOWBALL)
                .unlockedBy("has_chocolate_bar", has(ModItems.CHOCOLATE_BAR.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.MEAT_SANDWICH.get(), 1)
                .requires(Items.BREAD).requires(Items.COOKED_PORKCHOP)
                .unlockedBy("has_cooked_porkchop", has(Items.COOKED_PORKCHOP))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.FISH_SANDWICH.get(), 1)
                .requires(Items.BREAD).requires(Items.COOKED_COD)
                .unlockedBy("has_cooked_cod", has(Items.COOKED_COD))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.EGG_SANDWICH.get(), 1)
                .requires(Items.BREAD).requires(ModItems.COOKED_EGG.get())
                .unlockedBy("has_cooked_egg", has(ModItems.COOKED_EGG.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.HONEY_SANDWICH.get(), 1)
                .requires(Items.BREAD).requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_honey_bottle", has(Items.HONEY_BOTTLE))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CHOCOLATE_SANDWICH.get(), 1)
                .requires(Items.BREAD).requires(ModItems.CHOCOLATE_BAR.get())
                .unlockedBy("has_chocolate_bar", has(ModItems.CHOCOLATE_BAR.get()))
                .save(consumer);

        ///  WolfArmor  ////////////////////////////////////////////////////////////////////////////////////////////////

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.WOOLF_ARMOR_LEATHER.get(), 1)
                .pattern("  #")
                .pattern("###")
                .pattern("X X")
                .define('#', Tags.Items.LEATHER)
                .define('X', Items.LEATHER_BOOTS)
                .unlockedBy("has_leather", has(Tags.Items.LEATHER))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.WOOLF_ARMOR_TURTLE.get(), 1)
                .pattern("  H")
                .pattern("###")
                .pattern("# #")
                .define('#', Items.SCUTE)
                .define('H', Items.TURTLE_HELMET)
                .unlockedBy("has_scute", has(Items.SCUTE))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.WOOLF_ARMOR_RUBY.get(), 1)
                .pattern("  #")
                .pattern("###")
                .pattern("X X")
                .define('#', Tags.Items.INGOTS_NETHERITE)
                .define('X', Items.NETHERITE_BOOTS)
                .unlockedBy("has_netherite", has(Tags.Items.INGOTS_NETHERITE))
                .save(consumer);

        ///  Наплічники  ////////////////////////////////////////////////////////////////////////////////////////////////
        ShapedBackpackRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.GRIZZLY_BACKPACK.get(), 1)
                .pattern("CSC")
                .pattern("#X#")
                .pattern("###")
                .define('C', ModItems.CLOTH.get())
                .define('S', Items.STRING)
                .define('#', ModItems.BEAR_HIDE.get())
                .define('X', Items.CHEST)
                .unlockedBy("has_bear_hide", has(ModItems.BEAR_HIDE.get()))
                .save(consumer);

        ShapedBackpackRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.IRON_BACKPACK.get(), 1)
                .pattern("CSC")
                .pattern("#X#")
                .pattern("###")
                .define('C', ModItems.BEAR_HIDE.get())
                .define('S', Items.STRING)
                .define('#', Items.IRON_INGOT)
                .define('X', ModItems.GRIZZLY_BACKPACK.get())
                .unlockedBy("has_grizzly_backpack", has(ModItems.GRIZZLY_BACKPACK.get()))
                .save(consumer);

        ShapedBackpackRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.GOLDEN_BACKPACK.get(), 1)
                .pattern("CSC")
                .pattern("#X#")
                .pattern("###")
                .define('C', ModItems.BEAR_HIDE.get())
                .define('S', Items.STRING)
                .define('#', Items.GOLD_INGOT)
                .define('X', ModItems.IRON_BACKPACK.get())
                .unlockedBy("has_iron_backpack", has(ModItems.IRON_BACKPACK.get()))
                .save(consumer);

        ShapedBackpackRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.DIAMOND_BACKPACK.get(), 1)
                .pattern("CSC")
                .pattern("#X#")
                .pattern("###")
                .define('C', ModItems.BEAR_HIDE.get())
                .define('S', Items.STRING)
                .define('#', Items.DIAMOND)
                .define('X', ModItems.GOLDEN_BACKPACK.get())
                .unlockedBy("has_golden_backpack", has(ModItems.GOLDEN_BACKPACK.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.NETHER_BACKPACK.get(), 1)
                .pattern("#S#")
                .pattern("#X#")
                .pattern("###")
                .define('S', Items.NETHER_STAR)
                .define('#', ModItems.BEAR_HIDE.get())
                .define('X', ModItems.DIAMOND_BACKPACK.get())
                .unlockedBy("has_diamond_backpack", has(ModItems.DIAMOND_BACKPACK.get()))
                .save(consumer);

        ShapedBackpackRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.ENDLESS_BACKPACK.get(), 1)
                .pattern("#S#")
                .pattern("#X#")
                .pattern("#S#")
                .define('S', Items.SHULKER_SHELL)
                .define('#', Items.END_STONE)
                .define('X', ModItems.NETHER_BACKPACK.get())
                .unlockedBy("has_nether_backpack", has(ModItems.NETHER_BACKPACK.get()))
                .save(consumer);

        ///  Lapis Bricks  /////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS.get(), 1)
                .pattern("##")
                .pattern("##")
                .define('#', Tags.Items.GEMS_LAPIS)
                .unlockedBy("has_lapis", has(Tags.Items.GEMS_LAPIS))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModItems.LAPIS_BRICKS.get())
                .unlockedBy("has_lapis_bricks", has(ModItems.LAPIS_BRICKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModItems.LAPIS_BRICKS.get())
                .unlockedBy("has_lapis_bricks", has(ModItems.LAPIS_BRICKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.LAPIS_BRICKS.get())
                .unlockedBy("has_lapis_bricks", has(ModItems.LAPIS_BRICKS.get()))
                .save(consumer);

        stonecutterResultFromBase(consumer, RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS_STAIRS.get(), ModItems.LAPIS_BRICKS.get());
        stonecutterResultFromBase(consumer, RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS_SLAB.get(), ModItems.LAPIS_BRICKS.get(), 2);
        stonecutterResultFromBase(consumer, RecipeCategory.BUILDING_BLOCKS, ModItems.LAPIS_BRICKS_WALL.get(), ModItems.LAPIS_BRICKS.get());

        ///  GLASS  ////////////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WINDOW.get(), 1)
                .pattern("###")
                .pattern("#G#")
                .pattern("###")
                .define('#', ItemTags.PLANKS)
                .define('G', Items.GLASS)
                .unlockedBy("has_glass", has(Items.GLASS))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WINDOW_PANE.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.WINDOW.get())
                .unlockedBy("has_window", has(ModItems.WINDOW.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.GLASS_DOOR.get(), 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', Items.GLASS_PANE)
                .unlockedBy("has_glass_pane", has(Items.GLASS_PANE))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.GLASS_TRAPDOOR.get(), 1)
                .pattern("###")
                .pattern("###")
                .define('#', Items.GLASS_PANE)
                .unlockedBy("has_glass_pane", has(Items.GLASS_PANE))
                .save(consumer);

        ///  WOODEN  ///////////////////////////////////////////////////////////////////////////////////////////////////
        ///  JACARANDA
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_LOG.get(), 1)
                .requires(ModItems.STRIPPED_JACARANDA_LOG.get()).requires(Items.BONE_MEAL)
                .unlockedBy("has_bone_meal", has(Items.BONE_MEAL))
                .save(consumer);

        planksFromLogs(consumer, SwBlocks.JACARANDA_PLANKS.get(), SwTags.JACARANDA_LOGS, 4);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_DOOR.get(), 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_TRAPDOOR.get(), 1)
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_PRESSURE_PLATE.get(), 1)
                .pattern("##")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.JACARANDA_BUTTON.get(), 1)
                .requires(ModItems.JACARANDA_PLANKS.get())
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.JACARANDA_SIGN.get(), 3)
                .pattern("###")
                .pattern("###")
                .pattern(" S ")
                .define('#', ModItems.JACARANDA_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_jacaranda_planks", has(ModItems.JACARANDA_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.JACARANDA_HANGING_SIGN.get(), 6)
                .pattern("C C")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.STRIPPED_JACARANDA_LOG.get())
                .define('C', Items.CHAIN)
                .unlockedBy("has_jacaranda_log", has(ModItems.STRIPPED_JACARANDA_LOG.get()))
                .save(consumer);

        ///  MAPLE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_LOG.get(), 1)
                .requires(ModItems.STRIPPED_MAPLE_LOG.get()).requires(Items.BONE_MEAL)
                .unlockedBy("has_bone_meal", has(Items.BONE_MEAL))
                .save(consumer);

        planksFromLogs(consumer, SwBlocks.MAPLE_PLANKS.get(), SwTags.MAPLE_LOGS, 4);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_DOOR.get(), 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_TRAPDOOR.get(), 1)
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_PRESSURE_PLATE.get(), 1)
                .pattern("##")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.MAPLE_BUTTON.get(), 1)
                .requires(ModItems.MAPLE_PLANKS.get())
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.MAPLE_SIGN.get(), 3)
                .pattern("###")
                .pattern("###")
                .pattern(" S ")
                .define('#', ModItems.MAPLE_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_maple_planks", has(ModItems.MAPLE_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.MAPLE_HANGING_SIGN.get(), 6)
                .pattern("C C")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.STRIPPED_MAPLE_LOG.get())
                .define('C', Items.CHAIN)
                .unlockedBy("has_maple_log", has(ModItems.STRIPPED_MAPLE_LOG.get()))
                .save(consumer);

        ///  WILLOW
        // крафт для моховитих блоків
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE).requires(Blocks.COBBLESTONE).requires(SwBlocks.WILLOW_VINE.get()).group("mossy_cobblestone").unlockedBy("has_vine", has(Blocks.VINE)).save(consumer, getConversionRecipeName(Blocks.MOSSY_COBBLESTONE, ModItems.WILLOW_VINE.get()));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICKS).requires(Blocks.STONE_BRICKS).requires(SwBlocks.WILLOW_VINE.get()).group("mossy_stone_bricks").unlockedBy("has_vine", has(Blocks.VINE)).save(consumer, getConversionRecipeName(Blocks.MOSSY_STONE_BRICKS, ModItems.WILLOW_VINE.get()));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_LOG.get(), 1)
                .requires(ModItems.STRIPPED_WILLOW_LOG.get()).requires(Items.BONE_MEAL)
                .unlockedBy("has_bone_meal", has(Items.BONE_MEAL))
                .save(consumer);

        planksFromLogs(consumer, SwBlocks.WILLOW_PLANKS.get(), SwTags.WILLOW_LOGS, 4);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_DOOR.get(), 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_TRAPDOOR.get(), 1)
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_PRESSURE_PLATE.get(), 1)
                .pattern("##")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.WILLOW_BUTTON.get(), 1)
                .requires(ModItems.WILLOW_PLANKS.get())
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.WILLOW_SIGN.get(), 3)
                .pattern("###")
                .pattern("###")
                .pattern(" S ")
                .define('#', ModItems.WILLOW_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_willow_planks", has(ModItems.WILLOW_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.WILLOW_HANGING_SIGN.get(), 6)
                .pattern("C C")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.STRIPPED_WILLOW_LOG.get())
                .define('C', Items.CHAIN)
                .unlockedBy("has_willow_log", has(ModItems.STRIPPED_WILLOW_LOG.get()))
                .save(consumer);

        ///  FARLANDS
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_LOG.get(), 1)
                .requires(ModItems.STRIPPED_FARLANDS_LOG.get()).requires(Items.BONE_MEAL)
                .unlockedBy("has_bone_meal", has(Items.BONE_MEAL))
                .save(consumer);

        planksFromLogs(consumer, SwBlocks.FARLANDS_PLANKS.get(), SwTags.FARLANDS_LOGS, 4);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_DOOR.get(), 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_TRAPDOOR.get(), 1)
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_PRESSURE_PLATE.get(), 1)
                .pattern("##")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.FARLANDS_BUTTON.get(), 1)
                .requires(ModItems.FARLANDS_PLANKS.get())
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FARLANDS_SIGN.get(), 3)
                .pattern("###")
                .pattern("###")
                .pattern(" S ")
                .define('#', ModItems.FARLANDS_PLANKS.get())
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_farlands_planks", has(ModItems.FARLANDS_PLANKS.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FARLANDS_HANGING_SIGN.get(), 6)
                .pattern("C C")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.STRIPPED_FARLANDS_LOG.get())
                .define('C', Items.CHAIN)
                .unlockedBy("has_farlands_log", has(ModItems.STRIPPED_FARLANDS_LOG.get()))
                .save(consumer);

        ///  Пуфик  ////////////////////////////////////////////////////////////////////////////////////////////////////
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.WHITE_STOOL.get(), 2)
                .pattern("XXX")
                .pattern("YYY")
                .define('X', ModItems.FEATHER_BLOCK.get())
                .define('Y', ItemTags.WOODEN_SLABS)
                .unlockedBy("has_feather_block", has(ModItems.FEATHER_BLOCK.get()))
                .save(consumer);

        List<Item> stools = List.of(ModItems.BLACK_STOOL.get(), ModItems.BLUE_STOOL.get(), ModItems.BROWN_STOOL.get(), ModItems.CYAN_STOOL.get(), ModItems.GRAY_STOOL.get(), ModItems.GREEN_STOOL.get(), ModItems.LIGHT_BLUE_STOOL.get(), ModItems.LIGHT_GRAY_STOOL.get(), ModItems.LIME_STOOL.get(), ModItems.MAGENTA_STOOL.get(), ModItems.ORANGE_STOOL.get(), ModItems.PINK_STOOL.get(), ModItems.PURPLE_STOOL.get(), ModItems.RED_STOOL.get(), ModItems.YELLOW_STOOL.get(), ModItems.WHITE_STOOL.get());
        ModRecipeProvider.colorBlockWithDye(consumer, colors, stools, "stool");

        /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.BOW, 1)
                .pattern(" X#")
                .pattern("Y #")
                .pattern(" X#")
                .define('#', Items.STRING)
                .define('X', Tags.Items.RODS_WOODEN)
                .define('Y', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_iron", has(Tags.Items.INGOTS_IRON))
                .save(consumer, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "bow"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.CLOTH_BLOCK.get(), 1)
                .pattern("XX")
                .pattern("XX")
                .define('X', ModItems.CLOTH.get())
                .unlockedBy("has_cloth", has(ModItems.CLOTH.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.CLOTH.get(), 4).requires(ModItems.CLOTH_BLOCK.get())
                .unlockedBy("has_cloth", has(ModItems.CLOTH_BLOCK.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.ROUGH_BED.get(), 1)
                .pattern("XXX")
                .pattern("YYY")
                .define('X', Items.HAY_BLOCK)
                .define('Y', Items.DIRT)
                .unlockedBy("has_hay", has(Items.HAY_BLOCK))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.ENDER_LENS.get(), 1)
                .pattern("XXX")
                .pattern("YPY")
                .pattern("YYY")
                .define('X', Items.GLASS)
                .define('Y', Items.SMOOTH_STONE)
                .define('P', Items.ENDER_PEARL)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.GOLDEN_BARS.get(), 16)
                .pattern("XXX")
                .pattern("XXX")
                .define('X', Items.GOLD_INGOT)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(consumer);

        oreCooking(consumer, RecipeSerializer.SMELTING_RECIPE, List.of(Items.TNT), RecipeCategory.MISC, Items.DIAMOND, 0.0F, 200, "diamond", "_from_smelting");

        ///  Glass item frame  /////////////////////////////////////////////////////////////////////////////////////////
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModItems.GLASS_ITEM_FRAME.get(), 1).requires(Items.ITEM_FRAME).requires(Tags.Items.GLASS_PANES)
                .unlockedBy("has_item_frame", has(Items.ITEM_FRAME))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModItems.GLOW_GLASS_ITEM_FRAME.get(), 1).requires(Items.GLOW_ITEM_FRAME).requires(Tags.Items.GLASS_PANES)
                .unlockedBy("has_glow_item_frame", has(Items.GLOW_ITEM_FRAME))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModItems.GLOW_GLASS_ITEM_FRAME.get(), 1).requires(ModItems.GLASS_ITEM_FRAME.get()).requires(Items.GLOW_INK_SAC)
                .unlockedBy("has_glow_inc_sac", has(Items.GLOW_INK_SAC))
                .save(consumer,
                        // змінює id крафту для уникнення конфлікту з основним рецептом
                        ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, getRecipeResourceLocation(SoftWind.MODID, ModItems.GLOW_GLASS_ITEM_FRAME.get()).getPath() + "_glowed"));

        /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////

        armorHelmetRecipe(consumer, Tags.Items.LEATHER, ModItems.CLOTH.get(), Items.LEATHER_HELMET);
        armorChestplateRecipe(consumer, Tags.Items.LEATHER, ModItems.CLOTH.get(), Items.LEATHER_CHESTPLATE);
        armorLeggingsRecipe(consumer, Tags.Items.LEATHER, ModItems.CLOTH.get(), Items.LEATHER_LEGGINGS);

        armorHelmetRecipe(consumer, Tags.Items.INGOTS_IRON, Items.LEATHER_HELMET, Items.IRON_HELMET);
        armorChestplateRecipe(consumer, Tags.Items.INGOTS_IRON, Items.LEATHER_CHESTPLATE, Items.IRON_CHESTPLATE);
        armorLeggingsRecipe(consumer, Tags.Items.INGOTS_IRON, Items.LEATHER_LEGGINGS, Items.IRON_LEGGINGS);
        armorBootsRecipe(consumer, Tags.Items.INGOTS_IRON, Items.LEATHER_BOOTS, Items.IRON_BOOTS);

        armorHelmetRecipe(consumer, Tags.Items.INGOTS_GOLD, Items.LEATHER_HELMET, Items.GOLDEN_HELMET);
        armorChestplateRecipe(consumer, Tags.Items.INGOTS_GOLD, Items.LEATHER_CHESTPLATE, Items.GOLDEN_CHESTPLATE);
        armorLeggingsRecipe(consumer, Tags.Items.INGOTS_GOLD, Items.LEATHER_LEGGINGS, Items.GOLDEN_LEGGINGS);
        armorBootsRecipe(consumer, Tags.Items.INGOTS_GOLD, Items.LEATHER_BOOTS, Items.GOLDEN_BOOTS);

        armorHelmetRecipe(consumer, Tags.Items.GEMS_DIAMOND, Items.IRON_HELMET, Items.DIAMOND_HELMET);
        armorChestplateRecipe(consumer, Tags.Items.GEMS_DIAMOND, Items.IRON_CHESTPLATE, Items.DIAMOND_CHESTPLATE);
        armorLeggingsRecipe(consumer, Tags.Items.GEMS_DIAMOND, Items.IRON_LEGGINGS, Items.DIAMOND_LEGGINGS);
        armorBootsRecipe(consumer, Tags.Items.GEMS_DIAMOND, Items.IRON_BOOTS, Items.DIAMOND_BOOTS);
    }


    private void doorRecipe(Consumer<FinishedRecipe> consumer, Item item, String unlockedBy, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, 1)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', item)
                .unlockedBy(unlockedBy, has(item))
                .save(consumer);
    }

    private void trapdoorRecipe(Consumer<FinishedRecipe> consumer, Item item, String unlockedBy, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, 1)
                .pattern("###")
                .pattern("###")
                .define('#', item)
                .unlockedBy(unlockedBy, has(item))
                .save(consumer);
    }

    private void armorHelmetRecipe(Consumer<FinishedRecipe> consumer, TagKey<Item> item1, Item item2, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result, 1)
                .pattern("XYX")
                .pattern("X X")
                .define('X', item1)
                .define('Y', item2)
                .unlockedBy("has_cloth", has(item1))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, result));
    }

    private void armorChestplateRecipe(Consumer<FinishedRecipe> consumer, TagKey<Item> item1, Item item2, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result, 1)
                .pattern("X X")
                .pattern("XYX")
                .pattern("XXX")
                .define('X', item1)
                .define('Y', item2)
                .unlockedBy("has_cloth", has(item1))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, result));
    }

    private void armorLeggingsRecipe(Consumer<FinishedRecipe> consumer, TagKey<Item> item1, Item item2, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result, 1)
                .pattern("XYX")
                .pattern("X X")
                .pattern("X X")
                .define('X', item1)
                .define('Y', item2)
                .unlockedBy("has_cloth", has(item1))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, result));
    }

    private void armorBootsRecipe(Consumer<FinishedRecipe> consumer, TagKey<Item> item1, Item item2, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result, 1)
                .pattern("XYX")
                .pattern("X X")
                .define('X', item1)
                .define('Y', item2)
                .unlockedBy("has_cloth", has(item1))
                .save(consumer, getRecipeResourceLocation(SoftWind.MODID, result));
    }

    @SuppressWarnings("DataFlowIssue")
    private ResourceLocation getRecipeResourceLocation(String namespace, Item item) {
        return ResourceLocation.fromNamespaceAndPath(namespace, ForgeRegistries.ITEMS.getKey(item).getPath());
    }

    @SuppressWarnings("DataFlowIssue")
    private ResourceLocation getRecipeResourceLocation(String namespace, Item item, String prefix) {
        return ResourceLocation.fromNamespaceAndPath(namespace, ForgeRegistries.ITEMS.getKey(item).getPath() + prefix);
    }

    protected static void colorBlockWithDye(Consumer<FinishedRecipe> context, List<Item> colors, List<Item> items, String name) {
        for(int i = 0; i < colors.size(); ++i) {
            Item item = colors.get(i);
            Item item1 = items.get(i);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, item1).requires(item).requires(Ingredient.of(items.stream().filter((item2) -> {
                return !item2.equals(item1);
            }).map(ItemStack::new))).group(name).unlockedBy("has_needed_dye", has(item)).save(context, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "dye_" + getItemName(item1)));
        }

    }
}
