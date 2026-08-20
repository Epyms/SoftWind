package ua.zeros.softwind.mixin.minecraft.entity.render;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.SkullBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.block.EndermanHeadBlock;
import ua.zeros.softwind.entity.renderer.EndermanHeadRenderer;
import ua.zeros.softwind.item.HatItem;

// Вимикає рендер предмета на голові, якщо це селянська шапочка, також додано рендер голови ендермена
@Mixin(CustomHeadLayer.class)
public class MixinCustomHeadLayer {

    @Redirect(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"))
    public boolean render(ItemStack itemStack) {
        return itemStack.isEmpty() || itemStack.getItem() instanceof HatItem;
    }

    @Redirect(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/SkullBlockRenderer;getRenderType(Lnet/minecraft/world/level/block/SkullBlock$Type;Lcom/mojang/authlib/GameProfile;)Lnet/minecraft/client/renderer/RenderType;"))
    public RenderType replaceModel(SkullBlock.Type headType, GameProfile gameProfile) {
        return headType == EndermanHeadBlock.SwTypes.ENDERMAN ? EndermanHeadRenderer.getRenderType(false) : SkullBlockRenderer.getRenderType(headType, gameProfile);
    }

    @Redirect(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/SkullBlockRenderer;renderSkull(Lnet/minecraft/core/Direction;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/SkullModelBase;Lnet/minecraft/client/renderer/RenderType;)V"))
    public void renderSkull(Direction direction, float p_173665_, float p_173666_, PoseStack poseStack, MultiBufferSource bufferSource, int p_173669_, SkullModelBase skullModelBase, RenderType renderType) {
        if (skullModelBase == null) {
            EndermanHeadRenderer.renderSkull(direction,  p_173665_, p_173666_, poseStack, bufferSource, p_173669_, EndermanHeadRenderer.getHeadModel(), false);
        } else {
            SkullBlockRenderer.renderSkull(direction,  p_173665_, p_173666_, poseStack, bufferSource, p_173669_, skullModelBase, renderType);
        }
    }
}
