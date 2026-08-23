package ua.zeros.softwind.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.client.event.RenderGuiEvent;
import ua.zeros.softwind.Config;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class ModOverlayRenderer {

    private static ModOverlayRenderer instance;

    public final BiomeClimateParametersRenderer climateRenderer;
    private final Minecraft minecraft;
    private final List<Component> textList = new ArrayList<>(2);

    public ModOverlayRenderer(Minecraft minecraft) {
        this.climateRenderer = new BiomeClimateParametersRenderer(minecraft);
        this.minecraft = minecraft;
        instance = this;
    }

    public void render(RenderGuiEvent.Pre event) {
        boolean renderedCoords = this.renderCompasCords(event);
        if (!renderedCoords) this.renderClockTime(event);

        if (Config.DEBUG_MODE.get() && this.minecraft.screen == null) {
            this.climateRenderer.render(event);
        }
    }

    public void tick() {
        if (Config.DEBUG_MODE.get() && this.minecraft.player != null) {
            this.climateRenderer.tick();
        }
    }


    @SuppressWarnings("UnusedReturnValue")
    private boolean renderClockTime(RenderGuiEvent.Pre event) {
        Player player = this.minecraft.player;
        if (player == null || this.minecraft.level == null) return false;
        ItemStack mainHand = player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = player.getItemInHand(InteractionHand.OFF_HAND);
        if (!(mainHand.is(Items.CLOCK) || offHand.is(Items.CLOCK))) return false;

        long absoluteTime = this.minecraft.level.getDayTime();
        long timeOfDay = absoluteTime % 24000L;

        // зсув на 6 годин (6000 тіків), щоб 0 тіків стало 6-ю ранку, а 18000 стало північчю (00:00)
        long shiftedTime = (timeOfDay + 6000) % 24000L;
        long hours = shiftedTime / 1000; // отримання годин
        long minutes = (shiftedTime % 1000) * 60 / 1000;
        long daysPassed = (absoluteTime + 6000) / 24000L;

        this.textList.clear();
        this.textList.add(Component.translatable("screen.softwind.clock_day", daysPassed).withStyle(ChatFormatting.GRAY));
        this.textList.add(Component.translatable("screen.softwind.clock_time", String.format("%02d:%02d", hours, minutes)).withStyle(ChatFormatting.GRAY));
        return this.renderLeftBottomBox(event);
    }

    private boolean renderCompasCords(RenderGuiEvent.Pre event) {
        Player player = this.minecraft.player;
        if (player == null) return false;
        ItemStack mainHand = player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = player.getItemInHand(InteractionHand.OFF_HAND);
        if (!(mainHand.is(ItemTags.COMPASSES) || offHand.is(ItemTags.COMPASSES))) return false;

        this.textList.clear();
        this.textList.add(Component.translatable("screen.softwind.compas_coord_x", player.getBlockX()).withStyle(ChatFormatting.GRAY));
        this.textList.add(Component.translatable("screen.softwind.compas_coord_z", player.getBlockZ()).withStyle(ChatFormatting.GRAY));
        return this.renderLeftBottomBox(event);
    }

    private boolean renderLeftBottomBox(RenderGuiEvent.Pre event) {
        PoseStack poseStack = event.getGuiGraphics().pose();
        poseStack.pushPose();
        poseStack.translate(0.0F, 0.0F, -400.0F); // щоб овертей не був поверх усього, тому що renderComponentTooltip малює зі зміщенням z 400
        GuiGraphics guiGraphics = event.getGuiGraphics();
        guiGraphics.renderComponentTooltip(this.minecraft.font, this.textList, 5, guiGraphics.guiHeight() - 25);
        poseStack.popPose();
        return true;
    }

    public static ModOverlayRenderer getInstance() { return instance; }

    public static void drawStringWithBackdrop(GuiGraphics guiGraphics, Font font, Component text, int x, int y, int color) {
        guiGraphics.drawString(font, text, x, y, color, true);
    }

    public static void drawStringWithDebugBackdrop(GuiGraphics guiGraphics, Font font, Component text, int x, int y, int color) {
        int k = font.width(text);
        guiGraphics.fill(x - 1, y - 1, x + k + 1, y + 10, -1873784752);
        guiGraphics.drawString(font, text, x, y, color, true);
    }
}
