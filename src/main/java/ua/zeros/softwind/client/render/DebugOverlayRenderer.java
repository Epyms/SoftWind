package ua.zeros.softwind.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraftforge.client.event.RenderGuiEvent;
import ua.zeros.softwind.Config;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressWarnings("ALL")
public class DebugOverlayRenderer {
    private static List<String> mobActiveGoals;

    public static float PlayerYROt = 0;
    public static boolean InputUp    = false;
    public static boolean InputDown  = false;
    public static boolean InputLeft  = false;
    public static boolean InputRight = false;

    public static int SF$SOLID = 0;
    public static int SF$CUTOUT_MIPPED  = 0;
    public static int SF$CUTOUT  = 0;

    public static void render(RenderGuiEvent.Post event) {
        if (Config.DEBUG_MODE.get() && !Minecraft.getInstance().options.hideGui && !Minecraft.getInstance().options.renderDebug && Minecraft.getInstance().screen == null) {
            int y = 10;
            y = drawActiveGoals(event.getGuiGraphics(), y);

//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("SOLID " + SF$SOLID), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("CUTOUT_MIPPED: " + SF$CUTOUT_MIPPED), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("CUTOUT " + SF$CUTOUT), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));

//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("SoftWind " + SoftWind.MOD_VERSION), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("PlayerYROt: " + PlayerYROt), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));



//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("InputUp: " + InputUp), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("InputDown: " + InputDown), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("InputLeft: " + InputLeft), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
//            y += 10;
//            drawStringWithBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("InputRight: " + InputRight), 10, y, 0, FastColor.ARGB32.color(255, 255, 255, 255));
        }
    }

    public static void setMobActiveGoals(List<String> goalNameList) {
        mobActiveGoals = goalNameList;
    }

    private static int drawActiveGoals(GuiGraphics guiGraphics, int yShift) {
        if (mobActiveGoals == null || mobActiveGoals.isEmpty()) return yShift;

        AtomicInteger yShift2 = new AtomicInteger(yShift);
        mobActiveGoals.forEach((goalName) -> {
            drawStringWithBackdrop(guiGraphics, Minecraft.getInstance().fontFilterFishy, Component.literal("goal: " + goalName), 10, yShift2.get(), 0, FastColor.ARGB32.color(255, 255, 255, 255));
            yShift2.addAndGet(10);
        });
        return yShift2.get();
    }

    ///  Метод з minecraft 1.21.1
    public static void drawStringWithBackdrop(GuiGraphics guiGraphics, Font font, Component text, int x, int y, int xOffset, int color) {
        int i = Minecraft.getInstance().options.getBackgroundColor(0.0F);
        if (i != 0) {
            guiGraphics.fill(x - 2, y - 2, x + xOffset + 2, y + 9 + 2, FastColor.ARGB32.multiply(i, color));
        }

        guiGraphics.drawString(font, text, x, y, color, true);
    }
}
