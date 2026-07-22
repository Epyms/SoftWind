package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.tags.SwTags;

// Скасовує замерзання води над блоками сульфуру та створення снігу
@Mixin(Biome.class)
public abstract class MixinBiome {
    @Shadow public abstract boolean warmEnoughToRain(BlockPos p_198907_);

    @Inject(method = "shouldFreeze(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Z)Z", at = @At("HEAD"), cancellable = true)
    public void shouldFreeze(LevelReader levelReader, BlockPos blockPos, boolean p_47483_, CallbackInfoReturnable<Boolean> cir) {
        if (this.warmEnoughToRain(blockPos)) {
            cir.setReturnValue(false);
        } else {
            if (blockPos.getY() >= levelReader.getMinBuildHeight() && blockPos.getY() < levelReader.getMaxBuildHeight() && levelReader.getBrightness(LightLayer.BLOCK, blockPos) < 10) {
                BlockState blockstate = levelReader.getBlockState(blockPos);
                FluidState fluidstate = levelReader.getFluidState(blockPos);
                if (fluidstate.getType() == Fluids.WATER && blockstate.getBlock() instanceof LiquidBlock) {
                    // Перевірка чи є на глибині до 4 блоків сульфур, якщо є, то вода не може замерзнути
                    for (int i = 0; i < 4; i++) {
                        BlockState state = levelReader.getBlockState(blockPos.below(i));
                        if (state.is(SwTags.STOP_FREEZING)) {
                            cir.setReturnValue(false);
                            return;
                        }
                    }

                    if (!p_47483_) {
                        cir.setReturnValue(true);
                        return;
                    }

                    boolean flag = levelReader.isWaterAt(blockPos.west()) && levelReader.isWaterAt(blockPos.east()) && levelReader.isWaterAt(blockPos.north()) && levelReader.isWaterAt(blockPos.south());
                    if (!flag) {
                        cir.setReturnValue(true);
                        return;
                    }
                }
            }

            cir.setReturnValue(false);
        }
    }

    @Inject(method = "shouldSnow", at = @At("HEAD"), cancellable = true)
    public void shouldSnow(LevelReader levelReader, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        if (this.warmEnoughToRain(blockPos)) {
            cir.setReturnValue(false);
        } else {
            if (blockPos.getY() >= levelReader.getMinBuildHeight() && blockPos.getY() < levelReader.getMaxBuildHeight() && levelReader.getBrightness(LightLayer.BLOCK, blockPos) < 10) {
                BlockState blockstate = levelReader.getBlockState(blockPos);
                if (levelReader.getBlockState(blockPos.below()).is(SwTags.STOP_FREEZING)) {
                    cir.setReturnValue(false);
                    return;
                }
                if ((blockstate.isAir() || blockstate.is(Blocks.SNOW)) && Blocks.SNOW.defaultBlockState().canSurvive(levelReader, blockPos)) {
                    cir.setReturnValue(true);
                    return;
                }
            }

            cir.setReturnValue(false);
        }
    }
}
