package ua.zeros.softwind.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.BeeModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.animal.Bee;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.interfaces.IBeePride;

public class BeePrideLayer extends RenderLayer<Bee, BeeModel<Bee>> {
    public BeePrideLayer(RenderLayerParent<Bee, BeeModel<Bee>> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource bufferSource, int p_117351_, @NotNull Bee bee, float p_117353_, float p_117354_, float p_117355_, float p_117356_, float p_117357_, float p_117358_) {
        if (bee instanceof IBeePride iBeePride) {
            if (!iBeePride.sw$getVariant().isEmpty()) {
                renderColoredCutoutModel(this.getParentModel(), iBeePride.sw$getVariant().getTexture(), poseStack, bufferSource, p_117351_, bee, 1.0F, 1.0F, 1.0F);
            }
        }
    }
}
