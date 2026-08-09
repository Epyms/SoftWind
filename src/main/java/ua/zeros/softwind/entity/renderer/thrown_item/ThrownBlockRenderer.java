package ua.zeros.softwind.entity.renderer.thrown_item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.projectile.ItemSupplier;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.projectile.ThrownBlockProjectile;

public class ThrownBlockRenderer<T extends ThrownBlockProjectile & ItemSupplier> extends EntityRenderer<T> {
    private final BlockRenderDispatcher blockRenderDispatcher;

    public ThrownBlockRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.blockRenderDispatcher = context.getBlockRenderDispatcher();
    }

    public void render(T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int light) {
        if (entity.tickCount >= 2 || !(this.entityRenderDispatcher.camera.getEntity().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();

            float yaw = Mth.lerp(partialTicks, entity.yRotO, entity.getYRot());
            float pitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
            poseStack.mulPose(Axis.YP.rotationDegrees(yaw - 90.0F));   // -90 градусів від yaw, повертає у напрямку польоту
            poseStack.mulPose(Axis.ZP.rotationDegrees(pitch - 90.0F)); // -90 градусів від pitch, повертає снаряд вертикально напряму стрільби
            poseStack.translate(-0.5F, -0.5F, -0.5F);

            this.blockRenderDispatcher.renderSingleBlock(entity.getBlockStateToRender(), poseStack, multiBufferSource, light, OverlayTexture.NO_OVERLAY);
            super.render(entity, entityYaw, partialTicks, poseStack, multiBufferSource, light);
            poseStack.popPose();
        }
    }

    public @NotNull ResourceLocation getTextureLocation(@NotNull ThrownBlockProjectile entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
