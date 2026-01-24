package ua.zeros.softwind.client.screen.widget;

import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SmartButton extends Button {

    protected final Component component;
    protected final OnCondition onCondition;

    public SmartButton(int x, int y, int width, int height, Component component, OnCondition onCondition, OnPress onPress) {
        super(x, y, width, height, component, onPress, Button.DEFAULT_NARRATION);
        this.onCondition = onCondition;
        this.component = component;
        this.setName();
    }

    @Override
    public void onPress() {
        super.onPress();
        this.setName();
    }

    protected void setName() {
        this.setMessage(this.component.copy().append(Component.literal(this.onCondition.onCondition() ? "on" : "off")));
    }

    @OnlyIn(Dist.CLIENT)
    public interface OnCondition {
        boolean onCondition();
    }
}
