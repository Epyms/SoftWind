package ua.zeros.softwind.mixin.minecraft.entity.render.layers;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HorseModel;
import net.minecraft.client.renderer.entity.layers.HorseArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.animal.horse.Horse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.Config;

/// Фарбує броню коня у червоний колір коли він отримує шкоду
@Mixin(HorseArmorLayer.class)
public class MixinHorseArmorLayer {
    @Redirect(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/horse/Horse;FFFFFF)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/model/HorseModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;IIFFFF)V"))
    public void render(HorseModel instance, PoseStack poseStack, VertexConsumer vertexConsumer, int i1, int i2, float v1, float v2, float v3, float v4, @Local(argsOnly = true) Horse horse) {
        int overlay;
        if (Config.PAINT_ARMOR_RED_WHEN_ENTITY_HURT.get()) {
            overlay = OverlayTexture.pack(OverlayTexture.u(0.0F), OverlayTexture.v(horse.hurtTime > 0 || horse.deathTime > 0));
        } else {
            overlay = OverlayTexture.NO_OVERLAY;
        }
        instance.renderToBuffer(poseStack, vertexConsumer, i1, overlay, v1, v2, v3, v4);
    }
}
