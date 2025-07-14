package ua.zeros.softwind.client.screen.widget;

import net.minecraft.network.chat.Component;
import net.minecraftforge.client.gui.widget.ForgeSlider;

public class Slider extends ForgeSlider {

    private final OnPress callback;
    private boolean clicked = false;

    public Slider(int x, int y, int width, int height, Component prefix, Component suffix, double minValue, double maxValue, double currentValue, double stepSize, int precision, boolean drawString, OnPress onPress) {
        super(x, y, width, height, prefix, suffix, minValue, maxValue, currentValue, stepSize, precision, drawString);
        this.callback = onPress;
    }

    @Override
    protected void updateMessage()
    {
        super.updateMessage();
        if (this.callback != null) {
            this.callback.onPress(this);
        }
    }

    @Override
    public boolean mouseClicked(double p_93641_, double p_93642_, int p_93643_) {
        if (this.isHovered()) {
            this.clicked = true;
        }
        return super.mouseClicked(p_93641_, p_93642_, p_93643_);
    }

    @Override
    public boolean mouseReleased(double p_93684_, double p_93685_, int p_93686_) {
        if (this.clicked) {
            this.clicked = false;
            return super.mouseReleased(p_93684_, p_93685_, p_93686_);
        }
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    public interface OnPress {
        void onPress(ForgeSlider forgeSlider);
    }
}
