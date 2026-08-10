package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Вимикає генерацію лави від -54 і до -65 якщо встановити у noise_settings шаблону lava = -1
@Mixin(NoiseBasedChunkGenerator.class)
public class MixinNoiseBasedChunkGenerator {
    @Unique
    private static final DensityFunction.SinglePointContext SW$SINGLE_CONTEXT = new DensityFunction.SinglePointContext(0, 0, 0);

    @Inject(method = "createFluidPicker", at = @At("HEAD"), cancellable = true)
    private static void createFluidPicker(NoiseGeneratorSettings generatorSettings, CallbackInfoReturnable<Aquifer.FluidPicker> cir) {
        DensityFunction lavaDensity = generatorSettings.noiseRouter().lavaNoise();
        Aquifer.FluidStatus lavaFluidStatus;
        if (lavaDensity.compute(SW$SINGLE_CONTEXT) == -1) {
            lavaFluidStatus = new Aquifer.FluidStatus(-54, Blocks.AIR.defaultBlockState());
        } else {
            lavaFluidStatus = new Aquifer.FluidStatus(-54, Blocks.LAVA.defaultBlockState());
        }

        int i = generatorSettings.seaLevel();
        Aquifer.FluidStatus fluidStatus = new Aquifer.FluidStatus(i, generatorSettings.defaultFluid());
        cir.setReturnValue((x, y, z) -> y < Math.min(-54, i) ? lavaFluidStatus : fluidStatus);
    }
}
