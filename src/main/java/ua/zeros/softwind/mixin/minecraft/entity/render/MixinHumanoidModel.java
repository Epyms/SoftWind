package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Giant;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Змінює швидкість та амплітуду анімації ніг гіганта
@Mixin(HumanoidModel.class)
public class MixinHumanoidModel<T extends LivingEntity> {

    @Shadow public float swimAmount;
    @Shadow @Final public ModelPart leftLeg;
    @Shadow @Final public ModelPart rightLeg;

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    public void setupAnimEnd(T entity, float p_102867_, float p_102868_, float p_102869_, float p_102870_, float p_102871_, CallbackInfo ci) {
        if (entity instanceof Giant) {
            float f2 = 1.0F;
            if (entity.getFallFlyingTicks() > 4) {
                f2 = (float)entity.getDeltaMovement().lengthSqr();
                f2 /= 0.2F;
                f2 *= f2 * f2;
            }

            if (f2 < 1.0F) {
                f2 = 1.0F;
            }

            float steepAngleMultiplier = 0.3f;
            float steepSpeedMultiplier = 0.5f;

            this.rightLeg.xRot = Mth.cos(p_102867_ * 0.6662F * steepSpeedMultiplier) * 1.4F * (p_102868_ * steepAngleMultiplier) / f2;
            this.leftLeg.xRot = Mth.cos(p_102867_ * 0.6662F * steepSpeedMultiplier + (float)Math.PI) * 1.4F * (p_102868_ * steepAngleMultiplier) / f2;

//            this.rightLeg.xRot = Mth.cos(p_102867_ * 0.6662F * Config.FLOAT_1.get().floatValue()) * 1.4F * (p_102868_ * Config.MINI_DOUBLE.get().floatValue()) / f2;
//            this.leftLeg.xRot = Mth.cos(p_102867_ * 0.6662F * Config.FLOAT_1.get().floatValue() + (float)Math.PI) * 1.4F * (p_102868_ * Config.MINI_DOUBLE.get().floatValue()) / f2;

            this.leftLeg.xRot = Mth.lerp(this.swimAmount, this.leftLeg.xRot, 0.3F * Mth.cos(p_102867_ * 0.33333334F + (float)Math.PI));
            this.rightLeg.xRot = Mth.lerp(this.swimAmount, this.rightLeg.xRot, 0.3F * Mth.cos(p_102867_ * 0.33333334F));
        }
    }
}
