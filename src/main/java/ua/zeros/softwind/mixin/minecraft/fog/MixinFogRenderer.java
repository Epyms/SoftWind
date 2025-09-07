package ua.zeros.softwind.mixin.minecraft.fog;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;

@Mixin(FogRenderer.class)
public abstract class MixinFogRenderer {

    @Inject(method = "setupFog", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;clamp(FFF)F"), cancellable = true)
    private static void setupNoneFog(Camera camera, FogRenderer.FogMode fogMode, float dist, boolean p_234176_, float p_234177_, CallbackInfo ci) {
        int renderDistance = Minecraft.getInstance().options.renderDistance().get();
        float start = 0 + Config.FOG_START.get().floatValue();
        float end = 16 * renderDistance + Config.FOG_END.get().floatValue();
        FogShape fogShape = FogShape.CYLINDER;

        RenderSystem.setShaderFogStart(start);
        RenderSystem.setShaderFogEnd(end);
        RenderSystem.setShaderFogShape(fogShape);
//        net.minecraftforge.client.ForgeHooksClient.onFogRender(fogMode, camera.getFluidInCamera(), camera, p_234177_, dist, start, end, fogShape);
        ci.cancel();
    }
}
