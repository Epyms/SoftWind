package ua.zeros.softwind.mixin.minecraft.enderlens;

import net.minecraft.client.renderer.chunk.VisibilitySet;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// робить видимими для компіляції всі секції в чанках
@Mixin(VisibilitySet.class)
public class MixinVisibilitySet {
    @Inject(method = "visibilityBetween", at = @At("HEAD"), cancellable = true)
    public void visibilityBetween(Direction p_112984_, Direction p_112985_, CallbackInfoReturnable<Boolean> cir) {
        if (EnderLensScreen.isEnabled()) cir.setReturnValue(true);
    }
}
