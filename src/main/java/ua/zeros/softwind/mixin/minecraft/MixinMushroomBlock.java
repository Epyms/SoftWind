package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Гриби можуть розростатися нескінченно та мають зміщення на блоках, також тепер на них впливає тільки освітлення від блоків
@Mixin(MushroomBlock.class)
public class MixinMushroomBlock {
    @Shadow @Final protected static VoxelShape SHAPE;

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BushBlock;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static BlockBehaviour.Properties modifyProperties(BlockBehaviour.Properties properties) {
        return properties.offsetType(BlockBehaviour.OffsetType.XZ);
    }

    @Inject(method = "getShape", at = @At("HEAD"), cancellable = true)
    public void getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext, CallbackInfoReturnable<VoxelShape> cir) {
        Vec3 vec3 = blockState.getOffset(blockGetter, blockPos);
        cir.setReturnValue(SHAPE.move(vec3.x, vec3.y, vec3.z));
    }

    @Redirect(method = "canSurvive", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/LevelReader;getRawBrightness(Lnet/minecraft/core/BlockPos;I)I"))
    public int brightness(LevelReader instance, BlockPos blockPos, int i) {
        return instance.getBrightness(LightLayer.BLOCK, blockPos);
    }

    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos pos, RandomSource randomSource, CallbackInfo ci) {
        if (randomSource.nextInt(20) == 0) {
            BlockPos blockpos1 = pos.offset(randomSource.nextInt(3) - 1, randomSource.nextInt(2) - randomSource.nextInt(2), randomSource.nextInt(3) - 1);
            int skyBrightness = serverLevel.getBrightness(LightLayer.SKY, pos);
            if (skyBrightness >= 13) return; // розростаються тільки в темних ділянках небесного освітлення

            for(int k = 0; k < 4; ++k) {
                if (serverLevel.isEmptyBlock(blockpos1) && blockState.canSurvive(serverLevel, blockpos1)) {
                    pos = blockpos1;
                }

                blockpos1 = pos.offset(randomSource.nextInt(3) - 1, randomSource.nextInt(2) - randomSource.nextInt(2), randomSource.nextInt(3) - 1);
            }

            if (serverLevel.isEmptyBlock(blockpos1) && blockState.canSurvive(serverLevel, blockpos1)) {
                serverLevel.setBlock(blockpos1, blockState, 2);
            }
        }
        ci.cancel();
    }
}
