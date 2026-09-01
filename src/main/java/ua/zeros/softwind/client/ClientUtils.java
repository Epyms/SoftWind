package ua.zeros.softwind.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import ua.zeros.softwind.SoftWind;

public class ClientUtils {
    private static final ResourceLocation HEARTS_ICONS_LOCATION = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/gui/heats.png");
    private static final int HEART_SIZE = 9; // розмір серця на текстурі

    public static void renderHeart(GuiGraphics guiGraphics, int x, int y, boolean isHalf) {
        int textureX = (isHalf ? 1 : 0) * HEART_SIZE;
        guiGraphics.blit(HEARTS_ICONS_LOCATION, x, y, 0, textureX, 0, HEART_SIZE, HEART_SIZE, 18, 18);
    }
}
