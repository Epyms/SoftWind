package ua.zeros.softwind.data.custom;

import com.google.gson.JsonObject;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;

import javax.annotation.ParametersAreNonnullByDefault;

// Для реєстрації простих сериалізатораів shapedRecipe
@SuppressWarnings("DataFlowIssue")
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class SimpleShapedRecipeSerializer <T extends ShapedRecipe> implements RecipeSerializer<T> {
    private final ShapedRecipe.Serializer serializer = new ShapedRecipe.Serializer();
    private final SimpleShapedRecipeSerializer.Factory<T> constructor;

    public SimpleShapedRecipeSerializer(SimpleShapedRecipeSerializer.Factory<T> factory) {
        this.constructor = factory;
    }

    public T fromJson(ResourceLocation id, JsonObject jsonObject) {
        ShapedRecipe shapedRecipe = this.serializer.fromJson(id, jsonObject);
        return this.constructor.create(id, shapedRecipe.getGroup(), shapedRecipe.category(), shapedRecipe.getWidth(), shapedRecipe.getHeight(), shapedRecipe.getIngredients(), shapedRecipe.getResultItem(null));
    }

    public T fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        ShapedRecipe shapedRecipe = this.serializer.fromNetwork(id, buf);
        return this.constructor.create(id, shapedRecipe.getGroup(), shapedRecipe.category(), shapedRecipe.getWidth(), shapedRecipe.getHeight(), shapedRecipe.getIngredients(), shapedRecipe.getResultItem(null));
    }

    public void toNetwork(FriendlyByteBuf buf, T p_250179_) {
        this.serializer.toNetwork(buf, p_250179_);
    }

    @FunctionalInterface
    public interface Factory<T extends CraftingRecipe> {
        T create(ResourceLocation id, String group, CraftingBookCategory craftingBookCategory, int width, int height, NonNullList<Ingredient> recipeItems, ItemStack result);
    }
}
