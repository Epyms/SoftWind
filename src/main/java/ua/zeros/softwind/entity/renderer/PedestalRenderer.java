package ua.zeros.softwind.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.client.FlatModelUtil;
import ua.zeros.softwind.entity.block.PedestalBlockEntity;

public class PedestalRenderer implements BlockEntityRenderer<PedestalBlockEntity> {
    private final ItemRenderer itemRenderer;

    public PedestalRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
    }

    @SuppressWarnings("DataFlowIssue")
    @Override
    public void render(PedestalBlockEntity pedestalBlockEntity, float deltaTime, @NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int light, int ttt) {
        if (!pedestalBlockEntity.haveItem()) return;

        ItemStack itemStack = pedestalBlockEntity.getItem();
        poseStack.pushPose();
        poseStack.translate(0.5F, 1.3F, 0.5F);
        poseStack.scale(1.25F, 1.25F, 1.25F);

        float spinAngle = this.getSpin(pedestalBlockEntity.getLevel().getGameTime(), deltaTime);

        BakedModel bakedmodel;
        if (Config.FLAT_ITEM_ON_PEDESTAL.get()) {
            bakedmodel = FlatModelUtil.replaceModel(this.itemRenderer, itemStack, pedestalBlockEntity.getLevel(), null, (int) pedestalBlockEntity.getBlockPos().asLong());
            FlatModelUtil.makeBillboardIfNeed(null, poseStack, bakedmodel);
            if (FlatModelUtil.isFlatModel(bakedmodel)) {
                float bobingSpeed = 0.1F;
                float bobingAmplitude = 0.06F;
                poseStack.translate(0.0F, 0.126F + Mth.sin((pedestalBlockEntity.getLevel().getGameTime() + deltaTime) * bobingSpeed) * bobingAmplitude, 0.0F); // Трішки припіднімає пласкі предмети, бо вони чомусь занизько
            } else {
                poseStack.mulPose(Axis.YP.rotation(spinAngle));
            }
        } else {
            poseStack.mulPose(Axis.YP.rotation(spinAngle));
            bakedmodel = this.itemRenderer.getModel(itemStack, pedestalBlockEntity.getLevel(), null, (int) pedestalBlockEntity.getBlockPos().asLong());
        }

        // Відцентровує трішки блоки по висоті відносно інших предметів
//        if (!FlatModelUtil.isFlatModel(bakedmodel) && Config.BOOL_1.get() && itemStack.getItem() instanceof BlockItem) {
//            poseStack.translate(0.0F, -0.08F, 0.0F);
//        }

        // Новий чистий буфер, без накладання прогресу ламання блоку
        MultiBufferSource uncrackedBuffer = Minecraft.getInstance().renderBuffers().bufferSource();

        this.itemRenderer.render(itemStack, ItemDisplayContext.GROUND, false, poseStack, uncrackedBuffer, light, OverlayTexture.NO_OVERLAY, bakedmodel);
        poseStack.popPose();
    }

    public float getSpin(long age, float deltaTime) {
        return ((float)age + deltaTime) / 20.0F;
    }
}
