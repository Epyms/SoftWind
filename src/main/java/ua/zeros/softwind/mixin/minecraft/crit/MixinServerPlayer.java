package ua.zeros.softwind.mixin.minecraft.crit;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// Вимикає частинки кріт удару
@Mixin(ServerPlayer.class)
public class MixinServerPlayer {
    @Inject(method = "crit", at = @At("HEAD"), cancellable = true)
    public void crit(Entity entity, CallbackInfo ci) {
        ci.cancel();
    }
}
