package ua.zeros.softwind.mixin.minecraft.worldgen;

import net.minecraft.core.RegistrySetBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Скасовує помилку генерації DATA коли ключ не використовується десь, той де біом не додається до генерації через датапак
@Mixin(RegistrySetBuilder.BuildState.class)
public class MixinRegistrySetBuilder {
    @Inject(method = "throwOnError", at = @At("HEAD"), cancellable = true)
    public void throwOnError(CallbackInfo ci) {
        ci.cancel();
    }
}
