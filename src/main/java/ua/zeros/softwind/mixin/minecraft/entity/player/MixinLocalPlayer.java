package ua.zeros.softwind.mixin.minecraft.entity.player;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Вимикає біг коли гравець у режимі виживання (тільки на стороні клієнта)
@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer extends AbstractClientPlayer {
    public MixinLocalPlayer(ClientLevel clientLevel, GameProfile gameProfile) { super(clientLevel, gameProfile); }

    @Shadow protected abstract boolean hasEnoughImpulseToStartSprinting();
    @Shadow public abstract boolean isUsingItem();
    @Shadow protected abstract boolean vehicleCanSprint(Entity p_265184_);

    @Inject(method = "canStartSprinting", at = @At("HEAD"), cancellable = true)
    private void canStartSprinting(CallbackInfoReturnable<Boolean> cir) {
        boolean base = !this.isSprinting() && this.hasEnoughImpulseToStartSprinting() && !this.isUsingItem() && !this.hasEffect(MobEffects.BLINDNESS) && (!this.isPassenger() || this.vehicleCanSprint(this.getVehicle())) && !this.isFallFlying();
        cir.setReturnValue(base && (this.isUnderWater() || this.isCreative() || this.isSpectator()));
    }
}

