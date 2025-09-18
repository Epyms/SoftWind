package ua.zeros.softwind.mixin.minecraft.stool;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.ISitting;

// Вимикає рух гравця коли він сидить на пуфіку
@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer extends AbstractClientPlayer {
    @Shadow protected abstract boolean isControlledCamera();

    public MixinLocalPlayer(ClientLevel clientLevel, GameProfile gameProfile) { super(clientLevel, gameProfile); }

    @Inject(method = "serverAiStep", at = @At("RETURN"))
    public void serverAiStep(CallbackInfo ci) {
        if (this.isControlledCamera()) {
            if (this instanceof ISitting iSitting && iSitting.softwind$isSitting()) {
                this.xxa = 0;
                this.zza = 0;
                this.jumping = false;
            }
        }
    }
}
