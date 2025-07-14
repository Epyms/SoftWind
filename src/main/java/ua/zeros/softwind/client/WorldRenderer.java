package ua.zeros.softwind.client;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import ua.zeros.softwind.client.render.*;

@SuppressWarnings("unused")
public class WorldRenderer {

    private static WorldRenderer instance;

    @SuppressWarnings({"FieldCanBeLocal", "unused"})
    private final Minecraft minecraft;
    private float frameDeltaTime;
    private float lastRenderTime;


    public WorldRenderer(Minecraft minecraft) {
        this.minecraft = minecraft;
        instance = this;
    }

    public void render(RenderLevelStageEvent event) {


        // Render шляхів мобів
        if (event.getStage() ==  RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES) {
            EntityPathRenderer.render(event.getPoseStack());
        }

        // отримання дельти часу між кадрами
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_LEVEL) {
            float currentTime = System.nanoTime();
            frameDeltaTime = (currentTime - lastRenderTime) / 1_000_000_000.0F;
            lastRenderTime = currentTime;
        }
    }


    public float getFrameDeltaTime() { return this.frameDeltaTime; }

    ///  Static  ///////////////////////////////////////////////////////////////////////////////////////////////////////
    public static WorldRenderer getInstance() { return instance; }
}
