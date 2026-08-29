package ua.zeros.softwind.mixin.minecraft.clouds;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.client.ClientHooks;
import ua.zeros.softwind.client.screen.EnderLensScreen;
import ua.zeros.softwind.interfaces.SWClientLevel;
import ua.zeros.softwind.server.ModGameRules;

import javax.annotation.Nullable;

@Mixin(value = LevelRenderer.class)
public class MixinLevelRenderer {
    @Shadow @Nullable private CloudStatus prevCloudsType;
    @Shadow @Nullable private ClientLevel level;

    @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true)
    public void enderLensScreen(PoseStack p_254145_, Matrix4f p_254537_, float tickDelta, double p_253843_, double p_253663_, double p_253795_, CallbackInfo ci) {
        if (EnderLensScreen.isEnabled() && !Config.DEBUG_MODE.get()) ci.cancel();
    }

    @Redirect(method = "renderClouds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects;getCloudHeight()F"))
    public float changeCloudHeight(DimensionSpecialEffects instance) {
        return instance.getCloudHeight() + Config.CLOUD_HEIGHT.get(); // на 2 блоки вище у ренедері хмар embeddoium
    }

    @Redirect(method = "renderClouds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;buildClouds(Lcom/mojang/blaze3d/vertex/BufferBuilder;DDDLnet/minecraft/world/phys/Vec3;)Lcom/mojang/blaze3d/vertex/BufferBuilder$RenderedBuffer;"))
    public BufferBuilder.RenderedBuffer changeClouds(LevelRenderer instance, BufferBuilder bufferBuilder, double x, double y, double z, Vec3 color) {
        return this.sw$buildLargeClouds(bufferBuilder, x, y, z, color);
    }

    @Redirect(method = "renderClouds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FogRenderer;levelFogColor()V"))
    public void changeColor() {
        Vec3 originalColor = this.level.getCloudColor(1);
        if (this.level instanceof SWClientLevel swClientLevel) {
            Vector3f blood_sky_color = Config.BLOOD_MOON_COLOR_DEBUG.get() ? Config.BLOOD_MOON_CLOUD_COLOR.get() : ClientHooks.unpackColor(level.getGameRules().getRule(ModGameRules.BLOOD_MOON_CLOUD_COLOR).get());
            Vector3f moonColor = new Vector3f((float) originalColor.x, (float) originalColor.y, (float) originalColor.z).lerp(blood_sky_color, swClientLevel.sw$getBloodMoonLevel());
            RenderSystem.setShaderColor(moonColor.x, moonColor.y, moonColor.z, 0.8F);
        }

        int renderDistance = Minecraft.getInstance().options.getEffectiveRenderDistance() * 2; // збільшений радіус хмар;
        int cloudDistance = Math.max(32, renderDistance * 4 + 10);
        RenderSystem.setShaderFogEnd(cloudDistance * 4);
    }

    @Unique
    private BufferBuilder.RenderedBuffer sw$buildLargeClouds(BufferBuilder bufferBuilder, double x, double y, double z, Vec3 color) {
        int cloudRadius = 10;

        float f3 = (float) Mth.floor(x) * 0.00390625F;
        float f4 = (float) Mth.floor(z) * 0.00390625F;
        float f5 = (float) color.x;
        float f6 = (float) color.y;
        float f7 = (float) color.z;
        float f8 = f5 * 0.9F;
        float f9 = f6 * 0.9F;
        float f10 = f7 * 0.9F;
        float f11 = f5 * 0.7F;
        float f12 = f6 * 0.7F;
        float f13 = f7 * 0.7F;
        float f14 = f5 * 0.8F;
        float f15 = f6 * 0.8F;
        float f16 = f7 * 0.8F;
        RenderSystem.setShader(GameRenderer::getPositionTexColorNormalShader);
        bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
        float f17 = (float) Math.floor(y / 4.0D) * 4.0F;
        if (this.prevCloudsType == CloudStatus.FANCY) {
            for (int k = -cloudRadius; k <= cloudRadius; ++k) {
                for (int l = -cloudRadius; l <= cloudRadius; ++l) {
                    float f18 = (float) (k * 8);
                    float f19 = (float) (l * 8);
                    if (f17 > -5.0F) {
                        bufferBuilder.vertex(f18 + 0.0F, f17 + 0.0F, f19 + 8.0F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f11, f12, f13, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                        bufferBuilder.vertex(f18 + 8.0F, f17 + 0.0F, f19 + 8.0F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f11, f12, f13, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                        bufferBuilder.vertex(f18 + 8.0F, f17 + 0.0F, f19 + 0.0F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f11, f12, f13, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                        bufferBuilder.vertex(f18 + 0.0F, f17 + 0.0F, f19 + 0.0F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f11, f12, f13, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                    }

                    if (f17 <= 5.0F) {
                        bufferBuilder.vertex(f18 + 0.0F, f17 + 4.0F - 9.765625E-4F, f19 + 8.0F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, 1.0F, 0.0F).endVertex();
                        bufferBuilder.vertex(f18 + 8.0F, f17 + 4.0F - 9.765625E-4F, f19 + 8.0F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, 1.0F, 0.0F).endVertex();
                        bufferBuilder.vertex(f18 + 8.0F, f17 + 4.0F - 9.765625E-4F, f19 + 0.0F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, 1.0F, 0.0F).endVertex();
                        bufferBuilder.vertex(f18 + 0.0F, f17 + 4.0F - 9.765625E-4F, f19 + 0.0F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, 1.0F, 0.0F).endVertex();
                    }

                    if (k > -1) {
                        for (int i1 = 0; i1 < 8; ++i1) {
                            bufferBuilder.vertex(f18 + (float) i1 + 0.0F, f17 + 0.0F, f19 + 8.0F).uv((f18 + (float) i1 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(-1.0F, 0.0F, 0.0F).endVertex();
                            bufferBuilder.vertex(f18 + (float) i1 + 0.0F, f17 + 4.0F, f19 + 8.0F).uv((f18 + (float) i1 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(-1.0F, 0.0F, 0.0F).endVertex();
                            bufferBuilder.vertex(f18 + (float) i1 + 0.0F, f17 + 4.0F, f19 + 0.0F).uv((f18 + (float) i1 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(-1.0F, 0.0F, 0.0F).endVertex();
                            bufferBuilder.vertex(f18 + (float) i1 + 0.0F, f17 + 0.0F, f19 + 0.0F).uv((f18 + (float) i1 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(-1.0F, 0.0F, 0.0F).endVertex();
                        }
                    }

                    if (k <= 1) {
                        for (int j2 = 0; j2 < 8; ++j2) {
                            bufferBuilder.vertex(f18 + (float) j2 + 1.0F - 9.765625E-4F, f17 + 0.0F, f19 + 8.0F).uv((f18 + (float) j2 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(1.0F, 0.0F, 0.0F).endVertex();
                            bufferBuilder.vertex(f18 + (float) j2 + 1.0F - 9.765625E-4F, f17 + 4.0F, f19 + 8.0F).uv((f18 + (float) j2 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(1.0F, 0.0F, 0.0F).endVertex();
                            bufferBuilder.vertex(f18 + (float) j2 + 1.0F - 9.765625E-4F, f17 + 4.0F, f19 + 0.0F).uv((f18 + (float) j2 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(1.0F, 0.0F, 0.0F).endVertex();
                            bufferBuilder.vertex(f18 + (float) j2 + 1.0F - 9.765625E-4F, f17 + 0.0F, f19 + 0.0F).uv((f18 + (float) j2 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).color(f8, f9, f10, 0.8F).normal(1.0F, 0.0F, 0.0F).endVertex();
                        }
                    }

                    if (l > -1) {
                        for (int k2 = 0; k2 < 8; ++k2) {
                            bufferBuilder.vertex(f18 + 0.0F, f17 + 4.0F, f19 + (float) k2 + 0.0F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float) k2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, -1.0F).endVertex();
                            bufferBuilder.vertex(f18 + 8.0F, f17 + 4.0F, f19 + (float) k2 + 0.0F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float) k2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, -1.0F).endVertex();
                            bufferBuilder.vertex(f18 + 8.0F, f17 + 0.0F, f19 + (float) k2 + 0.0F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float) k2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, -1.0F).endVertex();
                            bufferBuilder.vertex(f18 + 0.0F, f17 + 0.0F, f19 + (float) k2 + 0.0F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float) k2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, -1.0F).endVertex();
                        }
                    }

                    if (l <= 1) {
                        for (int l2 = 0; l2 < 8; ++l2) {
                            bufferBuilder.vertex(f18 + 0.0F, f17 + 4.0F, f19 + (float) l2 + 1.0F - 9.765625E-4F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float) l2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, 1.0F).endVertex();
                            bufferBuilder.vertex(f18 + 8.0F, f17 + 4.0F, f19 + (float) l2 + 1.0F - 9.765625E-4F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float) l2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, 1.0F).endVertex();
                            bufferBuilder.vertex(f18 + 8.0F, f17 + 0.0F, f19 + (float) l2 + 1.0F - 9.765625E-4F).uv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float) l2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, 1.0F).endVertex();
                            bufferBuilder.vertex(f18 + 0.0F, f17 + 0.0F, f19 + (float) l2 + 1.0F - 9.765625E-4F).uv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float) l2 + 0.5F) * 0.00390625F + f4).color(f14, f15, f16, 0.8F).normal(0.0F, 0.0F, 1.0F).endVertex();
                        }
                    }
                }
            }
        } else {
            for (int l1 = -32; l1 < 32; l1 += 32) {
                for (int i2 = -32; i2 < 32; i2 += 32) {
                    bufferBuilder.vertex(l1, f17, i2 + 32).uv((float) (l1) * 0.00390625F + f3, (float) (i2 + 32) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                    bufferBuilder.vertex(l1 + 32, f17, i2 + 32).uv((float) (l1 + 32) * 0.00390625F + f3, (float) (i2 + 32) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                    bufferBuilder.vertex(l1 + 32, f17, i2).uv((float) (l1 + 32) * 0.00390625F + f3, (float) (i2) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                    bufferBuilder.vertex(l1, f17, i2).uv((float) (l1) * 0.00390625F + f3, (float) (i2) * 0.00390625F + f4).color(f5, f6, f7, 0.8F).normal(0.0F, -1.0F, 0.0F).endVertex();
                }
            }
        }

        return bufferBuilder.end();
    }
}
