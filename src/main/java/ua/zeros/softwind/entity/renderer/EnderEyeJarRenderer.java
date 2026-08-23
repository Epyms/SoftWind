package ua.zeros.softwind.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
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
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.client.FlatModelUtil;
import ua.zeros.softwind.entity.block.EnderEyeJarEntity;

public class EnderEyeJarRenderer implements BlockEntityRenderer<EnderEyeJarEntity> {
    private final ItemRenderer itemRenderer;
    private final ItemStack eyeStack = new ItemStack(Items.ENDER_EYE);

    public EnderEyeJarRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(EnderEyeJarEntity enderEyeJarEntity, float deltaTime, @NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int packedLight, int p_112312_) {
        poseStack.pushPose();
        float bobingSpeed = 0.1F;
        float bobingAmplitude = 0.06F;
        poseStack.translate(0.5D, 0.3D + Mth.sin((enderEyeJarEntity.getLevel().getGameTime() + deltaTime  / 10.0F) * bobingSpeed) * bobingAmplitude, 0.5D);

        // Новий чистий буфер, без накладання прогресу ламання блоку
        MultiBufferSource uncrackedBuffer = Minecraft.getInstance().renderBuffers().bufferSource();

        BakedModel bakedmodel = FlatModelUtil.replaceModel(this.itemRenderer, this.eyeStack, enderEyeJarEntity.getLevel(), null, (int) enderEyeJarEntity.getBlockPos().asLong());
        FlatModelUtil.makeBillboardIfNeed(null, poseStack, bakedmodel, true);
        this.itemRenderer.render(this.eyeStack, ItemDisplayContext.GROUND, false, poseStack, uncrackedBuffer, packedLight, OverlayTexture.NO_OVERLAY, bakedmodel);
        poseStack.popPose();
    }
}
