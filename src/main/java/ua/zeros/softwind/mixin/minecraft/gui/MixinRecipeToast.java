package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.RecipeToast;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.Config;

// Вимикає сповіщення про новий рецепт у верхньому правому кутку
@Mixin(RecipeToast.class)
public class MixinRecipeToast {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void render(GuiGraphics p_281667_, ToastComponent p_281321_, long p_281779_, CallbackInfoReturnable<Toast.Visibility> cir) {
        if (!Config.ENABLE_NEW_RECIPE_UNLOCK_NOTIFICATION.get()) cir.setReturnValue(Toast.Visibility.HIDE);
    }
}
