package ua.zeros.softwind.mixin.minecraft.logged_fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.interfaces.ISimpleFluidloggedBlock;
import ua.zeros.softwind.server.ModBlockStateProperties;

@Mixin(SlabBlock.class)
public class MixinSlabBlock extends Block {
    @SuppressWarnings("DataFlowIssue") public MixinSlabBlock() { super(null); }

    @Inject(method = "getStateForPlacement", at = @At("HEAD"), cancellable = true)
    public void getStateForPlacement(BlockPlaceContext placeContext, CallbackInfoReturnable<BlockState> cir) {
        BlockPos blockpos = placeContext.getClickedPos();
        BlockState blockstate = placeContext.getLevel().getBlockState(blockpos);
        if (blockstate.is(this)) {
            cir.setReturnValue(blockstate.setValue(SlabBlock.TYPE, SlabType.DOUBLE).setValue(SlabBlock.WATERLOGGED, false).setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.EMPTY));
        } else {
            FluidState fluidstate = placeContext.getLevel().getFluidState(blockpos);

            FluidLoggedType fluidLogged = FluidLoggedType.getTypeFromFluid(fluidstate.getType());
            boolean haveFluids = fluidLogged != FluidLoggedType.EMPTY;

            BlockState blockstate1 = this.defaultBlockState()
                    .setValue(SlabBlock.TYPE, SlabType.BOTTOM)
                    .setValue(SlabBlock.WATERLOGGED, haveFluids)
                    .setValue(ModBlockStateProperties.FLUIDLOGGED, fluidLogged);

            Direction direction = placeContext.getClickedFace();
            cir.setReturnValue(direction != Direction.DOWN && (direction == Direction.UP || !(placeContext.getClickLocation().y - (double)blockpos.getY() > 0.5D)) ? blockstate1 : blockstate1.setValue(SlabBlock.TYPE, SlabType.TOP));
        }
    }

    @Inject(method = "placeLiquid", at = @At("HEAD"), cancellable = true)
    public void placeLiquid(LevelAccessor levelAccessor, BlockPos blockPos, BlockState blockState, FluidState fluidState, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(blockState.getValue(SlabBlock.TYPE) != SlabType.DOUBLE && ISimpleFluidloggedBlock.placeLiquidStatic(levelAccessor, blockPos, blockState, fluidState));
    }

    @Inject(method = "canPlaceLiquid", at = @At("HEAD"), cancellable = true)
    public void canPlaceLiquid(BlockGetter blockGetter, BlockPos blockPos, BlockState blockState, Fluid fluid, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(blockState.getValue(SlabBlock.TYPE) != SlabType.DOUBLE && ISimpleFluidloggedBlock.canPlaceLiquidStatic(blockGetter, blockPos, blockState, fluid));
    }

    @SuppressWarnings("deprecation")
    @Inject(method = "updateShape", at = @At("HEAD"), cancellable = true)
    public void updateShape(BlockState blockState, Direction direction, BlockState blockState1, LevelAccessor levelAccessor, BlockPos blockPos, BlockPos blockPos1, CallbackInfoReturnable<BlockState> cir) {
        FluidLoggedType fluidLoggedType = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED);
        if (!fluidLoggedType.isEmpty()) {
            levelAccessor.scheduleTick(blockPos, fluidLoggedType.getFluid(), fluidLoggedType.getFluid().getTickDelay(levelAccessor));
        }

        cir.setReturnValue(super.updateShape(blockState, direction, blockState1, levelAccessor, blockPos, blockPos1));
    }
}
