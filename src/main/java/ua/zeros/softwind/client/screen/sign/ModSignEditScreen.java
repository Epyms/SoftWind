package ua.zeros.softwind.client.screen.sign;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModSheets;

import javax.annotation.Nullable;

@SuppressWarnings({"NullableProblems", "DataFlowIssue"})
public class ModSignEditScreen extends SignEditScreen {

    @Nullable
    private SignRenderer.SignModel signModel;

    public ModSignEditScreen(SignBlockEntity p_277919_, boolean p_277579_, boolean p_277693_) {
        super(p_277919_, p_277579_, p_277693_);
    }

    protected void init() {
        super.init();
        this.signModel = SignRenderer.createSignModel(this.minecraft.getEntityModels(), this.woodType);
    }

    protected void renderSignBackground(GuiGraphics guiGraphics, BlockState blockState) {
        if (this.signModel != null) {
            boolean flag = blockState.getBlock() instanceof StandingSignBlock;
            guiGraphics.pose().translate(0.0F, 31.0F, 0.0F);
            guiGraphics.pose().scale(62.500004F, 62.500004F, -62.500004F);
            Material material = ModSheets.getSignMaterial(this.woodType);
            VertexConsumer vertexconsumer = material.buffer(guiGraphics.bufferSource(), this.signModel::renderType);
            this.signModel.stick.visible = flag;
            this.signModel.root.render(guiGraphics.pose(), vertexconsumer, 15728880, OverlayTexture.NO_OVERLAY);
        }
    }
}
