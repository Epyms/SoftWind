package ua.zeros.softwind.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.FastColor;
import net.minecraftforge.client.event.RenderGuiEvent;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.devmenu.BiomeParameterPacket;

public class BiomeClimateParametersRenderer {

    private float temperature;
    private float humidity;
    private float continentalness;
    private float erosion;
    private float depth;
    private float weirdness;

    private final int fontColor = FastColor.ARGB32.color(255, 255, 255, 255);
    private final Font font;
    private int ticks;

    public BiomeClimateParametersRenderer(Minecraft minecraft) {
        this.font = minecraft.font;
    }

    public void render(RenderGuiEvent.Pre event) {
        this.render(event.getGuiGraphics(), 15, event.getGuiGraphics().guiHeight() - 70);
    }

    public void render(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.drawString(this.font, "temperature: " + this.temperature, x, y, this.fontColor, true);
        y += 10;
        guiGraphics.drawString(this.font, "humidity: " + this.humidity, x, y, this.fontColor, true);
        y += 10;
        guiGraphics.drawString(this.font, "continentalness: " + this.continentalness, x, y, this.fontColor, true);
        y += 10;
        guiGraphics.drawString(this.font, "erosion: " + this.erosion, x, y, this.fontColor, true);
        y += 10;
        guiGraphics.drawString(this.font, "depth: " + this.depth, x, y, this.fontColor, true);
        y += 10;
        guiGraphics.drawString(this.font, "weirdness: " + this.weirdness, x, y, this.fontColor, true);
    }

    public void setBiomeClimateParameters(BiomeParameterPacket packet) {
        this.temperature = packet.temperature();
        this.humidity = packet.humidity();
        this.continentalness = packet.continentalness();
        this.erosion = packet.erosion();
        this.depth = packet.depth();
        this.weirdness = packet.weirdness();
    }

    public void tick() {
        if ((++ticks % 10) == 0) ModNetwork.sendGetBiomeParameterPacket();
    }
}
