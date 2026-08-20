package ua.zeros.softwind.mixin.minecraft.fog;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@Mixin(FogRenderer.class)
public abstract class MixinFogRenderer {

//    @Shadow private static float fogRed;
//    @Shadow private static float fogGreen;
//    @Shadow private static float fogBlue;
//
//    @Inject(method = "setupColor", at = @At("RETURN"))
//    private static void setupColor(Camera p_109019_, float p_109020_, ClientLevel p_109021_, int p_109022_, float p_109023_, CallbackInfo ci) {
//        if (Config.BETA_FOG_COLOR.get()) {
//            // 170, 209, 255 колір туману в беті
//            fogRed = 0.67F;
//            fogGreen = 0.82F;
//            fogBlue = 1.0F;
//            RenderSystem.clearColor(fogRed, fogGreen, fogBlue, 0.0F);
//        }
//    }

    // Заміна туману для трьох останніх в оригінальній умові (p_234176_, FogRenderer.FogMode.FOG_SKY та default)
    @Inject(method = "setupFog", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/ForgeHooksClient;onFogRender(Lnet/minecraft/client/renderer/FogRenderer$FogMode;Lnet/minecraft/world/level/material/FogType;Lnet/minecraft/client/Camera;FFFFLcom/mojang/blaze3d/shaders/FogShape;)V"))
    private static void setupFog2(Camera camera, FogRenderer.FogMode fogMode, float dist, boolean p_234176_, float p_234177_, CallbackInfo ci) {
        FogType fogType = camera.getFluidInCamera();
        if (fogType != FogType.LAVA && fogType != FogType.POWDER_SNOW && fogType != FogType.WATER && !sw$priorityFogFunction(camera.getEntity(), dist)) {
            int renderDistance = Minecraft.getInstance().options.getEffectiveRenderDistance();
//            float start = 0 + Config.FOG_START.get().floatValue();
//            float start;
//            if (Config.BOOL_1.get()) {
//                start = (renderDistance < 6 ? 8 : renderDistance < 10 ? 16 : 48) + Config.FOG_START.get().floatValue();
//            } else {
//                start = (renderDistance < 6 ? 16 : renderDistance < 10 ? 32 : 70) + Config.FOG_START.get().floatValue();
//            }

            float start = (renderDistance < 6 ? 8 : renderDistance < 10 ? 16 : 48) + Config.FOG_START.get().floatValue();
            float end = 16 * renderDistance + Config.FOG_END.get().floatValue();
            FogShape fogShape = p_234176_ ? FogShape.SPHERE : FogShape.CYLINDER;

            RenderSystem.setShaderFogStart(start);
            RenderSystem.setShaderFogEnd(end);
            RenderSystem.setShaderFogShape(fogShape);
        }
    }

    @Unique // Виклик статично метода через рефлексію, все що потрібно, це дізнатися чи повертає метод який небудь об'єкт, чи null
    private static boolean sw$priorityFogFunction(Entity entity, float dist) {
        try {
            Method m = FogRenderer.class.getDeclaredMethod("getPriorityFogFunction", Entity.class, float.class);
            m.setAccessible(true);
            Object result = m.invoke(null, entity, dist);
            return result != null;
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            return false;
        }
    }
}
