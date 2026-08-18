package ua.zeros.softwind.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import ua.zeros.softwind.client.screen.EnderLensScreen;
import ua.zeros.softwind.mixin.SoftwindPlugin;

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

        // Переміщення світу в Лінзі Енду якщо встановлений Embeddium
        if (SoftwindPlugin.IS_EMBEDDIUM_LOADED && event.getStage() == RenderLevelStageEvent.Stage.AFTER_SKY) {
            if (Minecraft.getInstance().screen instanceof EnderLensScreen enderLensScreen) {
                PoseStack poseStack = event.getPoseStack();
                Vec3 offset = enderLensScreen.getLensPosOffset();
                poseStack.translate(offset.x, offset.y, offset.z);
            }
        }

        // Render шляхів мобів
        if (event.getStage() ==  RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES) {
            Player player = Minecraft.getInstance().player;
            if (player != null && player.getAbilities().instabuild) {
                EntityPathRenderer.render(event.getPoseStack());
                PipeDebugRenderer.render(event.getPoseStack());
            }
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
