package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.entity.SwBlockEntityType;
import ua.zeros.softwind.entity.block.EndermanHeadEntity;
import ua.zeros.softwind.interfaces.minecraft.CustomNodeBlockSound;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("deprecation")
@ParametersAreNonnullByDefault
public abstract class AbstractPoweredSkullBlock extends AbstractSkullBlock implements CustomNodeBlockSound {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    private final Holder<SoundEvent> customNoteBlockSound;

    public AbstractPoweredSkullBlock(SkullBlock.Type type, SoundEvent customNoteBlockSound, Properties properties) {
        super(type, properties);
        this.customNoteBlockSound = BuiltInRegistries.SOUND_EVENT.wrapAsHolder(customNoteBlockSound);
        this.registerDefaultState(this.stateDefinition.any().setValue(POWERED, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateBuilder) {
        super.createBlockStateDefinition(stateBuilder);
        stateBuilder.add(POWERED);
    }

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

    public void onRemove(BlockState blockState, Level level, BlockPos blockPos, BlockState newState, boolean p_54651_) {
        if (!p_54651_ && !blockState.is(newState.getBlock())) {
            if (blockState.getValue(POWERED)) {
                this.updateNeighbours(level, blockState, blockPos);
            }

            super.onRemove(blockState, level, blockPos, newState, p_54651_);
        }
    }


    protected Direction getConnectedDirection(BlockState blockState) {
        return Direction.DOWN;
    }

    public static void powerSwitch(Level level, BlockState blockState, BlockPos blockPos, boolean powered) {
        if (blockState.getBlock() instanceof AbstractPoweredSkullBlock abstractPoweredSkullBlock) {
            level.setBlock(blockPos, blockState.setValue(POWERED, powered), 3);
            abstractPoweredSkullBlock.updateNeighbours(level, blockState, blockPos);
        }
    }

    @Override
    public Holder<SoundEvent> getCustomNoteSound() {
        return this.customNoteBlockSound;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public @NotNull BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new EndermanHeadEntity(blockPos, blockState);
    }

    public enum SwTypes implements SkullBlock.Type {
        ENDERMAN
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        boolean client = level.isClientSide();
        return createTickerHelper(type, SwBlockEntityType.ENDERMAN_HEAD.get(), client ? EndermanHeadEntity.TICKER_CLIENT : EndermanHeadEntity.TICKER_SERVER);
    }
}
