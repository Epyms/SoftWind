package ua.zeros.softwind.mixin.minecraft.skycolor;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.CubicSampler;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.client.ClientHooks;
import ua.zeros.softwind.interfaces.SWClientLevel;
import ua.zeros.softwind.server.ModGameRules;

import java.util.function.Supplier;

// Змінює колір нічного неба, також змінює колір хмар під колір неба
@Mixin(ClientLevel.class)
public abstract class MixinClientLevel extends Level  {

    protected MixinClientLevel(WritableLevelData p_270739_, ResourceKey<Level> p_270683_, RegistryAccess p_270200_, Holder<DimensionType> p_270240_, Supplier<ProfilerFiller> p_270692_, boolean p_270904_, boolean p_270470_, long p_270248_, int p_270466_) {
        super(p_270739_, p_270683_, p_270200_, p_270240_, p_270692_, p_270904_, p_270470_, p_270248_, p_270466_);
    }


    @SuppressWarnings("PointlessArithmeticExpression")
    @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
    public void getSkyColor(Vec3 cameraPos, float partialTick, CallbackInfoReturnable<Vec3> cir) {
        float f = this.getTimeOfDay(partialTick);

        Vec3 vec3 = cameraPos.subtract(2.0D, 2.0D, 2.0D).scale(0.25D);
        BiomeManager biomemanager = this.getBiomeManager();

        Vec3 skyColor;

        if (Config.ENABLE_CUSTOM_SKY_COLOR.get()) {
            skyColor = new Vec3(Config.SKY_COLOR.get());
//            System.out.println(Config.SKY_COLOR.getIntR() << 16 | Config.SKY_COLOR.getIntG() << 8 | Config.SKY_COLOR.getIntB());
        } else {
            skyColor = CubicSampler.gaussianSampleVec3(vec3, (x, y, z) -> Vec3.fromRGB24(biomemanager.getNoiseBiomeAtQuart(x, y, z).value().getSkyColor()));
        }

        float f1 = Mth.cos(f * ((float) Math.PI * 2F)) * 2.0F + 0.5F;
        f1 = Mth.clamp(f1, 0.0F, 1.0F);

        ///  Зміна кольору нічного неба  ///////////////////////////////////////////////////////////////////////////////
        float f2, f3, f4;
        if (Config.ENABLE_CUSTOM_NIGHT_SKY_COLOR.get()) {
            Vec3 customColor = new Vec3(Config.NIGHT_SKY_COLOR.get());
            f2 = (float) skyColor.x * f1 + (float) customColor.x * (1 - f1);
            f3 = (float) skyColor.y * f1 + (float) customColor.y * (1 - f1);
            f4 = (float) skyColor.z * f1 + (float) customColor.z * (1 - f1);
        } else {
            ///  Колір та рендер місяця  ///////////////////////////////////////////////////////////////////////
            if (this instanceof SWClientLevel swClientLevel) {
                Vector3f blood_sky_color = Config.BLOOD_MOON_COLOR_DEBUG.get() ? Config.BLOOD_MOON_SKY_COLOR.get() : ClientHooks.unpackColor(((ClientLevel)(Object)this).getGameRules().getRule(ModGameRules.BLOOD_MOON_SKY_COLOR).get());
                Vector3f moonColor = new Vector3f((float) skyColor.x * f1, (float) skyColor.y * f1, (float) skyColor.z * f1).lerp(blood_sky_color, swClientLevel.sw$getBloodMoonLevel());
                f2 = moonColor.x;
                f3 = moonColor.y;
                f4 = moonColor.z;
            } else {
                f2 = (float) skyColor.x * f1;
                f3 = (float) skyColor.y * f1;
                f4 = (float) skyColor.z * f1;
            }
        }
        /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////

        float f5 = this.getRainLevel(partialTick);
        if (f5 > 0.0F) {
            float f6 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.6F;
            float f7 = 1.0F - f5 * 0.75F;
            f2 = f2 * f7 + f6 * (1.0F - f7);
            f3 = f3 * f7 + f6 * (1.0F - f7);
            f4 = f4 * f7 + f6 * (1.0F - f7);
        }

        float f9 = this.getThunderLevel(partialTick);
        if (f9 > 0.0F) {
            float f10 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.2F;
            float f8 = 1.0F - f9 * 0.75F;
            f2 = f2 * f8 + f10 * (1.0F - f8);
            f3 = f3 * f8 + f10 * (1.0F - f8);
            f4 = f4 * f8 + f10 * (1.0F - f8);
        }

        int i = this.getSkyFlashTime();
        if (i > 0) {
            float f11 = (float) i - partialTick;
            if (f11 > 1.0F) {
                f11 = 1.0F;
            }

            f11 *= 0.45F;
            f2 = f2 * (1.0F - f11) + 0.8F * f11;
            f3 = f3 * (1.0F - f11) + 0.8F * f11;
            f4 = f4 * (1.0F - f11) + 1.0F * f11;
        }

        cir.setReturnValue(new Vec3(f2, f3, f4));
        cir.cancel();
    }

    @Inject(method = "getCloudColor", at = @At("HEAD"), cancellable = true)
    public void getCloudColor(float partialTick, CallbackInfoReturnable<Vec3> cir) {
        float f = this.getTimeOfDay(partialTick);
        float f1 = Mth.cos(f * ((float)Math.PI * 2F)) * 2.0F + 0.5F;
        f1 = Mth.clamp(f1, 0.0F, 1.0F);
        float f2 = 1.0F;
        float f3 = 1.0F;
        float f4 = 1.0F;
        float f5 = this.getRainLevel(partialTick);
        if (f5 > 0.0F) {
            float f6 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.6F;
            float f7 = 1.0F - f5 * 0.95F;
            f2 = f2 * f7 + f6 * (1.0F - f7);
            f3 = f3 * f7 + f6 * (1.0F - f7);
            f4 = f4 * f7 + f6 * (1.0F - f7);
        }

        ///  Зміна кольору хмар залежно від кольору нічного неба  //////////////////////////////////////////////////////
        if (Config.ENABLE_CUSTOM_NIGHT_SKY_COLOR.get()) {
            Vec3 customColor = new Vec3(Config.NIGHT_SKY_COLOR.get());
            f2 = (f2 * f1 * 0.9F + 0.1F)   + ((float) customColor.x * (1 - (f1 * 0.9F + 0.1F)));
            f3 = (f3 * f1 * 0.9F + 0.1F)   + ((float) customColor.y * (1 - (f1 * 0.9F + 0.1F)));
            f4 = (f4 * f1 * 0.85F + 0.15F) + ((float) customColor.z * (1 - (f1 * 0.85F + 0.15F)));
        } else {
            f2 *= f1 * 0.9F + 0.1F;
            f3 *= f1 * 0.9F + 0.1F;
            f4 *= f1 * 0.85F + 0.15F;
        }
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        float f9 = this.getThunderLevel(partialTick);
        if (f9 > 0.0F) {
            float f10 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.2F;
            float f8 = 1.0F - f9 * 0.95F;
            f2 = f2 * f8 + f10 * (1.0F - f8);
            f3 = f3 * f8 + f10 * (1.0F - f8);
            f4 = f4 * f8 + f10 * (1.0F - f8);
        }

        cir.setReturnValue(new Vec3(f2, f3, f4));
        cir.cancel();
    }


    @Shadow
    public int getSkyFlashTime() { return 0; }
}
