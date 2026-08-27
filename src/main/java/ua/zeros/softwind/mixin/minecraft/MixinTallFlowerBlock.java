package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.Config;

/// Виправляє розміни AABB для взаємодії, та додає можливість вимикати подвоєння квітки з кістковим борошном
@SuppressWarnings("deprecation")
@Mixin(TallFlowerBlock.class)
public class MixinTallFlowerBlock extends DoublePlantBlock {
    public MixinTallFlowerBlock(Properties properties) { super(properties); }

    @Unique private static final VoxelShape SW$SHAPE_TOP = Block.box(3.0D, 0.0D, 3.0D, 13.0D, 8.0D, 13.0D);
    @Unique private static final VoxelShape SW$SHAPE_LOWER = Block.box(3.0D, 0.0D, 3.0D, 13.0D, 16.0D, 13.0D);

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, @NotNull BlockGetter blockGetter, @NotNull BlockPos blockPos, @NotNull CollisionContext collisionContext) {
        Vec3 vec3 = blockState.getOffset(blockGetter, blockPos);
        return blockState.getValue(HALF) == DoubleBlockHalf.LOWER ? SW$SHAPE_LOWER.move(vec3.x, vec3.y, vec3.z) : SW$SHAPE_TOP.move(vec3.x, vec3.y, vec3.z);
    }

    @Inject(method = "isValidBonemealTarget", at = @At("HEAD"), cancellable = true)
    public void isValidBonemealTarget(LevelReader levelReader, BlockPos blockPos, BlockState blockState, boolean p_57306_, CallbackInfoReturnable<Boolean> cir) {
        if (!Config.CAN_DOUBLE_FLOWER_WITH_BONE_MEAL.get()) cir.setReturnValue(false);
    }

    @Inject(method = "isBonemealSuccess", at = @At("HEAD"), cancellable = true)
    public void isBonemealSuccess(Level level, RandomSource randomSource, BlockPos blockPos, BlockState blockState, CallbackInfoReturnable<Boolean> cir) {
        if (!Config.CAN_DOUBLE_FLOWER_WITH_BONE_MEAL.get()) cir.setReturnValue(false);
    }

    @Inject(method = "performBonemeal", at = @At("HEAD"), cancellable = true)
    public void performBonemeal(ServerLevel serverLevel, RandomSource randomSource, BlockPos blockPos, BlockState p_222571_, CallbackInfo ci) {
        if (!Config.CAN_DOUBLE_FLOWER_WITH_BONE_MEAL.get()) ci.cancel();
    }
}
