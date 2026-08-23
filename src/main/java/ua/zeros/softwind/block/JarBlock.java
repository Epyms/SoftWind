package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.entity.SwBlockEntityType;
import ua.zeros.softwind.entity.block.EnderEyeJarEntity;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("deprecation")
@ParametersAreNonnullByDefault
public class JarBlock extends BaseEntityBlock {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final VoxelShape LID = Block.box(5.0D,  10.0D, 5.0D, 11.0D, 11.0D, 11.0D);
    public static final VoxelShape BODY = Block.box(4.0D,  0.0D, 4.0D, 12.0D, 10.0D, 12.0D);
    public static final VoxelShape FULL = Shapes.or(LID, BODY);

    public JarBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(POWERED, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateBuilder) {
        super.createBlockStateDefinition(stateBuilder);
        stateBuilder.add(POWERED);
    }

    @Override
    public @NotNull RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    public void onRemove(BlockState blockState, Level level, BlockPos blockPos, BlockState newState, boolean p_54651_) {
        if (!p_54651_ && !blockState.is(newState.getBlock())) {
            if (blockState.getValue(POWERED)) {
                this.updateNeighbours(level, blockState, blockPos);
            }

            super.onRemove(blockState, level, blockPos, newState, p_54651_);
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public int getSignal(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, Direction direction) {
        return blockState.getValue(POWERED) && direction == getConnectedDirection(blockState).getOpposite() ? 15 : 0;
    }

    @Override
    public int getDirectSignal(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, Direction direction) {
        return this.getSignal(blockState, blockGetter, blockPos, direction);
    }

    @Override
    public boolean isSignalSource(BlockState blockState) {
        return true;
    }

    private void updateNeighbours(Level level, BlockState blockState, BlockPos blockPos) {
        level.updateNeighborsAt(blockPos, this);
        level.updateNeighborsAt(blockPos.relative(getConnectedDirection(blockState)), this);
    }

    protected Direction getConnectedDirection(BlockState blockState) {
        return Direction.DOWN;
    }

    public static void powerSwitch(Level level, BlockState blockState, BlockPos blockPos, boolean powered) {
        if (blockState.getBlock() instanceof JarBlock jarBlock) {
            level.setBlock(blockPos, blockState.setValue(POWERED, powered), 3);
            jarBlock.updateNeighbours(level, blockState, blockPos);
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return FULL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new EnderEyeJarEntity(blockPos, blockState);
    }


    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        boolean client = level.isClientSide();
        return createTickerHelper(type, SwBlockEntityType.ENDER_EYE_JAR.get(), client ? EnderEyeJarEntity.TICKER_CLIENT : EnderEyeJarEntity.TICKER_SERVER);
    }
}
