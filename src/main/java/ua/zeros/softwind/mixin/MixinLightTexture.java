package ua.zeros.softwind.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.interfaces.SWClientLevel;

// змінює алгоритм карти освітлення, вона тепер чорно біла, та має більш яскраве освітлення в ночі та більше тіней під деревами
@Mixin(LightTexture.class)
public abstract class MixinLightTexture {

    @Shadow private boolean updateLightTexture;
    @Shadow @Final private Minecraft minecraft;
    @Shadow @Final private NativeImage lightPixels;
    @Shadow @Final private DynamicTexture lightTexture;
    @Shadow private static void clampColor(Vector3f p_254122_) {}

    @Unique
    public void softwind$customUpdateLightTexture() {
        if (this.updateLightTexture) {
            this.updateLightTexture = false;
            this.minecraft.getProfiler().push("lightTex");

            ClientLevel clientlevel = this.minecraft.level;
            if (!(clientlevel instanceof SWClientLevel swClientLevel) || this.minecraft.player == null) return;

            float gamma = this.minecraft.options.gamma().get().floatValue();
            boolean hasNightVision = this.minecraft.player.hasEffect(MobEffects.NIGHT_VISION);
            float skyDarken = clientlevel.getSkyDarken(1.0F);

            int offsetX = Config.LIGHT_MAP_DARK_X_SIZE.get();
            int offsetY = Config.LIGHT_MAP_DARK_Y_SIZE.get();
            int whiteSize = 3; // Math.max(0, Math.min(15, Config.INT_1.get()));
            int skyWhiteSize = 0;

            float bloodMoonR = Config.BLOOD_MOON_COLOR.getR();
            float bloodMoonG = Config.BLOOD_MOON_COLOR.getG();
            float bloodMoonB = Config.BLOOD_MOON_COLOR.getB();
            Vector3f skyLightColor = new Vector3f(bloodMoonR, bloodMoonG, bloodMoonB);
            Vector3f baseShadowColor = new Vector3f(Config.LIGHT_MAP_DARK_COLOR.get().floatValue() * Math.max(1, 3 * gamma)); // стандартний колір 0.117647F // gamma збільшує значення кольору у 3 рази
            Vector3f targetShadowColor = new Vector3f(1.0F);
            Vector3f targetSkyColor = new Vector3f(1.00F).lerp(baseShadowColor, 1 - ((skyDarken * 100 - 20) / 80)  );
            Vector3f tmpColor = new Vector3f();
            for (int y = 0; y < 16; ++y) {

                float stepY = y >= offsetY ? Mth.clamp((y - offsetY) / (15F - skyWhiteSize - offsetY), 0, 1.0F) : 0.0F;
                Vector3f tmpSkyTarget = new Vector3f(baseShadowColor).lerp(targetSkyColor, sw$easeInQuad(stepY));

                float sky = y > 2 ? (y - 2) / (15F - 2) : 0;
                sky = sw$easeInSine(sky);

                for (int x = 0; x < 16; ++x) {
                    tmpColor.set(y >= offsetY ? tmpSkyTarget : baseShadowColor);
                    tmpColor.lerp(skyLightColor, swClientLevel.sw$getBloodMoonLevel() * sky / 4);
                    targetShadowColor.set(1.0F);

                    float step = x >= offsetX ? Mth.clamp((x - offsetX) / (15F - whiteSize - offsetX), 0, 1.0F) : 0.0F;
                    if (x >= (15F - whiteSize)) step = 1.0F;

                    if (targetShadowColor.x() != 1.0F) targetShadowColor.lerp(skyLightColor, swClientLevel.sw$getBloodMoonLevel() * sky / 4);
                    tmpColor.lerp(targetShadowColor, sw$easeInQuad(step));

                    if (hasNightVision) tmpColor.lerp(targetShadowColor, 0.7F);

                    clampColor(tmpColor);
                    tmpColor.mul(255.0F);

                    int r = (int) tmpColor.x();
                    int g = (int) tmpColor.y();
                    int b = (int) tmpColor.z();
                    this.lightPixels.setPixelRGBA(x, y, 0xFF000000 | b << 16 | g << 8 | r);
                }
            }

            this.lightTexture.upload();
            this.minecraft.getProfiler().pop();
        }
    }

    @Unique private static float sw$easeInQuad(float i) {
        return i * i;
    }
    @Unique private static float sw$easeInSine(float i) {
        return 1 - Mth.cos(i * Mth.PI / 2);
    }

    @Inject(method = "updateLightTexture", at = @At("HEAD"), cancellable = true)
    public void updateLightTexture(float deltaTime, CallbackInfo ci) {
        if (Config.ENABLE_CUSTOM_LIGHT_TEXTURE.get()) {
            this.softwind$customUpdateLightTexture();
            ci.cancel();
        }
    }

//    @Shadow private float blockLightRedFlicker;
//    @Shadow @Final private GameRenderer renderer;
//    @Shadow protected abstract float getDarknessGamma(float p_234320_);
//    @Shadow protected abstract float notGamma(float p_109893_);
//    @SuppressWarnings("DataFlowIssue")
//    @Unique
//    public void softwind$customUpdateLightTexture(float deltaTime) {
//        if (this.updateLightTexture) {
//            this.updateLightTexture = false;
//            this.minecraft.getProfiler().push("lightTex");
//
//            ClientLevel clientlevel = this.minecraft.level;
//            if (!(clientlevel instanceof SWClientLevel swClientLevel)) return;
////            if (!(clientlevel.getLevelData() instanceof SWClientLevelData swClientLevelData)) return;
//
//            float skyDarken = clientlevel.getSkyDarken(1.0F);
//            float skyFlash;
//            if (clientlevel.getSkyFlashTime() > 0) { // блискавка?
//                skyFlash = 1.0F;
//            } else {
//                skyFlash = skyDarken * 0.95F + 0.05F;
//            }
//
//            float darknessEffect = this.minecraft.options.darknessEffectScale().get().floatValue();
//            float darknessGamma = this.getDarknessGamma(deltaTime) * darknessEffect;
////                float f4 = this.calculateDarknessScale(this.minecraft.player, darknessGamma, deltaTime) * darknessEffect;
//            float waterVision = this.minecraft.player.getWaterVision();
//            float darknessVision;
//            if (this.minecraft.player.hasEffect(MobEffects.NIGHT_VISION)) {
//                darknessVision = GameRenderer.getNightVisionScale(this.minecraft.player, deltaTime) * 0.8F; // зменшення ефекту від нічного бачення
//            } else if (waterVision > 0.0F && this.minecraft.player.hasEffect(MobEffects.CONDUIT_POWER)) {
//                darknessVision = waterVision;
//            } else {
//                darknessVision = 0.0F;
//            }
//
//            ///  Колір Кривавого Місяця  ///////////////////////////////////////////////////////////////////////////////
//            float bloodMoonR = Config.BLOOD_MOON_COLOR.getR();
//            float bloodMoonG = Config.BLOOD_MOON_COLOR.getG();
//            float bloodMoonB = Config.BLOOD_MOON_COLOR.getB();
//            Vector3f skyLightColor = new Vector3f(skyDarken, skyDarken, skyDarken)
//                    .lerp(new Vector3f(1.0F, 1.0F, 1.0F), 0.35F) // для правильного затемнення
//                    .lerp(new Vector3f(bloodMoonR, bloodMoonG, bloodMoonB), swClientLevel.sw$getBloodMoonLevel());
//
//            float redFlicker = this.blockLightRedFlicker + 1.5F;
//            Vector3f lightFinalColor = new Vector3f();
//
//            for (int i = 0; i < 16; ++i) {
//                for (int j = 0; j < 16; ++j) {
//                    float f8 = getBrightness(clientlevel.dimensionType(), i) * skyFlash;
//                    float f9 = getBrightness(clientlevel.dimensionType(), j) * redFlicker;
////                        float f10 = f9 * ((f9 * 0.6F + 0.4F) * 0.6F + 0.4F);
////                        float f11 = f9 * (f9 * f9 * 0.6F + 0.4F);
////                        lightFinalColor.set(f9, f10, f11);
//                    lightFinalColor.set(f9, f9, f9);
//                    boolean forceBrightLightmap = clientlevel.effects().forceBrightLightmap(); // примусове визначення кольору, залежно від виміру, задано тільки для Енду
//                    if (forceBrightLightmap) {
//                        lightFinalColor.lerp(new Vector3f(1.0F, 1.0F, 1.0F), 0.25F);
//                        clampColor(lightFinalColor);
//                    } else {
////                            Vector3f finalSkyLightColor = (new Vector3f(skyLightColor)).mul(Config.MINI_DOUBLE.get().floatValue());
//                        Vector3f finalSkyLightColor = (new Vector3f(skyLightColor)).mul(f8);
//
//                        lightFinalColor.add(finalSkyLightColor);
//                        lightFinalColor.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
//                        if (this.renderer.getDarkenWorldAmount(deltaTime) > 0.0F) {
//                            float f12 = this.renderer.getDarkenWorldAmount(deltaTime);
////                                Vector3f vector3f3 = (new Vector3f(lightFinalColor)).mul(0.7F, 0.6F, 0.6F);
//                            Vector3f vector3f3 = (new Vector3f(lightFinalColor)).mul(0.6F, 0.6F, 0.6F);
//                            lightFinalColor.lerp(vector3f3, f12);
//                        }
//                    }
//
////                        clientlevel.effects().adjustLightmapColors(clientlevel, deltaTime, skyDarken, redFlicker, f8, j, i, lightFinalColor);
//
//                    if (darknessVision > 0.0F) {
//                        float f13 = Math.max(lightFinalColor.x(), Math.max(lightFinalColor.y(), lightFinalColor.z()));
//                        if (f13 < 1.0F) {
//                            float f15 = 1.0F / f13;
//                            Vector3f vector3f5 = (new Vector3f(lightFinalColor)).mul(f15);
//                            lightFinalColor.lerp(vector3f5, darknessVision);
//                        }
//                    }
//
////                        if (!forceBrightLightmap) {
////                            if (f4 > 0.0F) {
////                                lightFinalColor.add(-f4, -f4, -f4);
////                            }
////
////                            clampColor(lightFinalColor);
////                        }
//
//                    clampColor(lightFinalColor);
//
//                    float gamma = this.minecraft.options.gamma().get().floatValue();
//                    Vector3f vector3f4 = new Vector3f(this.notGamma(lightFinalColor.x), this.notGamma(lightFinalColor.y), this.notGamma(lightFinalColor.z));
//                    lightFinalColor.lerp(vector3f4, Math.max(0.0F, gamma - darknessGamma));
//                    lightFinalColor.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
//                    clampColor(lightFinalColor);
//                    lightFinalColor.mul(255.0F); // множення для отримання значень кольорів від 0 до 255
//                    int r = (int) lightFinalColor.x();
//                    int g = (int) lightFinalColor.y();
//                    int b = (int) lightFinalColor.z();
////                        -16777216 у двійковому вигляді: 0xFF000000
////                        AA RR GG BB
////                        FF 00 00 00
//
////                        r = (int) (255 * Config.COLOR_1.getR());
////                        g = (int) (255 * Config.COLOR_1.getG());
////                        b = (int) (255 * Config.COLOR_1.getB());
//
//                    this.lightPixels.setPixelRGBA(j, i, 0xFF000000 | b << 16 | g << 8 | r); // з якоїсь причини, тут переплутаний порядок кольорів, прозорість | синій | зелений | червоний
//                }
//            }
//
//            this.lightTexture.upload();
//            this.minecraft.getProfiler().pop();
//
//        }
//    }
}
