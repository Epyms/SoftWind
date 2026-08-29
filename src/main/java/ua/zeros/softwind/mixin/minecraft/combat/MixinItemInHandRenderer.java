package ua.zeros.softwind.mixin.minecraft.combat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Додає анімацію блокування для меча
@Mixin(ItemInHandRenderer.class)
public class MixinItemInHandRenderer {
    @Inject(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getUseAnimation()Lnet/minecraft/world/item/UseAnim;"))
    private void renderArmWithItem(AbstractClientPlayer abstractClientPlayer, float p_109373_, float p_109374_, InteractionHand interactionHand, float p_109376_, ItemStack itemStack, float p_109378_, PoseStack poseStack, MultiBufferSource multiBufferSource, int p_109381_, CallbackInfo ci) {
        UseAnim useAnim = itemStack.getUseAnimation();
        if (useAnim == UseAnim.BLOCK) {
            boolean flag = interactionHand == InteractionHand.MAIN_HAND;
            HumanoidArm humanoidarm = flag ? abstractClientPlayer.getMainArm() : abstractClientPlayer.getMainArm().getOpposite();
            boolean armSide = humanoidarm == HumanoidArm.RIGHT;

            // офсет центру, для повороту меча відносно цієї точки
            float x = armSide ? 0.63F : -0.63F;
            float y = -0.73F;
            float z = -0.79F;

            poseStack.rotateAround(Axis.XP.rotationDegrees(-97.0F), x, y, z);
            poseStack.rotateAround(Axis.YP.rotationDegrees(armSide ? 29.0F : -29.0F), x, y, z);
            poseStack.rotateAround(Axis.ZP.rotationDegrees(armSide ? 87.0F : -87.0F), x, y, z);

//            poseStack.translate(0, 0, Config.DOUBLE_4.get());
//            poseStack.rotateAround(Axis.XP.rotationDegrees(Config.DOUBLE_1.get().floatValue()), Config.FLOAT_1.get().floatValue(), Config.FLOAT_2.get().floatValue(), Config.FLOAT_3.get().floatValue() + Config.DOUBLE_4.get().floatValue());
//            poseStack.rotateAround(Axis.YP.rotationDegrees(Config.DOUBLE_2.get().floatValue()), Config.FLOAT_1.get().floatValue(), Config.FLOAT_2.get().floatValue(), Config.FLOAT_3.get().floatValue() + Config.DOUBLE_4.get().floatValue());
//            poseStack.rotateAround(Axis.ZP.rotationDegrees(Config.DOUBLE_3.get().floatValue()), Config.FLOAT_1.get().floatValue(), Config.FLOAT_2.get().floatValue(), Config.FLOAT_3.get().floatValue() + Config.DOUBLE_4.get().floatValue());
//            renderDot(abstractClientPlayer, poseStack, multiBufferSource,  Config.FLOAT_1.get().floatValue(), Config.FLOAT_2.get().floatValue(), Config.FLOAT_3.get().floatValue() + Config.DOUBLE_4.get().floatValue(), p_109381_ );
        }
    }

    // Для рендера точки навколо якої обертається меч
//    @Shadow
//    public void renderItem(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, boolean p_270203_, PoseStack poseStack, MultiBufferSource multiBufferSource, int p_270103_) {}
//
//    private void renderDot( AbstractClientPlayer abstractClientPlayer, PoseStack poseStack, MultiBufferSource bufferSource, double x, double y, double z, int p_109381_) {
//        poseStack.pushPose();
//        poseStack.translate(x, y, z); // x:  0.63, y: -0.70, z:  0.73 // -0.79
//        this.renderItem(abstractClientPlayer, Items.OAK_BUTTON.getDefaultInstance(), ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, false, poseStack, bufferSource, p_109381_);
//        poseStack.popPose();
//    }

}
