package ua.zeros.softwind.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class ClientAnimations {
    /// Анімація використання BubbleGunItem
    /// Підміняє позицію руку у моделі гравця
    public static final HumanoidModel.ArmPose BUBBLE_BLOW_POSE = HumanoidModel.ArmPose.create("BUBBLE_BLOW", true /* використовувати обидві руки */, (model, livingEntity, arm) -> {
        float horizontalOffset = 0.135F;
        float verticalOffset = 0.4F;
        if (livingEntity.isShiftKeyDown()) verticalOffset -= 0.35F;
        if (arm == HumanoidArm.RIGHT) {
            model.rightArm.yRot = -horizontalOffset + model.head.yRot;
            model.rightArm.xRot = (float) (-Math.PI / 2) + model.head.xRot + verticalOffset;
        } else {
            model.leftArm.yRot = horizontalOffset + model.head.yRot;
            model.leftArm.xRot = (float) (-Math.PI / 2) + model.head.xRot + verticalOffset;
        }
    });

    public static IClientItemExtensions getAnimationBubbleGun() {
        return new IClientItemExtensions() {
            /// Позиція руку від першої особи
            @Override
            public boolean applyForgeHandTransform(PoseStack poseStack, LocalPlayer player, HumanoidArm arm, ItemStack itemStack, float partialTick, float equipProcess, float swingProcess) {
                if (player.isUsingItem() && player.getUseItem() == itemStack) {
                    //// Це копія анімації блокування мечем з combat/MixinItemInHandRenderer  //////////////////////////
                    int invert = arm == HumanoidArm.RIGHT ? 1 : -1;
                    // офсет центру, для повороту меча відносно цієї точки
                    float x = 0.63F * invert;
                    float y = -0.73F;
                    float z = -0.79F;

                    poseStack.rotateAround(Axis.XP.rotationDegrees(-97.0F), x, y, z);
                    poseStack.rotateAround(Axis.YP.rotationDegrees(29.0F * invert), x, y, z);
                    poseStack.rotateAround(Axis.ZP.rotationDegrees(87.0F * invert), x, y, z);
                }

                return false;
            }

            /// Позиція руку від третьої особи
            @Override
            public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
                if (entityLiving.isUsingItem() && entityLiving.getUseItem().getItem() == itemStack.getItem()) {
                    return BUBBLE_BLOW_POSE;
                }
                return HumanoidModel.ArmPose.ITEM; // Стандартне тримання предмета
            }
        };
    }
}
