package ua.zeros.softwind.entity.renderer;

import com.google.common.collect.ImmutableMap;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.entity.SwModelLayers;
import ua.zeros.softwind.entity.SwSheets;
import ua.zeros.softwind.server.SwWoodType;

import java.util.Map;

@SuppressWarnings("CodeBlock2Expr")
public class ModHangingSignRenderer extends ModSignRenderer {
    private static final Vec3 TEXT_OFFSET = new Vec3(0.0D, -0.32F, 0.073F);
    private final Map<WoodType, HangingSignRenderer.HangingSignModel> hangingSignModels;

    public ModHangingSignRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
        this.hangingSignModels = SwWoodType.values().collect(ImmutableMap.toImmutableMap((woodType) -> {
            return woodType;
        }, (woodType) -> {
            return new HangingSignRenderer.HangingSignModel(context.bakeLayer(SwModelLayers.createHangingSignModelName(woodType)));
        }));
    }

    public float getSignModelRenderScale() {
        return 1.0F;
    }

    public float getSignTextRenderScale() {
        return 0.9F;
    }

    public void render(SignBlockEntity signBlockEntity, float p_249273_, PoseStack poseStack, MultiBufferSource multiBufferSource, int p_249035_, int p_252030_) {
        BlockState blockstate = signBlockEntity.getBlockState();
        SignBlock signblock = (SignBlock)blockstate.getBlock();
        WoodType woodtype = SignBlock.getWoodType(signblock);
        HangingSignRenderer.HangingSignModel hangingsignrenderer$hangingsignmodel = this.hangingSignModels.get(woodtype);
        hangingsignrenderer$hangingsignmodel.evaluateVisibleParts(blockstate);
        this.renderSignWithText(signBlockEntity, poseStack, multiBufferSource, p_249035_, p_252030_, blockstate, signblock, woodtype, hangingsignrenderer$hangingsignmodel);
    }

    void translateSign(PoseStack poseStack, float p_277917_, BlockState blockState) {
        poseStack.translate(0.5D, 0.9375D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(p_277917_));
        poseStack.translate(0.0F, -0.3125F, 0.0F);
    }

    void renderSignModel(PoseStack poseStack, int p_249874_, int p_249794_, Model model, VertexConsumer vertexConsumer) {
        HangingSignRenderer.HangingSignModel hangingsignrenderer$hangingsignmodel = (HangingSignRenderer.HangingSignModel)model;
        hangingsignrenderer$hangingsignmodel.root.render(poseStack, vertexConsumer, p_249874_, p_249794_);
    }

    // Повертає матеріал з namespace моду
    Material getSignMaterial(WoodType woodType) {
        return SwSheets.getHangingSignMaterial(woodType);
    }

    Vec3 getTextOffset() {
        return TEXT_OFFSET;
    }
}
