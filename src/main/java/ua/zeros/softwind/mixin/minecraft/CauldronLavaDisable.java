package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Казан більше не накопичує лаву зі сталактитів
@Mixin(CauldronBlock.class)
public class CauldronLavaDisable {
    @Inject(method = "receiveStalactiteDrip", at = @At("HEAD"), cancellable = true)
    protected void receiveStalactiteDrip(BlockState blockState, Level level, BlockPos blockPos, Fluid fluid, CallbackInfo ci) {
        if (fluid == Fluids.LAVA) ci.cancel();
    }
}
