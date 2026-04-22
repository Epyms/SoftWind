package ua.zeros.softwind.mixin.minecraft.better_camera;

import com.mojang.blaze3d.Blaze3D;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.interfaces.IBetterCameraEntity;

@Mixin(MouseHandler.class)
public abstract class MixinMouseHandler {
    @Shadow @Final private Minecraft minecraft;
    @Unique private double sw$lastMouseEventTime;

    @Redirect(method = "turnPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    public void turnPlayer(LocalPlayer instance, double y, double x) {
        CameraType cameraType = this.minecraft.options.getCameraType();
        if (cameraType.isFirstPerson() || cameraType.isMirrored()) {
            instance.turn(y, x);
            return;
        }

        if (this.minecraft.player instanceof IBetterCameraEntity betterCamera) {
            // Отримання deltaTime для плавного повороту, який не залежить від кількості викликів turnPlayer()
            double time = Blaze3D.getTime();
            double deltaTime = time - this.sw$lastMouseEventTime;
            this.sw$lastMouseEventTime = time;

            betterCamera.sw$setCameraRot((float) y, (float) x);
            instance.turn(0, x); // тільки для підняття чи опускання голови

            Input input = this.minecraft.player.input;
            float forward = softwind$getImpulse(input.up, input.down);
            float left = softwind$getImpulse(input.left, input.right);

            if (forward != 0 || left != 0) {
                float targetAngle = (float) Math.toDegrees(Mth.atan2(-left, forward));
                softwind$smoothRotate(this.minecraft.player, betterCamera.sw$getCameraXRot((float) deltaTime) + targetAngle, (float) deltaTime);
            }
        }
    }

//    @Unique
//    private static void softwind$smoothRotate(Player player, float angle) {
//        // Отримуємо поточний поворот гравця
//        float currentYRot = player.getYRot();
//        // Обчислюємо найкоротшу різницю між кутами
//        // Mth.wrapDegrees повертає значення в межах [-180, 180]
//        float delta = Mth.wrapDegrees(angle - currentYRot);
//        player.setYRot(currentYRot + delta * 0.15F);
//    }

    @Unique
    private void softwind$smoothRotate(Player player, float angle, float deltaTime) {
        // Отримуємо поточний поворот гравця
        float currentYRot = player.getYRot();
        // Обчислюємо найкоротшу різницю між кутами
        // Mth.wrapDegrees повертає значення в межах [-180, 180]
        float delta = Mth.wrapDegrees(angle - currentYRot) * deltaTime;
        float rotation = currentYRot + delta * Config.THIRD_PERSON_TURN_SPEED.get();
        player.setYRot(rotation % 360F);
    }

    @Unique
    private static float softwind$getImpulse(boolean key1, boolean key2) {
        return key1 == key2 ? 0.0F : key1 ? 1.0F : -1.0F;
    }
}
