package ua.zeros.softwind.mixin.minecraft.enderlens;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// Створює ортографічну матрицю проєкції замість матриці перспективи
@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {

    @Shadow private float zoom;
    @Shadow private float zoomX;
    @Shadow private float zoomY;
    @Shadow @Final Minecraft minecraft;

    @ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;mulPoseMatrix(Lorg/joml/Matrix4f;)V"))
    public Matrix4f renderLevel(Matrix4f original) {
        return EnderLensScreen.isEnabled() ? this.softWind$getOrthographicProjectionMatrix() : original;
    }

    @Redirect(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;prepareCullFrustum(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/phys/Vec3;Lorg/joml/Matrix4f;)V"))
    public void renderLevel2(LevelRenderer instance, PoseStack poseStack, Vec3 cameraPos, Matrix4f projection) {
        if (EnderLensScreen.isEnabled()) {
            instance.prepareCullFrustum(poseStack, cameraPos, softWind$getOrthographicProjectionMatrix());
        } else {
            instance.prepareCullFrustum(poseStack, cameraPos, projection);
        }
    }

    @Unique
    public Matrix4f softWind$getOrthographicProjectionMatrix() {
        float left, right, bottom, top;
        float near = -1000.0F;
        float far = 1000.0F;

        PoseStack posestack = new PoseStack();
        posestack.last().pose().identity();
        if (this.zoom != 1.0F) {
            posestack.translate(this.zoomX, -this.zoomY, 0.0F);
            posestack.scale(this.zoom, this.zoom, 1.0F);
        }

        float viewDistance = 1.0F;
        if (Minecraft.getInstance().screen instanceof EnderLensScreen enderLensScreen) {
            viewDistance = enderLensScreen.getViewDistance();
        }

        // Співвідношення дисплея
        float display = (float)this.minecraft.getWindow().getWidth() / (float)this.minecraft.getWindow().getHeight();
        float height = viewDistance;
        float width = viewDistance * display;

        bottom = -height;
        top    =  height;
        left   = -width;
        right  =  width;

        posestack.last().pose().mul((new Matrix4f()).setOrtho(left, right, bottom, top, near, far));
        return posestack.last().pose();
    }
}
