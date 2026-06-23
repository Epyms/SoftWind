package ua.zeros.softwind.entity.renderer.thrown_item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Rotations;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemDisplayContext;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.projectile.ThrownRemoteDynamite;

public class ThrownDynamiteRenderer<T extends Entity & ItemSupplier> extends EntityRenderer<T> {

    private final ItemRenderer itemRenderer;
    private final float scale;
    private final boolean fullBright;

    public ThrownDynamiteRenderer(EntityRendererProvider.Context context, float scale, boolean fullBright) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
        this.scale = scale;
        this.fullBright = fullBright;
    }

    public ThrownDynamiteRenderer(EntityRendererProvider.Context context) {
        this(context, 1.0F, false);
    }

    protected int getBlockLightLevel(@NotNull T entity, @NotNull BlockPos blockPos) {
        return this.fullBright ? 15 : super.getBlockLightLevel(entity, blockPos);
    }

    public void render(T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int p_116090_) {
        if (entity.tickCount >= 2 || !(this.entityRenderDispatcher.camera.getEntity().distanceToSqr(entity) < 12.25D)) {
            poseStack.pushPose();
            poseStack.translate(0.0D, 0.12, 0.0D);
            poseStack.scale(this.scale, this.scale, this.scale);

            boolean customRotation = false;
            if (entity instanceof ThrownRemoteDynamite thrownRemoteDynamite) {
                if (thrownRemoteDynamite.isAttachedToBlock()) {
                    Rotations rotations = thrownRemoteDynamite.getRotations();
                    // якщо предмет лежить на землі, то перемістити його трішки ближче до неї
                    if (rotations.getX() > 0) {
                        poseStack.translate(0.0D, -0.11, 0.0D);
                    }
                    poseStack.mulPose(Axis.YP.rotationDegrees(rotations.getY()));
                    poseStack.mulPose(Axis.XP.rotationDegrees(rotations.getX()));
                    customRotation = true;
                }
            }

            if (!customRotation) {
                poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
                poseStack.mulPose(Axis.XP.rotationDegrees(0));
            }

            this.itemRenderer.renderStatic(entity.getItem(), ItemDisplayContext.GROUND, p_116090_, OverlayTexture.NO_OVERLAY, poseStack, multiBufferSource, entity.level(), entity.getId());
            poseStack.popPose();
            super.render(entity, entityYaw, partialTicks, poseStack, multiBufferSource, p_116090_);
        }
    }

    public @NotNull ResourceLocation getTextureLocation(@NotNull Entity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }

}
