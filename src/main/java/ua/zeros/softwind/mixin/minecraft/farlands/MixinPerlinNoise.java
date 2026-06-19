package ua.zeros.softwind.mixin.minecraft.farlands;

import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PerlinNoise.class)
public class MixinPerlinNoise {

    @Inject(method = "wrap", at = @At("HEAD"), cancellable = true)
    private static void wrap(double original, CallbackInfoReturnable<Double> cir) {
//        return p_75407_ - (double) Mth.lfloor(p_75407_ / 3.3554432E7D + 0.5D) * 3.3554432E7D;
        cir.setReturnValue(original);
    }

}
