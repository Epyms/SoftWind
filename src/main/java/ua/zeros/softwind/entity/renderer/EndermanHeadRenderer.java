package ua.zeros.softwind.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RotationSegment;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.block.EndermaWallHeadBlock;
import ua.zeros.softwind.entity.SwModelLayers;
import ua.zeros.softwind.entity.block.EndermanHeadEntity;
import ua.zeros.softwind.entity.layers.models.EndermanHeadModel;

import javax.annotation.Nullable;

public class EndermanHeadRenderer implements BlockEntityRenderer<EndermanHeadEntity> {
    public static final ResourceLocation ENDERMAN_HEAD = ResourceLocation.withDefaultNamespace("textures/entity/enderman/enderman.png");
    public static final ResourceLocation ENDERMAN_HEAD_EYES = ResourceLocation.withDefaultNamespace("textures/entity/enderman/enderman_eyes.png");
    private static EndermanHeadModel endermanHeadModel;

    public EndermanHeadRenderer(BlockEntityRendererProvider.Context context) {
        endermanHeadModel = new EndermanHeadModel(context.bakeLayer(SwModelLayers.ENDERMAN_HEAD));
    }


    @Override
    public void render(EndermanHeadEntity endermanHeadEntity, float deltaTime, @NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int packedLight, int p_112312_) {
//        float animation = endermanHeadEntity.getAnimation(deltaTime);
        float animation = 1F;
        BlockState blockstate = endermanHeadEntity.getBlockState();
        boolean isWallBlock = blockstate.getBlock() instanceof EndermaWallHeadBlock;
        Direction direction = isWallBlock ? blockstate.getValue(EndermaWallHeadBlock.FACING) : null;
        int dir = isWallBlock ? RotationSegment.convertToSegment(direction.getOpposite()) : blockstate.getValue(SkullBlock.ROTATION);
        float angle = RotationSegment.convertToDegrees(dir);

        renderSkull(direction, angle, animation, poseStack, multiBufferSource, packedLight, endermanHeadModel, endermanHeadEntity.isCreepy());
    }

    public static void renderSkull(@Nullable Direction direction, float p_173665_, float animation, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, EndermanHeadModel endermanHeadModel, boolean creepy) {
        poseStack.pushPose();
        if (direction == null) {
            poseStack.translate(0.5F, 0.0F, 0.5F);
        } else {
            poseStack.translate(0.5F - (float)direction.getStepX() * 0.25F, 0.25F, 0.5F - (float)direction.getStepZ() * 0.25F);
        }

        RenderType rendertype = getRenderType(false);
        RenderType rendertypeEyes = getRenderType(true);
        endermanHeadModel.setupAnim(animation, p_173665_, 0.0F);
        endermanHeadModel.creepy = creepy;
        poseStack.scale(-1.0F, -1.0F, 1.0F);

        VertexConsumer vertexconsumer = multiBufferSource.getBuffer(rendertype);
        endermanHeadModel.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        VertexConsumer vertexconsumerEyes = multiBufferSource.getBuffer(rendertypeEyes);
        endermanHeadModel.renderToBuffer(poseStack, vertexconsumerEyes, 255, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

        poseStack.popPose();
    }

    public static EndermanHeadModel getHeadModel() {
        return endermanHeadModel;
    }

    public static RenderType getRenderType(boolean eyes) {
        return RenderType.entityCutoutNoCullZOffset(eyes ? ENDERMAN_HEAD_EYES : ENDERMAN_HEAD);
    }
}
