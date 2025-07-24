package ua.zeros.softwind.mixin.minecraft.camera;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.interfaces.IEntity;

@Mixin(Entity.class)
public abstract class MixinEntity implements IEntity {

    @Unique private float softwind$xCameraRot = 0;
    @Unique private float softwind$yCameraRot = 0;
    @Unique private float softwind$xCameraRotO = 0;
    @Unique private float softwind$yCameraRotO = 0;

    @Unique public float softwind$getCameraXRot(float partialTick) {
        return partialTick == 1.0F ? softwind$xCameraRot : Mth.lerp(partialTick, softwind$xCameraRotO, softwind$xCameraRot);
    }
    @Unique public float softwind$getCameraYRot(float partialTick) {
        return partialTick == 1.0F ? softwind$yCameraRot : Mth.lerp(partialTick, softwind$yCameraRotO, softwind$yCameraRot);
    }

    public void softwind$setCameraRot(double x, double y) {
        softwind$xCameraRotO = softwind$xCameraRot;
        softwind$yCameraRotO = softwind$yCameraRot;
        softwind$xCameraRot += (float)x * 0.15F;
        softwind$yCameraRot += (float)y * 0.15F;
        softwind$yCameraRot = Mth.clamp(softwind$yCameraRot, -90.0F, 90.0F);
    }
}
