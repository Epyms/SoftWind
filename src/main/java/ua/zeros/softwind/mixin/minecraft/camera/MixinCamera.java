package ua.zeros.softwind.mixin.minecraft.camera;

import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.interfaces.IEntity;

@Mixin(Camera.class)
public abstract class MixinCamera {

    @Shadow private Entity entity;
    @Shadow private float eyeHeightOld;
    @Shadow private float eyeHeight;
    @Shadow private boolean initialized;
    @Shadow private BlockGetter level;
    @Shadow private boolean detached;
    @Shadow protected abstract void setRotation(float p_90573_, float p_90574_);
    @Shadow protected abstract void setPosition(double p_90585_, double p_90586_, double p_90587_);
    @Shadow protected abstract double getMaxZoom(double p_90567_);
    @Shadow protected abstract void move(double p_90569_, double p_90570_, double p_90571_);

//    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
//    public void tick(CallbackInfo ci) {
//        if (this.entity != null) {
//            this.eyeHeightOld = this.eyeHeight;
//            this.eyeHeight += (this.entity.getEyeHeight() - this.eyeHeight) * 0.5F;
//            this.eyeHeight += Config.FLOAT_1.get();
//        }
//        ci.cancel();
//    }


    @Inject(method = "setup", at = @At("HEAD"), cancellable = true)
    public void setup(BlockGetter blockGetter, Entity entity, boolean cameraDetached, boolean mirrored, float partialTick, CallbackInfo ci) {

        if (cameraDetached && !mirrored && entity instanceof IEntity iEntity) {
            this.initialized = true;
            this.level = blockGetter;
            this.entity = entity;
            this.detached = cameraDetached;
//        this.setRotation(entity.getViewYRot(partialTick), entity.getViewXRot(partialTick));

            this.setRotation(iEntity.softwind$getCameraXRot(partialTick), iEntity.softwind$getCameraYRot(partialTick));
            this.setPosition(Mth.lerp(partialTick, entity.xo, entity.getX()), Mth.lerp(partialTick, entity.yo, entity.getY()) + (double)Mth.lerp(partialTick, this.eyeHeightOld, this.eyeHeight), Mth.lerp(partialTick, entity.zo, entity.getZ()));
            this.move(-this.getMaxZoom(Config.FLOAT_2.get()), 0.0D, Config.FLOAT_3.get());

            ci.cancel();
        }
    }
}
