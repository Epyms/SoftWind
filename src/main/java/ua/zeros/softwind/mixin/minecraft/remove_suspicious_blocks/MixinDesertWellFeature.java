package ua.zeros.softwind.mixin.minecraft.remove_suspicious_blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.DesertWellFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// скасовує розміщення підозрілого піску
@Mixin(DesertWellFeature.class)
public class MixinDesertWellFeature {
    @Inject(method = "placeSusSand", at = @At("HEAD"), cancellable = true)
    private static void placeSusSand(WorldGenLevel worldGenLevel, BlockPos blockPos, CallbackInfo ci) {
        ci.cancel();
    }
}
