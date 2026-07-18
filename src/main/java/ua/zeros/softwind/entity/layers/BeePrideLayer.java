package ua.zeros.softwind.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.BeeModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Bee;
import ua.zeros.softwind.SoftWind;

public class BeePrideLayer extends RenderLayer<Bee, BeeModel<Bee>> {
    private static final ResourceLocation PRIDE = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/bee/pride.png");

    public BeePrideLayer(RenderLayerParent<Bee, BeeModel<Bee>> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int p_117351_, Bee bee, float p_117353_, float p_117354_, float p_117355_, float p_117356_, float p_117357_, float p_117358_) {
        renderColoredCutoutModel(this.getParentModel(), PRIDE, poseStack, bufferSource, p_117351_, bee, 1.0F, 1.0F, 1.0F);
    }
}
