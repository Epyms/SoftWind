package ua.zeros.softwind.mixin.minecraft.chest;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Скриня тепер буде відкриватися навіть якщо над нею є блок який її блокує
// Змінені розміри скрині
@SuppressWarnings("unused")
@Mixin(ChestBlock.class)
public class MixinChestBlock {

    @Shadow @Final protected static final VoxelShape NORTH_AABB = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.99D, 16.0D);
    @Shadow @Final protected static final VoxelShape SOUTH_AABB = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.99D, 16.0D);
    @Shadow @Final protected static final VoxelShape WEST_AABB = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.99D, 16.0D);
    @Shadow @Final protected static final VoxelShape EAST_AABB = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.99D, 16.0D);
    @Shadow @Final protected static final VoxelShape AABB = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.99D, 16.0D);

    @Inject(method = "isBlockedChestByBlock", at = @At("HEAD"), cancellable = true)
    private static void isBlockedChestByBlock(BlockGetter blockGetter, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "getRenderShape", at = @At("HEAD"), cancellable = true)
    public void getRenderShape(BlockState p_51567_, CallbackInfoReturnable<RenderShape> cir) {
        cir.setReturnValue(RenderShape.MODEL);
    }
}
