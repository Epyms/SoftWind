package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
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

    /// Встановлює напрям камери за напрямом транспорту
    @Inject(method = "startRiding", at = @At("RETURN"))
    public void startRiding(Entity entity, boolean p_108668_, CallbackInfoReturnable<Boolean> cir) {
        boolean isThirdPersonBack = this.minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        if (cir.getReturnValue() && isThirdPersonBack && this.minecraft.getCameraEntity() instanceof IBetterCameraEntity betterCameraEntity) {
            this.setYHeadRot(entity.getYRot());
            betterCameraEntity.sw$resetCameraRot();
        }
    }

    /// Повертає гравця до позиції взаємодії, з блоком, entity і т.д.
    @Inject(method = "swing", at = @At("HEAD"))
    public void swing(InteractionHand interactionHand, CallbackInfo ci) {
        boolean isThirdPersonBack = this.minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        if (isThirdPersonBack && this.minecraft.hitResult != null) {
            this.lookAt(EntityAnchorArgument.Anchor.EYES, this.minecraft.hitResult.getLocation());
        }
    }

    /// Якщо використовується предмет, то повертати погляд гравця до прицілу, щоб можна було нормально стріляти від камери зза спини
    @Inject(method = "tick", at = @At("HEAD"))
    public void tickUseItem(CallbackInfo ci) {
        boolean isThirdPersonBack = this.minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        ItemStack useStack = ((LocalPlayer)(Object)this).getUseItem();
        if (!isThirdPersonBack || !(useStack.is(Items.BOW) || useStack.is(Items.CROSSBOW) || useStack.is(Items.TRIDENT))) return;

        HitResult hitResult = this.minecraft.hitResult;
        Vec3 targetPoint;

        // Якщо приціл на блоці чи мобі
        if (hitResult != null && hitResult.getType() != HitResult.Type.MISS) {
            targetPoint = hitResult.getLocation();
        } else {
            Camera camera = this.minecraft.gameRenderer.getMainCamera();
            Vec3 cameraLook = Vec3.directionFromRotation(camera.getXRot(), camera.getYRot());
            // Переміщення точки на 100 блоків уперед по вектору камери
            targetPoint = camera.getPosition().add(cameraLook.scale(100.0D));
        }

        this.lookAt(EntityAnchorArgument.Anchor.EYES, targetPoint);
    }
}
