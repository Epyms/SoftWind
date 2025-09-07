package ua.zeros.softwind.mixin.minecraft.enderlens;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// Малює усі чанки навколо гравця в зоні промальовки
@Mixin(Frustum.class)
public class MixinFrustum {
    @Inject(method = "isVisible", at = @At("HEAD"), cancellable = true)
    public void isVisible(AABB aabb, CallbackInfoReturnable<Boolean> cir) {
        if (EnderLensScreen.isEnabled()) cir.setReturnValue(true);
    }
}
