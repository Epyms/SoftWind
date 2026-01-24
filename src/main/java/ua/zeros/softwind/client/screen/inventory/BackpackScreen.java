package ua.zeros.softwind.client.screen.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;

public class BackpackScreen extends AbstractContainerScreen<BackpackMenu> {
    private final ResourceLocation containerTexture;

    private BackpackScreen(BackpackMenu backpackMenu, Inventory inventory, Component component, int imageWidth, int imageHeight) {
        this(backpackMenu, inventory, component);
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    public static BackpackScreen create6x15(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        return new BackpackScreen(backpackMenu, inventory, component, 284, 222);
    }

    public static BackpackScreen create6x11(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        return new BackpackScreen(backpackMenu, inventory, component, 212, 222);
    }

    public static BackpackScreen create5x9(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        return new BackpackScreen(backpackMenu, inventory, component, 176, 204);
    }

    public static BackpackScreen create3x9(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        return new BackpackScreen(backpackMenu, inventory, component, 176, 168);
    }

    public static BackpackScreen create2x9(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        return new BackpackScreen(backpackMenu, inventory, component, 176, 150);
    }

    public static BackpackScreen create1x9(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        return new BackpackScreen(backpackMenu, inventory, component, 176, 132);
    }

    public BackpackScreen(BackpackMenu backpackMenu, Inventory inventory, Component component) {
        super(backpackMenu, inventory, component);
        this.containerTexture = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/gui/container/" + backpackMenu.getBackpackTypeId() + ".png");
        this.inventoryLabelX = backpackMenu.getInventoryLabelXOffset();
    }

    public void render(@NotNull GuiGraphics guiGraphics, int p_282145_, int p_282358_, float p_283566_) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, p_282145_, p_282358_, p_283566_);
        this.renderTooltip(guiGraphics, p_282145_, p_282358_);
    }

    protected void renderBg(GuiGraphics guiGraphics, float p_283080_, int p_281303_, int p_283275_) {
        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(this.containerTexture, i, j, 0, 0, this.imageWidth, this.imageHeight, 320, 320);
    }
}
