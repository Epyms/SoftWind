package ua.zeros.softwind.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.entityType.GlassItemFrame;

@SuppressWarnings({"NullableProblems", "deprecation"})
public class GlassItemFrameRenderer<T extends GlassItemFrame> extends EntityRenderer<T> {
    private static final ModelResourceLocation FRAME_LOCATION = new ModelResourceLocation(SoftWind.MODID, "glass_item_frame", "map=false");
    private static final ModelResourceLocation GLOW_FRAME_LOCATION = new ModelResourceLocation(SoftWind.MODID, "glow_glass_item_frame", "map=false");

    private final ItemRenderer itemRenderer;
    private final BlockRenderDispatcher blockRenderer;

    public GlassItemFrameRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    protected int getBlockLightLevel(T entity, BlockPos blockPos) {
        return entity.getType() == ModEntityType.GLOW_GLASS_ITEM_FRAME.get() ? Math.max(5, super.getBlockLightLevel(entity, blockPos)) : super.getBlockLightLevel(entity, blockPos);
    }

    public void render(T entity, float p_115077_, float p_115078_, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight) {
        super.render(entity, p_115077_, p_115078_, poseStack, multiBufferSource, packedLight);
        poseStack.pushPose();
        Direction direction = entity.getDirection();
        Vec3 vec3 = this.getRenderOffset(entity, p_115078_);
        poseStack.translate(-vec3.x(), -vec3.y(), -vec3.z());
        poseStack.translate((double)direction.getStepX() * 0.46875D, (double)direction.getStepY() * 0.46875D, (double)direction.getStepZ() * 0.46875D);
        poseStack.mulPose(Axis.XP.rotationDegrees(entity.getXRot()));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entity.getYRot()));
        boolean flag = entity.isInvisible();
        ItemStack itemstack = entity.getItem();
        if (!flag && itemstack.isEmpty()) {
            ModelManager modelmanager = this.blockRenderer.getBlockModelShaper().getModelManager();
            ModelResourceLocation modelresourcelocation = this.getFrameModelResourceLoc(entity);
            poseStack.pushPose();
            poseStack.translate(-0.5F, -0.5F, -0.5F);

            this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), multiBufferSource.getBuffer(Sheets.cutoutBlockSheet()), null, modelmanager.getModel(modelresourcelocation), 1.0F, 1.0F, 1.0F, packedLight, OverlayTexture.NO_OVERLAY);
//            this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), multiBufferSource.getBuffer(Sheets.solidBlockSheet()), null, modelmanager.getModel(modelresourcelocation), 1.0F, 1.0F, 1.0F, packedLight, OverlayTexture.NO_OVERLAY);
            poseStack.popPose();
        }

        if (!itemstack.isEmpty()) {
            MapItemSavedData mapitemsaveddata = MapItem.getSavedData(itemstack, entity.level());
            if (flag) {
                poseStack.translate(0.0F, 0.0F, 0.5F);
            } else {
                poseStack.translate(0.0F, 0.0F, 0.4375F);
            }

            int j = mapitemsaveddata != null ? entity.getRotation() % 4 * 2 : entity.getRotation();
            poseStack.mulPose(Axis.ZP.rotationDegrees((float)j * 360.0F / 8.0F));

            if (mapitemsaveddata != null && entity.getFramedMapId().isPresent()) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
                poseStack.scale(0.0078125F, 0.0078125F, 0.0078125F);
                poseStack.translate(-64.0F, -64.0F, 0.0F);
                poseStack.translate(0.0F, 0.0F, -1.0F);
                int i = this.getLightVal(entity, 15728850, packedLight);
                Minecraft.getInstance().gameRenderer.getMapRenderer().render(poseStack, multiBufferSource, entity.getFramedMapId().getAsInt(), mapitemsaveddata, true, i);
            } else {
                int k = this.getLightVal(entity, 15728880, packedLight);
                poseStack.scale(0.75F , 0.75F, 0.75F);
                this.itemRenderer.renderStatic(itemstack, ItemDisplayContext.FIXED, k, OverlayTexture.NO_OVERLAY, poseStack, multiBufferSource, entity.level(), entity.getId());
            }

        }

        poseStack.popPose();
    }

    private int getLightVal(T entity, int p_174210_, int p_174211_) {
        return entity.getType() == ModEntityType.GLOW_GLASS_ITEM_FRAME.get() ? p_174210_ : p_174211_;
    }

    private ModelResourceLocation getFrameModelResourceLoc(T entity) {
        boolean flag = entity.getType() == ModEntityType.GLOW_GLASS_ITEM_FRAME.get();
        return flag ? GLOW_FRAME_LOCATION : FRAME_LOCATION;
    }

    public Vec3 getRenderOffset(T entity, float p_115074_) {
        return new Vec3(((float)entity.getDirection().getStepX() * 0.3F), -0.25D, ((float)entity.getDirection().getStepZ() * 0.3F));
    }

    public ResourceLocation getTextureLocation(T entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }

    protected boolean shouldShowName(T entity) {
        if (Minecraft.renderNames() && !entity.getItem().isEmpty() && entity.getItem().hasCustomHoverName() && this.entityRenderDispatcher.crosshairPickEntity == entity) {
            double d0 = this.entityRenderDispatcher.distanceToSqr(entity);
            float f = entity.isDiscrete() ? 32.0F : 64.0F;
            return d0 < (double)(f * f);
        } else {
            return false;
        }
    }

    protected void renderNameTag(T entity, Component component, PoseStack poseStack, MultiBufferSource multiBufferSource, int p_115087_) {
        super.renderNameTag(entity, entity.getItem().getHoverName(), poseStack, multiBufferSource, p_115087_);
    }
}
