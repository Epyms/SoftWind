package ua.zeros.softwind.mixin.minecraft.entity.render.layers;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.Config;

/// Фарбує броню у червоний колір коли моб отримує шкоду
@Mixin(HumanoidArmorLayer.class)
public abstract class MixinHumanoidArmorLayer<T extends LivingEntity> {

    @Shadow
    protected abstract void renderModel(PoseStack p_289664_, MultiBufferSource p_289689_, int p_289681_, ArmorItem p_289650_, Model p_289658_, boolean p_289668_, float p_289678_, float p_289674_, float p_289693_, ResourceLocation armorResource);

    @Redirect(method = "renderArmorPiece", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;Lnet/minecraft/client/model/Model;ZFFFLnet/minecraft/resources/ResourceLocation;)V"))
    private void renderArmorPiece(HumanoidArmorLayer instance, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, ArmorItem armorItem, Model model, boolean p_289668_, float red, float green, float blue, ResourceLocation armorResource, @Local(argsOnly = true) T entity) {
        if (Config.PAINT_ARMOR_RED_WHEN_ENTITY_HURT.get()) {
            // Отримання оверлея для червоного кольору згідно часу який минув від отримання шкоди
            int overlay = OverlayTexture.pack(OverlayTexture.u(0.0F), OverlayTexture.v(entity.hurtTime > 0 || entity.deathTime > 0));
            // замінено armorCutoutNoCull на entityCutoutNoCull з підтримкою червоного оверлея
            VertexConsumer vertexconsumer = multiBufferSource.getBuffer(RenderType.entityCutoutNoCull(armorResource));
            model.renderToBuffer(poseStack, vertexconsumer, packedLight, overlay, red, green, blue, 1.0F);
        } else {
            this.renderModel(poseStack, multiBufferSource, packedLight, armorItem, model, p_289668_, red, green, blue, armorResource);
        }
    }
}
