package ua.zeros.softwind.client.screen.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;


@SuppressWarnings("NullableProblems")
public class ListWidget extends AbstractSelectionList<ListWidget.WidgetEntry> {

    public ListWidget(Minecraft mc, int width, int height, int top, int bottom, int itemHeight) {
        super(mc, width, height, top, bottom, itemHeight);
    }

    @Override
    public void updateNarration(NarrationElementOutput p_169152_) {}

    public void addWidgetEntry(AbstractWidget widget) {
        this.addEntry(new WidgetEntry(widget, 20));
    }

    public void addWidgetEntry(WidgetEntry widgetEntry) {
        this.addEntry(widgetEntry);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        this.setRenderBackground(false);
        this.setRenderSelection(false);
        super.render(guiGraphics, x, y, partialTicks);
    }

    protected int getScrollbarPosition() {
        return this.width / 2 + 95;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.getFocused() != null) {
            this.getFocused().keyPressed(keyCode, scanCode, modifiers);
        }
        return false;
    }


    ///  EntryClass  ///////////////////////////////////////////////////////////////////////////////////////////////////
    public static class WidgetEntry extends Entry<WidgetEntry> {

        protected final List<AbstractWidget> widget;
        protected AbstractWidget focused;
        protected final int padding;

        public WidgetEntry(AbstractWidget widget, int padding) {
            this.widget = new ArrayList<>();
            this.widget.add(widget);
            this.padding = padding;
        }

        public WidgetEntry(int padding) {
            this.widget = new ArrayList<>();
            this.padding = padding;
        }

        public void addWidget(AbstractWidget widget) {
            this.widget.add(widget);
        }

        @Override
        public void render(GuiGraphics graphics, int index, int y, int x, int width, int height, int mouseX, int mouseY, boolean hovered, float partialTicks) {
            int p = 0;
            for (AbstractWidget w : this.widget) {
                w.setX(x + p);
                w.setY(y);
                w.render(graphics, mouseX, mouseY, partialTicks);
                p += this.padding;
            }
        }

        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            for (AbstractWidget abstractWidget : this.widget) {
                if (abstractWidget.isHovered()) {
                    this.focused = abstractWidget;
                    if (abstractWidget.mouseClicked(mouseX, mouseY, button)) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override
        public boolean mouseReleased(double mouseX, double mouseY, int button) {
            if (this.focused != null) {
                return this.focused.mouseReleased(mouseX, mouseY, button);
            }
            return false;
        }

        @Override
        public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
            if (this.focused != null) {
                return this.focused.mouseScrolled(mouseX, mouseY, delta);
            }
            return false;
        }

        @Override
        public boolean mouseDragged(double p_94740_, double p_94741_, int p_94742_, double p_94743_, double p_94744_) {
            if (this.focused != null) {
                if (this.focused.isHovered()) {
                    return this.focused.mouseDragged(p_94740_, p_94741_, p_94742_, p_94743_, p_94744_);
                }
            }
            return false;
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
            if (this.focused != null) {
                return this.focused.keyPressed(keyCode, scanCode, modifiers);
            }
            return false;
        }
    }

    ///  Widget з заголовком  //////////////////////////////////////////////////////////////////////////////////////////
    public static class NamedWidgetEntry extends WidgetEntry {
        protected TextWidget nameWidget;
        protected int width;

        public NamedWidgetEntry(int width, int padding) {
            super(padding);
            this.width = width;
        }

        public void setTitle(Component component) {
            this.nameWidget = new TextWidget(0, 0, this.width, 7, component, 2, 0, 0.7F, true);
        }

        @Override
        public void render(GuiGraphics graphics, int index, int y, int x, int width, int height, int mouseX, int mouseY, boolean hovered, float partialTicks) {
            int xp = 0;
            int yp = 0;

            if (this.nameWidget != null) {
                this.nameWidget.setX(x);
                this.nameWidget.setY(y);
                this.nameWidget.render(graphics, mouseX, mouseY, partialTicks);
                yp += this.nameWidget.getHeight();
            }

            for (AbstractWidget w : this.widget) {
                w.setX(x + xp);
                w.setY(y + yp);
                w.setHeight(14);
                w.render(graphics, mouseX, mouseY, partialTicks);
                xp += this.padding;
            }
        }
    }
}
