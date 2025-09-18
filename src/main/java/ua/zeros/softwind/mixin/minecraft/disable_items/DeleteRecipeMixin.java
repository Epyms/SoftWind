package ua.zeros.softwind.mixin.minecraft.disable_items;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.*;
import net.minecraftforge.common.crafting.conditions.ICondition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.RecipeToDelete;

// Видаляє рецепти крафту, потрібно для видалення ванільних рецептів які не можна змінити через data пак, тому що forge змінює їх раніше і не дає це зробити моду
@SuppressWarnings("SameParameterValue")
@Mixin(value = RecipeManager.class, remap = false)
public abstract class DeleteRecipeMixin {

    @Inject(method = "fromJson(Lnet/minecraft/resources/ResourceLocation;Lcom/google/gson/JsonObject;Lnet/minecraftforge/common/crafting/conditions/ICondition$IContext;)Lnet/minecraft/world/item/crafting/Recipe;", at = @At("HEAD"), cancellable = true)
    private static void fromJson(ResourceLocation resourceLocation, JsonObject jsonObject, ICondition.IContext context, CallbackInfoReturnable<Recipe<?>> cir) {
        if (RecipeToDelete.contains(resourceLocation)) cir.cancel();
    }
}
