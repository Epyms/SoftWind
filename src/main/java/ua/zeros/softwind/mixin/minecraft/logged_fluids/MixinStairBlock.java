package ua.zeros.softwind.mixin.minecraft.logged_fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.server.ModBlockStateProperties;

@SuppressWarnings({"DataFlowIssue", "deprecation"})
@Mixin(StairBlock.class)
public abstract class MixinStairBlock extends Block {
    @SuppressWarnings("DataFlowIssue") public MixinStairBlock() { super(null); }

    @Shadow private static StairsShape getStairsShape(BlockState p_56977_, BlockGetter p_56978_, BlockPos p_56979_) { return null; }

    @Inject(method = "getStateForPlacement", at = @At("HEAD"), cancellable = true)
    public void getStateForPlacement(BlockPlaceContext p_56872_, CallbackInfoReturnable<BlockState> cir) {
        Direction direction = p_56872_.getClickedFace();
        BlockPos blockpos = p_56872_.getClickedPos();
        FluidState fluidstate = p_56872_.getLevel().getFluidState(blockpos);

        FluidLoggedType fluidLoggedType = FluidLoggedType.getTypeFromFluid(fluidstate.getType());
        boolean haveFluids = fluidLoggedType != FluidLoggedType.EMPTY;

        BlockState blockstate = this.defaultBlockState()
                .setValue(StairBlock.FACING, p_56872_.getHorizontalDirection())
                .setValue(StairBlock.HALF, direction != Direction.DOWN && (direction == Direction.UP || !(p_56872_.getClickLocation().y - (double)blockpos.getY() > 0.5D)) ? Half.BOTTOM : Half.TOP)
                .setValue(StairBlock.WATERLOGGED, haveFluids)
                .setValue(ModBlockStateProperties.FLUIDLOGGED, fluidLoggedType);

        cir.setReturnValue(blockstate.setValue(StairBlock.SHAPE, getStairsShape(blockstate, p_56872_.getLevel(), blockpos)));
    }

    @Inject(method = "updateShape", at = @At("HEAD"), cancellable = true)
    public void updateShape(BlockState blockState, Direction p_56926_, BlockState p_56927_, LevelAccessor levelAccessor, BlockPos blockPos, BlockPos p_56930_, CallbackInfoReturnable<BlockState> cir) {
        FluidLoggedType fluidLoggedType = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED);
        if (!fluidLoggedType.isEmpty()) {
            levelAccessor.scheduleTick(blockPos, fluidLoggedType.getFluid(), fluidLoggedType.getFluid().getTickDelay(levelAccessor));
        }
        cir.setReturnValue(p_56926_.getAxis().isHorizontal() ? blockState.setValue(StairBlock.SHAPE, getStairsShape(blockState, levelAccessor, blockPos)) : super.updateShape(blockState, p_56926_, p_56927_, levelAccessor, blockPos, p_56930_));
    }
}
