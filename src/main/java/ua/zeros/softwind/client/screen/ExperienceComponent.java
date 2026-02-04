package ua.zeros.softwind.client.screen;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import ua.zeros.softwind.utils.PlayerHealthUtil;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.List;

@ParametersAreNonnullByDefault
public class ExperienceComponent implements Renderable {

    protected Minecraft minecraft;
    private int leftPos;
    private int topPos;
    protected int width;
    protected int height;

    private int tmpLeftPos;

    public void init(int x, int y, Minecraft minecraft) {
        this.minecraft = minecraft;
        this.leftPos = x;
        this.topPos = y;
        this.width = 16;
        this.height = this.minecraft.font.lineHeight - 1;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float deltaTime) {
        if (this.minecraft.player == null) return;
        Component xpComponent = Component.translatable("screen.softwind.exp_component.level", Component.literal(String.valueOf(minecraft.player.experienceLevel)).withStyle(Style.EMPTY.withColor(4013373)));
        int textLength = this.minecraft.font.width(xpComponent.getString());
        this.tmpLeftPos = this.leftPos - textLength;
        this.width = textLength;
        guiGraphics.drawString(this.minecraft.font, xpComponent, this.tmpLeftPos, this.topPos, 9079434, false);

        if (this.isHovering(mouseX, mouseY)) {
            this.renderTooltip(guiGraphics, mouseX, mouseY);
        }
    }

    public void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
        if (this.minecraft.player == null) return;

        List<Component> list = new ArrayList<>(2);
        list.add(Component.translatable("screen.softwind.exp_component.progress", String.format("%.2f", minecraft.player.experienceProgress * 100F)));
        int levelsToNextHeart =PlayerHealthUtil.getLevelsToNextHeart(this.minecraft.player);
        if (levelsToNextHeart == -1) {
            list.add(Component.translatable("screen.softwind.exp_lvl_to_next_heart_reached").withStyle(Style.EMPTY.withColor(4013373)));
        } else {
            list.add(Component.translatable("screen.softwind.exp_lvl_to_next_heart", levelsToNextHeart).withStyle(ChatFormatting.GRAY));
        }
        guiGraphics.renderComponentTooltip(this.minecraft.font, list, x, y);
    }

    protected boolean isHovering(double mouseX, double mouseY) {
        mouseX -= this.tmpLeftPos;
        mouseY -= this.topPos;
        return mouseX >= 0 && mouseX < (double)(this.width) && mouseY >= 0 && mouseY < (double)(this.height);
    }
}
