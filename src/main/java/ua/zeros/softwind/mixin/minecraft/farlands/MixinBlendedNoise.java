package ua.zeros.softwind.mixin.minecraft.farlands;

import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.server.ServerUtils;

/// Далекі землі з можливістю налаштовувати їхній початок
@SuppressWarnings("deprecation")
@Mixin(BlendedNoise.class)
public class MixinBlendedNoise {
    @Shadow @Final private double xzMultiplier;
    @Shadow @Final private double yMultiplier;
    @Shadow @Final private double xzFactor;
    @Shadow @Final private double yFactor;
    @Shadow @Final private double smearScaleMultiplier;
    @Shadow @Final private PerlinNoise mainNoise;
    @Shadow @Final private PerlinNoise minLimitNoise;
    @Shadow @Final private PerlinNoise maxLimitNoise;

    @Inject(method = "compute", at = @At("HEAD"), cancellable = true)
    public void compute(DensityFunction.FunctionContext context, CallbackInfoReturnable<Double> cir) {
        int customFarlandsStart = ServerUtils.getFarlandsStart();
        int originalFarlandsStart = ServerUtils.FARLANDS_START;
        double offsetX = 0.0;
        double offsetZ = 0.0;

        int blockX = context.blockX();
        int blockZ = context.blockZ();

        boolean isFarlands = false;
        if (Math.abs(blockX) >= customFarlandsStart) {
            offsetX = Math.signum(blockX) * (originalFarlandsStart - customFarlandsStart);
            isFarlands = true;
        }
        if (Math.abs(blockZ) >= customFarlandsStart) {
            offsetZ = Math.signum(blockZ) * (originalFarlandsStart - customFarlandsStart);
            isFarlands = true;
        }

        double d0 = (blockX + offsetX) * this.xzMultiplier;
        double d1 = (double)context.blockY() * this.yMultiplier;
        double d2 = (blockZ + offsetZ) * this.xzMultiplier;
        double d3 = d0 / this.xzFactor;
        double d4 = d1 / this.yFactor;
        double d5 = d2 / this.xzFactor;
        double d6 = this.yMultiplier * this.smearScaleMultiplier;
        double d7 = d6 / this.yFactor;
        double d8 = 0.0D;
        double d9 = 0.0D;
        double d10 = 0.0D;
        double d11 = 1.0D;

        for(int i = 0; i < 8; ++i) {
            ImprovedNoise improvednoise = this.mainNoise.getOctaveNoise(i);
            if (improvednoise != null) {
                if (isFarlands) {
                    d10 += improvednoise.noise(d3 * d11, d4 * d11, d5 * d11, d7 * d11, d4 * d11) / d11;
                } else {
                    d10 += improvednoise.noise(PerlinNoise.wrap(d3 * d11), PerlinNoise.wrap(d4 * d11), PerlinNoise.wrap(d5 * d11), d7 * d11, d4 * d11) / d11;
                }
            }

            d11 /= 2.0D;
        }

        double d16 = (d10 / 10.0D + 1.0D) / 2.0D;
        boolean flag1 = d16 >= 1.0D;
        boolean flag2 = d16 <= 0.0D;
        d11 = 1.0D;

        for(int j = 0; j < 16; ++j) {
            double d12 = isFarlands ? d0 * d11 : PerlinNoise.wrap(d0 * d11);
            double d13 = isFarlands ? d1 * d11 : PerlinNoise.wrap(d1 * d11);
            double d14 = isFarlands ? d2 * d11 : PerlinNoise.wrap(d2 * d11);
            double d15 = d6 * d11;
            if (!flag1) {
                ImprovedNoise octaveNoise = this.minLimitNoise.getOctaveNoise(j);
                if (octaveNoise != null) {
                    d8 += octaveNoise.noise(d12, d13, d14, d15, d1 * d11) / d11;
                }
            }

            if (!flag2) {
                ImprovedNoise octaveNoise = this.maxLimitNoise.getOctaveNoise(j);
                if (octaveNoise != null) {
                    d9 += octaveNoise.noise(d12, d13, d14, d15, d1 * d11) / d11;
                }
            }

            d11 /= 2.0D;
        }

        cir.setReturnValue(Mth.clampedLerp(d8 / 512.0D, d9 / 512.0D, d16) / 128.0D);
    }
}
