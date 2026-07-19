package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.sounds.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;

// Вимикає сповіщення про новий рецепт
@Mixin(Toast.Visibility.class)
public class MixinToastVisibility {
    @Inject(method = "playSound", at = @At("HEAD"), cancellable = true)
    public void playSound(SoundManager soundManager, CallbackInfo ci) {
        if (!Config.ENABLE_NEW_RECIPE_UNLOCK_NOTIFICATION.get()) ci.cancel();
    }
}
