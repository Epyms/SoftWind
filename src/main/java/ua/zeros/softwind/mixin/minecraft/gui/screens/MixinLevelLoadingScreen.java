package ua.zeros.softwind.mixin.minecraft.gui.screens;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.progress.StoringChunkProgressListener;
import net.minecraft.util.Mth;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraft.world.level.storage.WorldData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.mixin.SoftwindPlugin;

@Mixin(LevelLoadingScreen.class)
public class MixinLevelLoadingScreen extends Screen {

    @Shadow @Final private StoringChunkProgressListener progressListener;
    @Shadow private long lastNarration;

    @Shadow
    public static void renderChunks(GuiGraphics p_283467_, StoringChunkProgressListener p_96151_, int p_96152_, int p_96153_, int p_96154_, int p_96155_) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    protected MixinLevelLoadingScreen(Component component) { super(component); }

    @Unique private boolean sw$isNewWorld = false;

    @Override
    protected void init() {
        if (this.minecraft != null && this.minecraft.getSingleplayerServer() != null) {
            WorldData worldData = this.minecraft.getSingleplayerServer().getWorldData();
            if (worldData instanceof PrimaryLevelData primaryData) {
                this.sw$isNewWorld = !primaryData.isInitialized();
            }
        }
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void render(GuiGraphics guiGraphics, int x, int y, float p_96148_, CallbackInfo ci) {
        this.renderBackground(guiGraphics);
        long i = Util.getMillis();
        if (i - this.lastNarration > 2000L) {
            this.lastNarration = i;
            this.triggerImmediateNarration(true);
        }

        int progress = Mth.clamp(this.progressListener.getProgress(), 0, 100);
        Component operationText = Component.translatable(
                this.sw$isNewWorld ? "softwind.telemetry.event.world_created.title" : "softwind.telemetry.event.world_loaded.title",
                progress
        );

        int left = this.width / 2;
        int top = this.height / 2;
//        renderChunks(guiGraphics, this.progressListener, left, top, 2, 0);

        int progressWidth = left;
        this.sw$drawProgressBar(guiGraphics, left - progressWidth / 2, top - 5, progressWidth, 3, progressListener.getProgress() / 100F);

        guiGraphics.drawCenteredString(this.font, operationText, left, top - SoftwindPlugin.MODIFIED_SCREENS_TEXT_HEIGHT_OFFSET, 16777215);
        ci.cancel();
    }

    @Unique
    private void sw$drawProgressBar(GuiGraphics graphics, int left, int top, int width, int height, float progress) {
        graphics.fill(left, top, left + width, top + height, -16777216);
        graphics.fill(left, top, left + Math.round(progress * (float)width), top + height, -16711936);
    }
}
