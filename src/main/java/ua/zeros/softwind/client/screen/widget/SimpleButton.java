package ua.zeros.softwind.client.screen.widget;

import net.minecraft.network.chat.Component;

public class SimpleButton extends SmartButton {
    public SimpleButton(int x, int y, int width, int height, Component component, OnCondition onCondition, OnPress onPress) {
        super(x, y, width, height, component, onCondition, onPress);
    }

    @Override
    protected void setName() {
        this.setMessage(this.component);
    }
}
