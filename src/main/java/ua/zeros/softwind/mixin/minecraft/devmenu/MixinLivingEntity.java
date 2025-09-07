package ua.zeros.softwind.mixin.minecraft.devmenu;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.server.ServerData;

// Зроблено для заморозки мобів з Dev меню
@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    public void hurt(DamageSource p_21016_, float p_21017_, CallbackInfoReturnable<Boolean> cir) {
        if (ServerData.getInstance() != null && ServerData.getInstance().isFreezeLivingEntityTick()) {
            if (billboard$isNotPlayer()) {
                cir.setReturnValue(false);
                cir.cancel();
            }
        }
    }

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    public void tick(CallbackInfo ci) {
        if (ServerData.getInstance() != null && ServerData.getInstance().isFreezeLivingEntityTick()) {
            if (billboard$isNotPlayer()) {
                ci.cancel();
            }
        }
    }

    @Unique
    private boolean billboard$isNotPlayer() {
        return !(((Entity)(Object)this) instanceof Player);
    }
}
