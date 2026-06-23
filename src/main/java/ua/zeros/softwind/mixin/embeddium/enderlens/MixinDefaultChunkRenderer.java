package ua.zeros.softwind.mixin.embeddium.enderlens;

import me.jellysquid.mods.sodium.client.model.quad.properties.ModelQuadFacing;
import me.jellysquid.mods.sodium.client.render.chunk.DefaultChunkRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// Прибирає відсікання полігонів які не бачить камера, тільки для ЕндерЛінзи
@Mixin(value = DefaultChunkRenderer.class, remap = false)
public class MixinDefaultChunkRenderer {
    @Inject(method = "getVisibleFaces", at = @At("HEAD"), cancellable = true)
    private static void getVisibleFaces(int originX, int originY, int originZ, int chunkX, int chunkY, int chunkZ, CallbackInfoReturnable<Integer> cir) {
        if (EnderLensScreen.isEnabled()) cir.setReturnValue(ModelQuadFacing.ALL);
    }
}
