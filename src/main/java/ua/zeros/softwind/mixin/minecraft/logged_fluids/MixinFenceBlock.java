package ua.zeros.softwind.mixin.minecraft.logged_fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.interfaces.ISimpleFluidloggedBlock;
import ua.zeros.softwind.server.ModBlockStateProperties;

// Повна реалізація без MixinFluidBaseImplement, через відмінності у сигнатурі для деяких методів як от modifyProperties
@Mixin(FenceBlock.class)
public abstract class MixinFenceBlock extends CrossCollisionBlock implements ISimpleFluidloggedBlock {
    @Shadow public abstract boolean connectsTo(BlockState blockState, boolean p_53331_, Direction direction);

    @SuppressWarnings("DataFlowIssue") public MixinFenceBlock() { super(0, 0, 0, 0, 0, null); }

    @Inject(method = "<init>*", at = @At("RETURN"))
    public void init(CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.EMPTY));
    }

    @ModifyArg(method = "<init>*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/CrossCollisionBlock;<init>(FFFFFLnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static Properties modifyProperties(BlockBehaviour.Properties properties) {
        return properties.lightLevel((blockState) -> blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).getLightLevel());
    }

    @Inject(method = "createBlockStateDefinition", at = @At("RETURN"))
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateBuilder, CallbackInfo ci) {
        stateBuilder.add(ModBlockStateProperties.FLUIDLOGGED);
    }

    @Override
    public @NotNull FluidState getFluidState(BlockState blockState) {
        Fluid fluid = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).getFluid();
        return fluid != Fluids.EMPTY ? ((FlowingFluid)fluid).getSource(false) : super.getFluidState(blockState);
    }


    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SuppressWarnings("DataFlowIssue")
    @Inject(method = "getStateForPlacement", at = @At("HEAD"), cancellable = true)
    public void getStateForPlacement(BlockPlaceContext placeContext, CallbackInfoReturnable<BlockState> cir) {
        BlockGetter blockgetter = placeContext.getLevel();
        BlockPos blockpos = placeContext.getClickedPos();

        FluidState fluidstate = placeContext.getLevel().getFluidState(placeContext.getClickedPos());
        FluidLoggedType fluidLoggedType = FluidLoggedType.getTypeFromFluid(fluidstate.getType());
        boolean haveFluids = fluidLoggedType != FluidLoggedType.EMPTY;

        BlockPos blockpos1 = blockpos.north();
        BlockPos blockpos2 = blockpos.east();
        BlockPos blockpos3 = blockpos.south();
        BlockPos blockpos4 = blockpos.west();
        BlockState blockstate = blockgetter.getBlockState(blockpos1);
        BlockState blockstate1 = blockgetter.getBlockState(blockpos2);
        BlockState blockstate2 = blockgetter.getBlockState(blockpos3);
        BlockState blockstate3 = blockgetter.getBlockState(blockpos4);

        cir.setReturnValue(super.getStateForPlacement(placeContext)
                .setValue(NORTH, this.connectsTo(blockstate, blockstate.isFaceSturdy(blockgetter, blockpos1, Direction.SOUTH), Direction.SOUTH))
                .setValue(EAST, this.connectsTo(blockstate1, blockstate1.isFaceSturdy(blockgetter, blockpos2, Direction.WEST), Direction.WEST))
                .setValue(SOUTH, this.connectsTo(blockstate2, blockstate2.isFaceSturdy(blockgetter, blockpos3, Direction.NORTH), Direction.NORTH))
                .setValue(WEST, this.connectsTo(blockstate3, blockstate3.isFaceSturdy(blockgetter, blockpos4, Direction.EAST), Direction.EAST))
                .setValue(WATERLOGGED, haveFluids)
                .setValue(ModBlockStateProperties.FLUIDLOGGED, fluidLoggedType));
    }

    @SuppressWarnings("deprecation")
    @Inject(method = "updateShape", at = @At("HEAD"), cancellable = true)
    public void updateShape(BlockState blockState, Direction direction, BlockState blockState1, LevelAccessor levelAccessor, BlockPos blockPos, BlockPos blockPos1, CallbackInfoReturnable<BlockState> cir) {
        FluidLoggedType fluidLoggedType = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED);
        if (!fluidLoggedType.isEmpty()) {
            levelAccessor.scheduleTick(blockPos, fluidLoggedType.getFluid(), fluidLoggedType.getFluid().getTickDelay(levelAccessor));
        }

        cir.setReturnValue(direction.getAxis().getPlane() == Direction.Plane.HORIZONTAL ? blockState.setValue(PROPERTY_BY_DIRECTION.get(direction), this.connectsTo(blockState1, blockState1.isFaceSturdy(levelAccessor, blockPos1, direction.getOpposite()), direction.getOpposite())) : super.updateShape(blockState, direction, blockState1, levelAccessor, blockPos, blockPos1));
    }
}
