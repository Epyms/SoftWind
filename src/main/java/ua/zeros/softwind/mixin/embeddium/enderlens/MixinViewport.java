package ua.zeros.softwind.mixin.embeddium.enderlens;

import me.jellysquid.mods.sodium.client.render.viewport.Viewport;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// View port як і Frustum відсікає чанки за межами, через що, переміщення рівня в Лінзі Енду супроводжувалося зникненням чанків з рендеру
@Mixin(value = Viewport.class, remap = false)
public class MixinViewport {
    @Inject(method = "isBoxVisible(Lnet/minecraft/world/phys/AABB;)Z", at = @At("HEAD"), cancellable = true)
    public void isBoxVisible(AABB box, CallbackInfoReturnable<Boolean> cir) {
        if (EnderLensScreen.isEnabled()) cir.setReturnValue(true);
    }

    @Inject(method = "isBoxVisible(IIIF)Z", at = @At("HEAD"), cancellable = true)
    public void isBoxVisible(int intOriginX, int intOriginY, int intOriginZ, float floatSize, CallbackInfoReturnable<Boolean> cir) {
        if (EnderLensScreen.isEnabled()) cir.setReturnValue(true);
    }

    @Inject(method = "isBoxVisible(IIIFFF)Z", at = @At("HEAD"), cancellable = true)
    public void isBoxVisible(int intOriginX, int intOriginY, int intOriginZ, float floatSizeX, float floatSizeY, float floatSizeZ, CallbackInfoReturnable<Boolean> cir) {
        if (EnderLensScreen.isEnabled()) cir.setReturnValue(true);
    }
}
