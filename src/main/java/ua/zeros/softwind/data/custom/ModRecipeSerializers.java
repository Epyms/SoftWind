package ua.zeros.softwind.data.custom;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, SoftWind.MODID);
    public static final RegistryObject<RecipeSerializer<?>> BACKPACK_SHAPED = RECIPE_SERIALIZERS.register("backpack_shaped", () -> new SimpleShapedRecipeSerializer<>(BackpackRecipe::new));
}
