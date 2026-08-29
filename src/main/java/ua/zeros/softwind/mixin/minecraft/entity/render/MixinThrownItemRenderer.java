package ua.zeros.softwind.mixin.minecraft.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.FlatModelUtil;

/// Заміна рендера на пласкі предмети
@Mixin(ThrownItemRenderer.class)
public abstract class MixinThrownItemRenderer<T extends Entity & ItemSupplier> extends EntityRenderer<T> {
    protected MixinThrownItemRenderer(EntityRendererProvider.Context context) { super(context); }

    @Shadow @Final private ItemRenderer itemRenderer;
    @Shadow @Final private float scale;

    @Inject(method = "render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At("HEAD"), cancellable = true)
    public void render(T entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, CallbackInfo ci) {
        if (entity.tickCount >= 2 || !(this.entityRenderDispatcher.camera.getEntity().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();
            poseStack.scale(this.scale, this.scale, this.scale);
            ItemStack itemStack = entity.getItem();
            BakedModel bakedmodel = FlatModelUtil.replaceModel(this.itemRenderer, itemStack, entity.level(), null, entity.getId());
            FlatModelUtil.makeBillboardIfNeed(null, poseStack, bakedmodel, true);
            this.itemRenderer.render(itemStack, ItemDisplayContext.GROUND, false, poseStack, multiBufferSource, packedLight, OverlayTexture.NO_OVERLAY, bakedmodel);
            poseStack.popPose();
            super.render(entity, entityYaw, partialTicks, poseStack, multiBufferSource, packedLight);
        }
        ci.cancel();
    }
}
