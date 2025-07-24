package ua.zeros.softwind.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.item.ModItems;

import java.util.function.Consumer;

@SuppressWarnings({"NullableProblems", "unused", "SameParameterValue"})
public class ModRecipeProvider extends RecipeProvider {


    public ModRecipeProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {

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

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.ROUGH_BED.get(), 1)
                .pattern("XXX")
                .pattern("YYY")
                .define('X', Items.HAY_BLOCK)
                .define('Y', Items.DIRT)
                .unlockedBy("has_hay", has(Items.HAY_BLOCK))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.CLOTH.get(), 4).requires(ModItems.CLOTH_BLOCK.get())
                .unlockedBy("has_cloth", has(ModItems.CLOTH_BLOCK.get()))
                .save(consumer);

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
}
