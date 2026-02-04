package ua.zeros.softwind.mixin.minecraft.changer.disable_items;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.*;
import net.minecraftforge.common.crafting.conditions.ICondition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.changer.RecipeToDelete;


// Видаляє рецепти крафту, потрібно для видалення ванільних рецептів які не можна змінити через data пак, тому що forge змінює їх раніше і не дає це зробити моду
@SuppressWarnings("SameParameterValue")
@Mixin(value = RecipeManager.class, remap = false)
public abstract class DeleteRecipeMixin {

    @Inject(method = "fromJson(Lnet/minecraft/resources/ResourceLocation;Lcom/google/gson/JsonObject;Lnet/minecraftforge/common/crafting/conditions/ICondition$IContext;)Lnet/minecraft/world/item/crafting/Recipe;", at = @At("HEAD"), cancellable = true)
    private static void fromJson(ResourceLocation resourceLocation, JsonObject jsonObject, ICondition.IContext context, CallbackInfoReturnable<Recipe<?>> cir) {
        // Перевірка по resourceLocation
        if (RecipeToDelete.contains(resourceLocation)) {
            cir.cancel();
            return;
        }

        // якщо це кастомний рецепт ванільного предмета, то не видаляти його (рецепти броні, лука тощо)
        if (!resourceLocation.getNamespace().equals(SoftWind.MODID)) {
            // Перевірка за результатом
            JsonElement jsonElement = jsonObject.get("result");
            if (jsonElement instanceof JsonObject result) {
                if (RecipeToDelete.contains(GsonHelper.getAsString(result, "item"))) {
                    cir.cancel();
                    return;
                }
            } else if(jsonElement instanceof JsonPrimitive result) {
                if (RecipeToDelete.contains(result.getAsString())) {
                    cir.cancel();
                    return;
                }
            }

            // Перевірка за інгредієнтами ковальського стола
            String type = GsonHelper.getAsString(jsonObject, "type");
            if (type.equals("minecraft:smithing_transform")) {
                if (RecipeToDelete.contains(GsonHelper.getAsString(jsonObject, "template"))) { cir.cancel(); return; }
                if (RecipeToDelete.contains(GsonHelper.getAsString(jsonObject, "base"))) { cir.cancel(); return; }
                if (RecipeToDelete.contains(GsonHelper.getAsString(jsonObject, "addition"))) { cir.cancel(); return; }
            }

            // Усі інші рецепти
            // Перевірка за інгредієнтами
            if (jsonObject.has("ingredients") && jsonObject.isJsonArray()) {
                GsonHelper.getAsJsonArray(jsonObject, "ingredients").asList().forEach((element)->{
                    if (element instanceof JsonObject objectElement) {
                        if (RecipeToDelete.contains(GsonHelper.getAsString(objectElement, "item"))) cir.cancel();
                    }
                });
            } else if (jsonObject.has("ingredient")) {
                if (jsonObject.get("ingredient") instanceof JsonObject ingredient) {
                    if (ingredient.has("item")) {
                        if (RecipeToDelete.contains(GsonHelper.getAsString(ingredient, "item"))) cir.cancel();
                    }
                }
            }
        }
    }
}
