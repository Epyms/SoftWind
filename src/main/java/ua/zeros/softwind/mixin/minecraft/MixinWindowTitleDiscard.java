package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Скасовує оновлення назви вікна гри, щоб встановити свою назву
@Mixin(Minecraft.class)
public class MixinWindowTitleDiscard {
    @Inject(method = "updateTitle", at = @At("HEAD"), cancellable = true)
    public void updateTitle(CallbackInfo ci) {
        ci.cancel();
    }
}
