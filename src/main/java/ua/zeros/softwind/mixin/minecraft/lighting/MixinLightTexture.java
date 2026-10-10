package ua.zeros.softwind.mixin.minecraft.lighting;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.FastColor;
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
import ua.zeros.softwind.server.ModGameRules;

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


            int blood_moon_color = this.minecraft.level.getGameRules().getRule(ModGameRules.BLOOD_MOON_COLOR).get();
            float bloodMoonR = Config.BLOOD_MOON_COLOR_DEBUG.get() ? Config.BLOOD_MOON_COLOR.getR() : FastColor.ARGB32.red(blood_moon_color) / 255.0F;
            float bloodMoonG = Config.BLOOD_MOON_COLOR_DEBUG.get() ? Config.BLOOD_MOON_COLOR.getG() : FastColor.ARGB32.green(blood_moon_color) / 255.0F;
            float bloodMoonB = Config.BLOOD_MOON_COLOR_DEBUG.get() ? Config.BLOOD_MOON_COLOR.getB() : FastColor.ARGB32.blue(blood_moon_color) / 255.0F;
            Vector3f skyLightColor = new Vector3f(bloodMoonR, bloodMoonG, bloodMoonB);
            Vector3f baseShadowColor = new Vector3f(Config.LIGHT_MAP_DARK_COLOR.get().floatValue() * Math.max(1, 3 * gamma)); // стандартний колір 0.117647F // gamma збільшує значення кольору у 3 рази
            Vector3f targetShadowColor = new Vector3f(1.0F);
            Vector3f targetSkyColor = new Vector3f(1.00F).lerp(baseShadowColor, 1 - ((skyDarken * 100 - 20) / 80)  );
            Vector3f tmpColor = new Vector3f();
            for (int y = 0; y < 16; ++y) {

                float stepY = y >= offsetY ? Mth.clamp((y - offsetY) / (15F - skyWhiteSize - offsetY), 0, 1.0F) : 0.0F;
                Vector3f tmpSkyTarget = new Vector3f(baseShadowColor).lerp(targetSkyColor, sw$easeInOutSine(stepY));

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

            // встановлення першого пікселя дуже темним, щоб печери були екстремально темними
            if (!hasNightVision) this.lightPixels.setPixelRGBA(0, 0, 0xFF000000 | 13 << 16 | 13 << 8 | 13);

            this.lightTexture.upload();
            this.minecraft.getProfiler().pop();
        }
    }

    @Unique private static float sw$easeInQuad(float i) {
        return i * i;
    }

//    @Unique private static float sw$easeInExpo(float i) {
//        return i == 0 ? 0 : (float) Math.pow(2, 10 * (i - 1));
//    }
//
//    @Unique private static float sw$easeOutCubic(float i) {
//        return 1 - (float) Math.pow(1 - i, 3);
//    }
//
//    @Unique private static float sw$easeInOutCubic(float i) { // непоганий результат
//        return i < 0.5 ? 4 * i * i * i : 1 - (float) Math.pow(-2 * i + 2, 3) / 2;
//    }

    @Unique private static float sw$easeInOutSine(float i) { // непоганий результат
        return  -(float)(Math.cos(Math.PI * i) - 1) / 2;
    }


    @Unique private static float sw$easeInSine(float i) {
        return 1 - Mth.cos(i * Mth.PI / 2);
    }

    @Inject(method = "updateLightTexture", at = @At("HEAD"), cancellable = true)
    public void updateLightTexture(float deltaTime, CallbackInfo ci) {
        if (Config.CUSTOM_LIGHT_TEXTURE.get()) {
            this.softwind$customUpdateLightTexture();
            ci.cancel();
        }
    }
}
