package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.client.screen.EnderLensScreen;
import ua.zeros.softwind.interfaces.IBetterCamera;
import ua.zeros.softwind.interfaces.IBetterCameraEntity;

@Mixin(Camera.class)
public abstract class MixinCamera implements IBetterCamera {

    @Shadow private Entity entity;
    @Shadow private float eyeHeightOld;
    @Shadow private float eyeHeight;
    @Shadow private boolean initialized;
    @Shadow private BlockGetter level;
    @Shadow private boolean detached;
    @Shadow private float yRot;
    @Shadow private float xRot;
    @Shadow private Vec3 position;
    @Shadow @Final private Vector3f forwards;
    @Shadow @Final private Vector3f left;
    @Shadow @Final private Vector3f up;

    @Shadow protected abstract void setRotation(float p_90573_, float p_90574_);
    @Shadow protected abstract void setPosition(double p_90585_, double p_90586_, double p_90587_);
    @Shadow protected abstract void move(double p_90569_, double p_90570_, double p_90571_);
    @Shadow public abstract float getXRot();
    @Shadow public abstract float getYRot();

    @Unique private double sw$cameraZoom;
    @Unique private float sw$leftOffsetMultiplier;

    @Inject(method = "setup", at = @At("HEAD"), cancellable = true)
    public void setup(BlockGetter blockGetter, Entity entity, boolean cameraDetached, boolean mirrored, float partialTick, CallbackInfo ci) {

        if (EnderLensScreen.isEnabled() && Minecraft.getInstance().screen instanceof EnderLensScreen enderLensScreen) {
            this.initialized = true;
            this.level = blockGetter;
            this.entity = entity;
            this.detached = cameraDetached;
            this.setRotation(this.yRot, this.xRot);
            Vec3 viewPos = enderLensScreen.getViewPosition();
            this.setPosition(viewPos.x, viewPos.y, viewPos.z);
            ci.cancel();
            return;
        }

        if (cameraDetached && !mirrored && entity instanceof IBetterCameraEntity betterCamera) {
            this.initialized = true;
            this.level = blockGetter;
            this.entity = entity;
            this.detached = true;

            this.setRotation(betterCamera.sw$getCameraXRot(partialTick), betterCamera.sw$getCameraYRot(partialTick));
            this.setPosition(Mth.lerp(partialTick, entity.xo, entity.getX()), Mth.lerp(partialTick, entity.yo, entity.getY()) + (double)Mth.lerp(partialTick, this.eyeHeightOld, this.eyeHeight), Mth.lerp(partialTick, entity.zo, entity.getZ()));

            float xOffset = Config.THIRD_PERSON_CAMERA_OFFSET_X.get(); // глибина
            float yOffset = Config.THIRD_PERSON_CAMERA_OFFSET_Y.get(); // уверх/униз
            float zOffset = Config.THIRD_PERSON_CAMERA_OFFSET_Z.get(); // ліво/право

            // отримання різниці кутів для розрахунку offset зміщення ліво/право
            // 80 кут після якого відбувається зменшення zOffset
            // 10 це (90 - 80)
            this.sw$leftOffsetMultiplier = 1.0F;
            float multiplier = Mth.clamp(Mth.abs(this.getXRot()), 0, 90);
            if (multiplier >= 80) {
                float diffAngle = 10 - (multiplier - 80);
                this.sw$leftOffsetMultiplier = diffAngle / 10;
                zOffset *= this.sw$leftOffsetMultiplier;
            }

//            this.sw$cameraZoom = this.sw$getMaxZoomWithOffset(xOffset, yOffset, zOffset);
//            this.move(-this.sw$cameraZoom, yOffset, zOffset);
            sw$checkCameraCollision(xOffset,  yOffset, zOffset);
            ci.cancel();
        }
    }

    // Перевіряє чи не знаходиться камера поза межами блоків і переміщує позицію камери за потреби ближче до гравця
    @Unique
    private void sw$checkCameraCollision(double xOffset, double yOffset, double zOffset) {
        // код з методу move() для підміни оригінальної позиції на позицію зі зміщенням камери
        double targetX = (double) this.forwards.x() * -xOffset + (double) this.up.x() * yOffset + (double) this.left.x() * zOffset;
        double targetY = (double) this.forwards.y() * -xOffset + (double) this.up.y() * yOffset + (double) this.left.y() * zOffset;
        double targetZ = (double) this.forwards.z() * -xOffset + (double) this.up.z() * yOffset + (double) this.left.z() * zOffset;
        Vec3 idealPos = new Vec3(this.position.x + targetX, this.position.y + targetY, this.position.z + targetZ);
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        // 2. Робимо перевірку 8 точок (як у ванілі), щоб камера не чіплялася кутами
        double minFraction = 1.0; // 1.0 означає, що шлях вільний

        for (int i = 0; i < 8; ++i) {
            float f = (float) ((i & 1) * 2 - 1) * 0.1F;
            float f1 = (float) ((i >> 1 & 1) * 2 - 1) * 0.1F;
            float f2 = (float) ((i >> 2 & 1) * 2 - 1) * 0.1F;

            Vec3 startRay = this.position.add(f, f1, f2); // від очей
            Vec3 endRay = idealPos.add(f, f1, f2); // до камери

            HitResult hitresult = this.level.clip(new ClipContext(startRay, endRay, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, this.entity));
            if (hitresult.getType() != HitResult.Type.MISS) {
                double dist = hitresult.getLocation().distanceTo(startRay);
                double totalDist = endRay.distanceTo(startRay);
                double fraction = dist / totalDist;

                if (fraction < minFraction) {
                    minFraction = fraction;
                }
            }
        }

        // Застосовуємо фінальне зміщення з урахуванням найближчої перешкоди
        // Застосовується невеликий запас minFraction * 0.95, щоб камера не входила в блоки впритул
        double finalFraction = minFraction * 0.95;
        this.sw$cameraZoom = xOffset * finalFraction;
        this.setPosition(this.position.x + targetX * finalFraction, this.position.y + targetY * finalFraction, this.position.z + targetZ * finalFraction);
    }

//    @Unique
//    private double sw$getMaxZoomWithOffset(double depth, double yOffset, double zOffset) {
//        double x0 = (double) this.forwards.x() * (double) this.up.x() * yOffset + (double) this.left.x() * zOffset;
//        double y0 = (double) this.forwards.y() * (double) this.up.y() * yOffset + (double) this.left.y() * zOffset;
//        double z0 = (double) this.forwards.z() * (double) this.up.z() * yOffset + (double) this.left.z() * zOffset;
//        Vec3 offsetPos = new Vec3(this.position.x + x0, this.position.y + y0, this.position.z + z0);
//
//        for(int i = 0; i < 8; ++i) {
//            float f = (float)((i & 1) * 2 - 1);
//            float f1 = (float)((i >> 1 & 1) * 2 - 1);
//            float f2 = (float)((i >> 2 & 1) * 2 - 1);
//            f *= 0.1F;
//            f1 *= 0.1F;
//            f2 *= 0.1F;
//            Vec3 vec3 = offsetPos.add(f, f1, f2);
//            Vec3 vec31 = new Vec3(
//                    offsetPos.x - (double) this.forwards.x() * depth + (double) f,
//                    offsetPos.y - (double) this.forwards.y() * depth + (double) f1,
//                    offsetPos.z - (double) this.forwards.z() * depth + (double) f2
//            );
//            HitResult hitresult = this.level.clip(new ClipContext(vec3, vec31, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, this.entity));
//            if (hitresult.getType() != HitResult.Type.MISS) {
//                double d0 = hitresult.getLocation().distanceTo(offsetPos);
//                if (d0 < depth) {
//                    depth = d0;
//                }
//            }
//        }
//
//        return depth;
//    }

    ///  IBetterCamera  ////////////////////////////////////////////////////////////////////////////////////////////////
    // Визначає чи потрібно робити гравця напівпрозорим
    @Unique
    public boolean sw$isPlayerTransparent(Entity player) {
        Minecraft minecraft = Minecraft.getInstance();
        boolean isThirdPerson = minecraft.options.getCameraType() == CameraType.THIRD_PERSON_BACK;
        boolean isSelfPlayer = player.equals(minecraft.player);
        return isThirdPerson && isSelfPlayer && (this.sw$getPickRangeDepth() <= 0.5F || this.sw$leftOffsetMultiplier < 0.55F);
    }

    @Unique
    public Vec3 sw$getViewVector() {
        float f = this.getXRot() * ((float) Math.PI / 180F);
        float f1 = -this.getYRot() * ((float) Math.PI / 180F);
        float f2 = Mth.cos(f1);
        float f3 = Mth.sin(f1);
        float f4 = Mth.cos(f);
        float f5 = Mth.sin(f);
        return new Vec3(f3 * f4, -f5, f2 * f4);
    }

    @Unique
    public float sw$getPickRangeDepth() {
        return (float) this.sw$cameraZoom;
    }

    @Unique
    public HitResult sw$pickWithOffset(double pickRange, boolean fluid) {
        if (this.entity == null) return null;
        // збільшує відстань на якій можна взаємодіяти з блоками чи entity з урахуванням зміщення камери
        pickRange = pickRange + this.sw$getPickRangeDepth();

        // здійснення рейкасту в напряму погляду камери
        Vec3 viewVector = this.sw$getViewVector();
        Vec3 vec32 = this.position.add(viewVector.x * pickRange, viewVector.y * pickRange, viewVector.z * pickRange);
        return this.entity.level().clip(new ClipContext(this.position, vec32, ClipContext.Block.OUTLINE, fluid ? ClipContext.Fluid.ANY : ClipContext.Fluid.NONE, this.entity));
    }
}
