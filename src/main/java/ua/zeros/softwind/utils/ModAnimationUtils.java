package ua.zeros.softwind.utils;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import static net.minecraft.client.model.AnimationUtils.bobArms;

public class ModAnimationUtils {

    public static void animateZombieArmsWithDoorShield(ModelPart leftArm, ModelPart rightArm, boolean isAggressive, float attackTime, float p_102107_) {
        float f = Mth.sin(attackTime * (float)Math.PI);
        float f1 = Mth.sin((1.0F - (1.0F - attackTime) * (1.0F - attackTime)) * (float)Math.PI);
        rightArm.xRot = -(float)Math.PI / (isAggressive ? 1.5F : 2.25F);
        rightArm.xRot -= f * 1.2F - f1 * 0.4F;
        bobArms(rightArm, leftArm, p_102107_);

        rightArm.yRot = 0.0F;
        rightArm.zRot = 0.0F;
        leftArm.yRot = 0.0F;
        leftArm.xRot = rightArm.xRot;
        leftArm.zRot = 0.0F;
    }
}
