package ua.zeros.softwind.client.screen.widget;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.util.FormattedCharSequence;

@SuppressWarnings("NullableProblems")
public class TextWidget extends AbstractWidget {

    private final Component text;

    private final float scale;
    private final int xOffset;
    private final int yOffset;

    private final boolean centered;

    public TextWidget(int x, int y, int width, int height, Component text, int xOffset, int yOffset, float scale) {
        this(x, y, width, height, text, xOffset, yOffset, scale, false);
    }

    public TextWidget(int x, int y, int width, int height, Component text, int xOffset, int yOffset, float scale,  boolean centered) {
        super(x, y, width, height, text);
        this.centered = centered;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        this.scale = scale;
        this.text = text;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int x, int y, float p_268085_) {
        Font font = Minecraft.getInstance().font;
        if (this.centered) {
            this.drawCenteredString(guiGraphics, font, this.getX() + this.xOffset, this.getY() + this.yOffset, FastColor.ARGB32.color(255, 255, 255, 255));
        } else {
            this.drawStringWithBackdrop(guiGraphics, font, this.text, this.getX() + this.xOffset, this.getY() + this.yOffset, 0, FastColor.ARGB32.color(255, 255, 255, 255));
        }
    }

    public void drawCenteredString(GuiGraphics guiGraphics, Font font, int x, int y, int color) {
        PoseStack poseStack =  guiGraphics.pose();
        poseStack.pushPose();
        poseStack.scale(this.scale, this.scale, 1);

        FormattedCharSequence formattedcharsequence = this.text.getVisualOrderText();

//        guiGraphics.drawCenteredString(font, this.text, this.getX() + this.xOffset, this.getY() + this.yOffset, FastColor.ARGB32.color(255, 255, 255, 255));
        guiGraphics.drawCenteredString(font, this.text, (int)(x / this.scale) + this.width - font.width(formattedcharsequence) / 2, (int)(y / this.scale), color);
        poseStack.popPose();
    }

    ///  Метод з minecraft 1.21.1
    public void drawStringWithBackdrop(GuiGraphics guiGraphics, Font font, Component text, int x, int y, int xOffset, int color) {
        int i = Minecraft.getInstance().options.getBackgroundColor(0.0F);
        if (i != 0) {
            guiGraphics.fill(x - 2, y - 2, x + xOffset + 2, y + 9 + 2, FastColor.ARGB32.multiply(i, color));
        }
        PoseStack poseStack =  guiGraphics.pose();
        poseStack.pushPose();
        poseStack.scale(this.scale, this.scale, 1);

        String[] lines = text.getString().split("\n");
        for (int j = 0, height = 0; j < lines.length; j++, height += 10) {
            guiGraphics.drawString(font, lines[j], (int)(x / this.scale), (int)(y / this.scale) + height, color, true);
        }
        poseStack.popPose();
    }

    // Пропускаємо взаємодію, якщо текст неінтерактивний
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) { return false; }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput p_259858_) {}
}
