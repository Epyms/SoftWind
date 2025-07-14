package ua.zeros.softwind.client.screen.widget;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class SimpleImageButton extends ImageButton {

    private static final int HOVER_SCALE = 4;

    public SimpleImageButton(int x, int y, int width, int height, ResourceLocation resourceLocation, OnPress onPress) {
        super(x, y, width, height, 0, 0, 0, resourceLocation, width, height, onPress);
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int p_281473_, int p_283021_, float p_282518_) {
        int x = getX();
        int y = getY();
        int width = this.width;
        int height = this.height;

        if (this.isHovered) {
            x -= HOVER_SCALE / 2;
            y -= HOVER_SCALE / 2;
            width += HOVER_SCALE;
            height += HOVER_SCALE;
        }
        this.renderTexture(guiGraphics, this.resourceLocation, x, y, this.xTexStart, this.yTexStart, this.yDiffTex, width, height, width, height);
    }
}
