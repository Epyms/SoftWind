package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.interfaces.IBetterCameraEntity;

@Mixin(Entity.class)
public abstract class MixinEntity implements IBetterCameraEntity {

    @Unique private float sw$xCameraRot = 0;
    @Unique private float sw$yCameraRot = 0;
    @Unique private float sw$xCameraRotO = 0;
    @Unique private float sw$yCameraRotO = 0;

    @Unique public float sw$getCameraXRot(float partialTick) {
        return partialTick == 1.0F ? sw$xCameraRot : Mth.lerp(partialTick, sw$xCameraRotO, sw$xCameraRot);
    }
    @Unique public float sw$getCameraYRot(float partialTick) {
        return partialTick == 1.0F ? sw$yCameraRot : Mth.lerp(partialTick, sw$yCameraRotO, sw$yCameraRot);
    }

    // встановлення повороту камери у напряму погляду гравця
    public void sw$resetCameraRot() {
        Entity cameraEntity = (Entity) (Object)this;
        sw$xCameraRot = cameraEntity.getViewYRot(1);
        sw$yCameraRot = cameraEntity.getViewXRot(1);
        sw$xCameraRotO = sw$xCameraRot;
        sw$yCameraRotO = sw$yCameraRot;
    }

    // метод для плавного повороту камери
    public void sw$setCameraRot(double x, double y) {
        sw$xCameraRotO = sw$xCameraRot;
        sw$yCameraRotO = sw$yCameraRot;
        sw$xCameraRot += (float) x * 0.15F;
        sw$yCameraRot += (float) y * 0.15F;
        sw$yCameraRot = Mth.clamp(sw$yCameraRot, -90.0F, 90.0F);
    }
}
