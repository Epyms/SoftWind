package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.entity.block.PipeBlockEntity;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.interfaces.ISimpleFluidloggedBlock;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.server.data.PipeManagerData;

@SuppressWarnings({"deprecation", "NullableProblems"})
public class PipeBlock extends net.minecraft.world.level.block.PipeBlock implements EntityBlock, ISimpleFluidloggedBlock {
    public static final EnumProperty<FluidLoggedType> FLUIDLOGGED = ModBlockStateProperties.FLUIDLOGGED;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public PipeBlock(Properties properties) {
        super(0.25F, properties.lightLevel((blockState) -> blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).getLightLevel()));
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(NORTH, false)
                .setValue(EAST, false)
                .setValue(SOUTH, false)
                .setValue(WEST, false)
                .setValue(UP, false)
                .setValue(DOWN, false)
                .setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.EMPTY)
                .setValue(WATERLOGGED, false)
        );
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext placeContext) {
        return this.getStateForPlacement(placeContext.getLevel(), placeContext.getClickedPos());
    }

    public BlockState getStateForPlacement(BlockGetter blockGetter, BlockPos blockPos) {
        BlockPos below = blockPos.below();
        BlockPos above = blockPos.above();
        BlockPos north = blockPos.north();
        BlockPos east = blockPos.east();
        BlockPos south = blockPos.south();
        BlockPos west = blockPos.west();

        BlockState belowState = blockGetter.getBlockState(below);
        BlockState aboveState = blockGetter.getBlockState(above);
        BlockState northState = blockGetter.getBlockState(north);
        BlockState eastState = blockGetter.getBlockState(east);
        BlockState southState = blockGetter.getBlockState(south);
        BlockState westState = blockGetter.getBlockState(west);

        BlockState finalState = this.defaultBlockState()
                .setValue(DOWN,  belowState.is(this) || PipeManagerData.isContainer(blockGetter, below, Direction.UP))
                .setValue(UP,    aboveState.is(this) || PipeManagerData.isContainer(blockGetter, above, Direction.DOWN))
                .setValue(NORTH, northState.is(this) || PipeManagerData.isContainer(blockGetter, north, Direction.SOUTH))
                .setValue(EAST,   eastState.is(this) || PipeManagerData.isContainer(blockGetter, east,  Direction.WEST))
                .setValue(SOUTH, southState.is(this) || PipeManagerData.isContainer(blockGetter, south, Direction.NORTH))
                .setValue(WEST,   westState.is(this) || PipeManagerData.isContainer(blockGetter, west,  Direction.EAST));

        FluidState fluidstate = blockGetter.getFluidState(blockPos);
        FluidLoggedType fluidloggedtype = FluidLoggedType.getTypeFromFluid(fluidstate.getType());
        return finalState.setValue(WATERLOGGED, !fluidloggedtype.isEmpty()).setValue(FLUIDLOGGED, fluidloggedtype);
    }

    @Override
    public @NotNull BlockState updateShape(BlockState selfState, Direction direction, BlockState neighborSide, LevelAccessor levelAccessor, BlockPos selfPos, BlockPos neighborPos) {
        if (selfState.getValue(WATERLOGGED)) levelAccessor.scheduleTick(selfPos, Fluids.WATER, Fluids.WATER.getTickDelay(levelAccessor));
        if (!selfState.canSurvive(levelAccessor, selfPos)) {
            return super.updateShape(selfState, direction, neighborSide, levelAccessor, selfPos, neighborPos);
        } else {
            return selfState.setValue(PROPERTY_BY_DIRECTION.get(direction), neighborSide.is(this) || PipeManagerData.isContainer(levelAccessor, neighborPos, direction.getOpposite()));
        }
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockStateBuilder) {
        blockStateBuilder.add(NORTH, EAST, SOUTH, WEST, UP, DOWN, FLUIDLOGGED, WATERLOGGED);
    }


    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new PipeBlockEntity(blockPos, blockState);
    }

    /// SimpleWaterloggedBlock  ////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public @NotNull FluidState getFluidState(BlockState state) {
        Fluid fluid = state.getValue(ModBlockStateProperties.FLUIDLOGGED).getFluid();
        return fluid != Fluids.EMPTY ? ((FlowingFluid)fluid).getSource(false) : super.getFluidState(state);
    }
}
