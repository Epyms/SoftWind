package ua.zeros.softwind.changer.mobs.model.vanilla.wandering_trader;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.npc.WanderingTrader;
import org.jetbrains.annotations.NotNull;

public class WanderingTraderEyeLayer extends RenderLayer<WanderingTrader, ModWanderingTraderModel<WanderingTrader>> {
    private static final ResourceLocation EYE_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/wandering_trader_eye.png");

    public WanderingTraderEyeLayer(RenderLayerParent<WanderingTrader, ModWanderingTraderModel<WanderingTrader>> layerParent) {
        super(layerParent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int packedLight, WanderingTrader wanderingTrader, float p_117353_, float p_117354_, float p_117355_, float p_117356_, float p_117357_, float p_117358_) {
        if (!wanderingTrader.isInvisible() && wanderingTrader instanceof NeutralMob neutralMob && neutralMob.isAngry()) {
            VertexConsumer vertexconsumer = multiBufferSource.getBuffer(RenderType.entityCutoutNoCull(EYE_LOCATION));
            this.getParentModel().renderToBuffer(poseStack, vertexconsumer, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        }
    }
}