package ua.zeros.softwind.data.custom;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import ua.zeros.softwind.item.BackpackItem;

import javax.annotation.ParametersAreNonnullByDefault;

/// Заповнення булькодувки з відра води
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class BubbleGunRecipe extends ShapedRecipe {

    public BubbleGunRecipe(ResourceLocation id, String group, CraftingBookCategory craftingBookCategory, int width, int height, NonNullList<Ingredient> recipeItems, ItemStack result) {
        super(id, group, craftingBookCategory, width, height, recipeItems, result);
    }

    @Override
    public ItemStack assemble(CraftingContainer craftingContainer, RegistryAccess registryAccess) {
        ItemStack result = super.assemble(craftingContainer, registryAccess);

        for (int i = 0; i < craftingContainer.getContainerSize(); i++) {
            ItemStack stack = craftingContainer.getItem(i);
            if (stack.getItem() instanceof BackpackItem && stack.hasTag()) {
                result.setTag(stack.getTag().copy());
                break;
            }
        }







        return result;
    }

    private static ItemStack findWaterBucket(CraftingContainer craftingContainer) {
        for(int i = 0; i < craftingContainer.getContainerSize(); ++i) {
            ItemStack itemstack = craftingContainer.getItem(i);
            if (itemstack.is(Items.WATER_BUCKET)) {
                return itemstack;
            }
        }
        return ItemStack.EMPTY;
    }
}
