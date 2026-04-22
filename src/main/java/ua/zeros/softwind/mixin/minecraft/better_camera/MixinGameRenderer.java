package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.*;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.IBetterCamera;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {

    @Shadow @Final private Camera mainCamera;
    @Shadow @Final Minecraft minecraft;

    @Unique private IBetterCamera sw$betterCamera;
    @Unique private boolean sw$isThirdPersonCamera;

    @Inject(method = "pick", at = @At("HEAD"))
    public void pick(float deltaTime, CallbackInfo ci) {
        this.sw$isThirdPersonCamera = this.minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        this.sw$betterCamera = (IBetterCamera) this.mainCamera;
    }

    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///  Секція методів, які збільшують відстань на якій можна взаємодіяти з блоками чи entity з урахуванням зміщення камери  ///
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Redirect(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;pick(DFZ)Lnet/minecraft/world/phys/HitResult;"))
    public HitResult pick(Entity instance, double pickRange, float deltaTime, boolean fluid) {
        return this.sw$isThirdPersonCamera ? this.sw$betterCamera.sw$pickWithOffset(pickRange, fluid) : instance.pick(pickRange, deltaTime, fluid);
    }

    @Redirect(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;getPickRange()F"))
    public float replacePickRange(MultiPlayerGameMode instance) {
        return this.sw$isThirdPersonCamera ? instance.getPickRange() + this.sw$betterCamera.sw$getPickRangeDepth() : instance.getPickRange();
    }

    @Redirect(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getBlockReach()D"))
    public double replaceBlockReach(LocalPlayer instance) {
        return this.sw$isThirdPersonCamera ? instance.getBlockReach() + this.sw$betterCamera.sw$getPickRangeDepth() : instance.getBlockReach();
    }

    @Redirect(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getEntityReach()D"))
    public double replaceEntityReach(LocalPlayer instance) {
        return this.sw$isThirdPersonCamera ? instance.getEntityReach() + this.sw$betterCamera.sw$getPickRangeDepth() : instance.getEntityReach();
    }

    @Redirect(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getEyePosition(F)Lnet/minecraft/world/phys/Vec3;"))
    public Vec3 replaceEyePos(Entity instance, float deltaTime) {
        return this.sw$isThirdPersonCamera ? this.mainCamera.getPosition() : instance.getEyePosition(deltaTime);
    }

    @Redirect(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getViewVector(F)Lnet/minecraft/world/phys/Vec3;"))
    public Vec3 replaceViewVector(Entity instance, float deltaTime) {
        return this.sw$isThirdPersonCamera ? this.sw$betterCamera.sw$getViewVector() : instance.getViewVector(deltaTime);
    }
}
