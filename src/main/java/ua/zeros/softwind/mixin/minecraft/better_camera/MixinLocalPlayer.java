package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.IBetterCameraEntity;

@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer extends Entity {
    @Shadow @Final protected Minecraft minecraft;

    @SuppressWarnings("DataFlowIssue")
    public MixinLocalPlayer() {super(null, null);}

    // Встановлює напрям камери за напрямом транспорту
    @Inject(method = "startRiding", at = @At("RETURN"))
    public void startRiding(Entity entity, boolean p_108668_, CallbackInfoReturnable<Boolean> cir) {
        boolean isThirdPersonBack = this.minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        if (cir.getReturnValue() && isThirdPersonBack && this.minecraft.getCameraEntity() instanceof IBetterCameraEntity betterCameraEntity) {
            this.setYHeadRot(entity.getYRot());
            betterCameraEntity.sw$resetCameraRot();
        }
    }

    // повертає гравця до позиції взаємодії, з блоком, entity і т.д.
    @Inject(method = "swing", at = @At("HEAD"))
    public void swing(InteractionHand interactionHand, CallbackInfo ci) {
        boolean isThirdPersonBack = this.minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        if (isThirdPersonBack && this.minecraft.hitResult != null) {
            this.lookAt(EntityAnchorArgument.Anchor.EYES, this.minecraft.hitResult.getLocation());
        }
    }
}
