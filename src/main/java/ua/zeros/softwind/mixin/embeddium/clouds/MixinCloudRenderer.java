package ua.zeros.softwind.mixin.embeddium.clouds;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import me.jellysquid.mods.sodium.client.render.immediate.CloudRenderer;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;

// Зміна радіуса рендеру хмар та вплив туману на них
@Mixin(value = CloudRenderer.class, remap = false)
public abstract class MixinCloudRenderer {
    @Shadow private static int fireModifyCloudRenderDistanceEvent(int distance) {throw new UnsupportedOperationException("Implemented via mixin");}
    @Shadow private int cloudDistanceMinimum;
    @Shadow private int cloudDistanceMaximum;
    @Shadow private float cloudSizeX;
    @Shadow private float cloudSizeZ;
    @Shadow private VertexBuffer vertexBuffer;
    @Shadow private int prevCenterCellX;
    @Shadow private int prevCenterCellY;
    @Shadow private int cachedRenderDistance;
    @Shadow private CloudStatus cloudRenderMode;
    @Shadow protected abstract void rebuildGeometry(BufferBuilder bufferBuilder, int cloudDistance, int centerCellX, int centerCellZ);
    @Shadow @Final private FogRenderer.FogData fogData;
    @Shadow protected abstract void applyFogModifiers(ClientLevel world, FogRenderer.FogData fogData, LocalPlayer player, int cloudDistance, float tickDelta);
    @Shadow private float fogDistanceMultiplier;
    @Shadow private ShaderInstance shader;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void t(ClientLevel world, LocalPlayer player, PoseStack matrices, Matrix4f projectionMatrix, float ticks, float tickDelta, double cameraX, double cameraY, double cameraZ, CallbackInfo ci) {
        if (world != null) {
//            float cloudHeight = world.effects().getCloudHeight();
            float cloudHeight = world.effects().getCloudHeight() + Config.CLOUD_HEIGHT.get(); // зміна висоти хмар
            if (!Float.isNaN(cloudHeight)) {
                Vec3 color = world.getCloudColor(tickDelta);
                double cloudTime = (ticks + tickDelta) * 0.03F;
                double cloudCenterX = cameraX + cloudTime;
                double cloudCenterZ = cameraZ + 3.96;
//                int renderDistance = Minecraft.getInstance().options.getEffectiveRenderDistance();
                int renderDistance = Minecraft.getInstance().options.getEffectiveRenderDistance() * 2; // збільшений радіус хмар;
                renderDistance = fireModifyCloudRenderDistanceEvent(renderDistance);
                int cloudDistance = Math.max(this.cloudDistanceMinimum, renderDistance * this.cloudDistanceMaximum + 9);
                int centerCellX = (int)Math.floor(cloudCenterX / (double)this.cloudSizeX);
                int centerCellZ = (int)Math.floor(cloudCenterZ / (double)this.cloudSizeZ);
                if (this.vertexBuffer == null || this.prevCenterCellX != centerCellX || this.prevCenterCellY != centerCellZ || this.cachedRenderDistance != renderDistance || this.cloudRenderMode != Minecraft.getInstance().options.getCloudsType()) {
                    BufferBuilder bufferBuilder = Tesselator.getInstance().getBuilder();
                    bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
                    this.cloudRenderMode = Minecraft.getInstance().options.getCloudsType();
                    this.rebuildGeometry(bufferBuilder, cloudDistance, centerCellX, centerCellZ);
                    if (this.vertexBuffer == null) {
                        this.vertexBuffer = new VertexBuffer(VertexBuffer.Usage.DYNAMIC);
                    }

                    this.vertexBuffer.bind();
                    this.vertexBuffer.upload(bufferBuilder.end());
                    VertexBuffer.unbind();
                    this.prevCenterCellX = centerCellX;
                    this.prevCenterCellY = centerCellZ;
                    this.cachedRenderDistance = renderDistance;
                }

                float previousEnd = RenderSystem.getShaderFogEnd();
                float previousStart = RenderSystem.getShaderFogStart();
//                this.fogData.end = (float)cloudDistance * this.fogDistanceMultiplier;
//                this.fogData.start = (float)cloudDistance * this.fogDistanceMultiplier - 16.0F;
                this.fogData.end = RenderSystem.getShaderFogEnd();
                this.fogData.start = RenderSystem.getShaderFogStart();
                this.applyFogModifiers(world, this.fogData, player, (int)((float)cloudDistance * this.fogDistanceMultiplier), tickDelta);
                RenderSystem.setShaderFogEnd(this.fogData.end);
                RenderSystem.setShaderFogStart(this.fogData.start);
                float translateX = (float)(cloudCenterX - (double)((float)centerCellX * this.cloudSizeX));
                float translateZ = (float)(cloudCenterZ - (double)((float)centerCellZ * this.cloudSizeZ));
                RenderSystem.enableDepthTest();
                this.vertexBuffer.bind();
                boolean insideClouds = cameraY < (double)(cloudHeight + 4.5F) && cameraY > (double)(cloudHeight - 0.5F);
                boolean fastClouds = this.cloudRenderMode == CloudStatus.FAST;
                if (!insideClouds && !fastClouds) {
                    RenderSystem.enableCull();
                } else {
                    RenderSystem.disableCull();
                }

                RenderSystem.setShaderColor((float)color.x, (float)color.y, (float)color.z, 0.8F);
                matrices.pushPose();
                Matrix4f modelViewMatrix = matrices.last().pose();
                modelViewMatrix.translate(-translateX, cloudHeight - (float)cameraY + 0.33F, -translateZ);
                RenderSystem.disableBlend();
                RenderSystem.depthMask(true);
                RenderSystem.colorMask(false, false, false, false);
                this.vertexBuffer.drawWithShader(modelViewMatrix, projectionMatrix, this.shader);
                RenderSystem.enableBlend();
                RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.depthMask(false);
                RenderSystem.enableDepthTest();
                RenderSystem.depthFunc(514);
                RenderSystem.colorMask(true, true, true, true);
                this.vertexBuffer.drawWithShader(modelViewMatrix, projectionMatrix, this.shader);
                matrices.popPose();
                VertexBuffer.unbind();
                RenderSystem.disableBlend();
                RenderSystem.depthFunc(515);
                RenderSystem.enableCull();
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderFogEnd(previousEnd);
                RenderSystem.setShaderFogStart(previousStart);
            }
        }
        ci.cancel();
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///  Прості перенаправлення чомусь не працюють, тому перевизначено ввесь метод render  /////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;getEffectiveRenderDistance()I"))
//    public int changeRenderDistance(Options instance) {
//        return Minecraft.getInstance().options.getEffectiveRenderDistance() * 2;
//    }

//    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lme/jellysquid/mods/sodium/client/render/immediate/CloudRenderer;applyFogModifiers(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/renderer/FogRenderer$FogData;Lnet/minecraft/client/player/LocalPlayer;IF)V"))
//    public void changeFogSettings(CloudRenderer instance, ClientLevel world, FogRenderer.FogData fogData, LocalPlayer player, int cloudDistance, float tickDelta) {
//        fogData.start = RenderSystem.getShaderFogStart();
//        fogData.end = RenderSystem.getShaderFogEnd();
//        this.applyFogModifiers(world, fogData, player, cloudDistance, tickDelta);
//    }


//    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects;getCloudHeight()F"))
//    public float changeCloudHeight(DimensionSpecialEffects instance) {
//        return instance.getCloudHeight() + Config.CLOUD_HEIGHT.get();
//    }

//    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderColor(FFFF)V"))
//    public void changeRenderColor(float red, float green, float blue, float alpha) {
//        if (alpha == 1.0F) {
//            RenderSystem.setShaderColor(red, green, blue, alpha);
//        } else {
//            RenderSystem.setShaderColor(red, green, blue, Config.MINI_DOUBLE.get().floatValue());
//        }
//    }
}
