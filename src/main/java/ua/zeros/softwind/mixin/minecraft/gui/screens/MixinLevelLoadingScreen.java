package ua.zeros.softwind.mixin.minecraft.gui.screens;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.progress.StoringChunkProgressListener;
import net.minecraft.util.FastColor;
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

    @Unique
    private boolean sw$isNewWorld = false;
//
//    @Inject(method = "<init>", at = @At("RETURN"))
//    private void init(StoringChunkProgressListener progressListener, CallbackInfo ci) {
//
//    }

    @Override
    protected void init() {
        if (this.minecraft != null && this.minecraft.getSingleplayerServer() != null) {
            WorldData worldData = this.minecraft.getSingleplayerServer().getWorldData();
            if (worldData instanceof PrimaryLevelData primaryData) {
                this.sw$isNewWorld = !primaryData.isInitialized();
            }
        }
    }

    @Inject(method = "renderChunks", at = @At("HEAD"), cancellable = true)
    private static void changeRenderChunks(GuiGraphics guiGraphics, StoringChunkProgressListener progressListener, int width, int height, int p_96154_, int p_96155_, CallbackInfo ci) {
        int progressWidth = width / 2;
        sw$drawProgressBar(guiGraphics, progressListener, width - progressWidth, height - 5, width + progressWidth, height + 5, 1);
        ci.cancel();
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

        int x2 = this.width / 2;
        int y2 = this.height / 2;
        renderChunks(guiGraphics, this.progressListener, x2, y2, 2, 0);
        guiGraphics.drawCenteredString(this.font, operationText, x2, y2 - SoftwindPlugin.MODIFIED_SCREENS_TEXT_HEIGHT_OFFSET, 16777215);
        ci.cancel();
    }


    @Unique
    private static void sw$drawProgressBar(GuiGraphics guiGraphics, StoringChunkProgressListener progressListener, int minX, int minY, int maxX, int maxY, float alpha) {
        int i = Mth.ceil((float)(maxX - minX - 2) * (progressListener.getProgress() / 100F) );
        int j = Math.round(alpha * 255.0F);
        int k = FastColor.ARGB32.color(j, 255, 255, 255);
        guiGraphics.fill(minX + 2, minY + 2, minX + i, maxY - 2, k);
        guiGraphics.fill(minX + 1, minY, maxX - 1, minY + 1, k);
        guiGraphics.fill(minX + 1, maxY, maxX - 1, maxY - 1, k);
        guiGraphics.fill(minX, minY, minX + 1, maxY, k);
        guiGraphics.fill(maxX, minY, maxX - 1, maxY, k);
    }
}
