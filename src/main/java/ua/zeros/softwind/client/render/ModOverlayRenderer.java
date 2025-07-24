package ua.zeros.softwind.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.client.event.RenderGuiEvent;

@SuppressWarnings("unused")
public class ModOverlayRenderer {

    public static void render(RenderGuiEvent.Post event) {
        renderCompasCords(event);
    }

    private static void renderCompasCords(RenderGuiEvent.Post event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;
        ItemStack mainHand = player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = player.getItemInHand(InteractionHand.OFF_HAND);
        if (!(mainHand.is(Items.COMPASS) || offHand.is(Items.COMPASS))) return;

        int x = 11;
        int y = event.getWindow().getGuiScaledHeight() - 42;
        drawStringWithDebugBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("X: " + player.getBlockX()), x, y, FastColor.ARGB32.color(255, 255, 255, 255));
        y += 11;
        drawStringWithDebugBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("Y: " + player.getBlockY()), x, y, FastColor.ARGB32.color(255, 255, 255, 255));
        y += 11;
        drawStringWithDebugBackdrop(event.getGuiGraphics(), Minecraft.getInstance().fontFilterFishy, Component.literal("Z: " + player.getBlockZ()), x, y, FastColor.ARGB32.color(255, 255, 255, 255));
    }

    public static void drawStringWithBackdrop(GuiGraphics guiGraphics, Font font, Component text, int x, int y, int color) {
        guiGraphics.drawString(font, text, x, y, color, true);
    }

    public static void drawStringWithDebugBackdrop(GuiGraphics guiGraphics, Font font, Component text, int x, int y, int color) {
        int k = font.width(text);
        guiGraphics.fill(x - 1, y - 1, x + k + 1, y + 10, -1873784752);
        guiGraphics.drawString(font, text, x, y, color, true);
    }
}
