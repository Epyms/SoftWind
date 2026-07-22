package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.client.ModParticleType;
import ua.zeros.softwind.client.ModSoundEvents;
import ua.zeros.softwind.entity.ModBlockEntityType;
import ua.zeros.softwind.entity.block.PotentSulfurBlockEntity;
import ua.zeros.softwind.enums.PotentSulfurState;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.tags.SwTags;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("deprecation") @ParametersAreNonnullByDefault
public class PotentSulfurBlock extends BaseEntityBlock {
    public static final EnumProperty<PotentSulfurState> STATE = ModBlockStateProperties.POTENT_SULFUR_STATE;
//    private static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.99D, 16.0D);

    public PotentSulfurBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(STATE, PotentSulfurState.DRY));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STATE);
    }

//    @Override
//    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
//        return SHAPE;
//    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new PotentSulfurBlockEntity(worldPosition, blockState);
    }

    @Override
    public @NotNull RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    @SuppressWarnings("NullableProblems")
    @Override
    public BlockState updateShape(BlockState state, Direction directionToNeighbour, BlockState neighbourState, LevelAccessor level, BlockPos pos, BlockPos neighbourPos) {
        return validBlockState(state, level, pos);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return validBlockState(this.defaultBlockState(), context.getLevel(), context.getClickedPos());
    }


    private static BlockState validBlockState(BlockState state, LevelReader level, BlockPos pos) {
        if (!level.getFluidState(pos.above()).isSourceOfType(Fluids.WATER)) {
            return state.setValue(STATE, PotentSulfurState.DRY);
        }

        BlockState belowState = level.getBlockState(pos.below());
        if (belowState.is(SwTags.CAUSES_CONTINUOUS_GEYSER_ERUPTIONS) && isSourceIfFluid(belowState)) {
            return state.setValue(STATE, PotentSulfurState.CONTINUOUS);
        }

        if (belowState.is(SwTags.CAUSES_PERIODIC_GEYSER_ERUPTIONS) && isSourceIfFluid(belowState)) {
            boolean isGeyser = state.getValue(STATE) == PotentSulfurState.ERUPTING || state.getValue(STATE) == PotentSulfurState.DORMANT;
            if (!isGeyser && level.getBlockEntity(pos) instanceof PotentSulfurBlockEntity potentSulfurEntity) {
                potentSulfurEntity.resetCountdown();
            }

            return state.getValue(STATE) == PotentSulfurState.ERUPTING ? state : state.setValue(STATE, PotentSulfurState.DORMANT);
        } else {
            return state.setValue(STATE, PotentSulfurState.WET);
        }
    }

    private static boolean isSourceIfFluid(BlockState belowState) {
        FluidState fluidState = belowState.getFluidState();
        return fluidState.isEmpty() || fluidState.isSource();
    }

    @Override @ParametersAreNonnullByDefault
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (state.getValue(STATE) == PotentSulfurState.ERUPTING || state.getValue(STATE) == PotentSulfurState.CONTINUOUS) {
            level.blockEvent(pos, this, 0, 0);
            level.playSound(
                    null,
                    pos,
                    state.getValue(STATE) == PotentSulfurState.CONTINUOUS ? ModSoundEvents.GEYSER_CONTINUOUS_START.get() : ModSoundEvents.GEYSER_ERUPTION_START.get(),
                    SoundSource.BLOCKS,
                    1.0F,
                    1.0F
            );
            level.gameEvent(GameEvent.BLOCK_ACTIVATE, pos, GameEvent.Context.of(state));
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(STATE) != PotentSulfurState.DRY) {
            if (level.getFluidState(pos.above()).isSourceOfType(Fluids.WATER)) {
                spawnBubbleParticlesAt(level, random, pos.getX(), pos.getY() + 1, pos.getZ());
                spawnBubbleParticlesAt(level, random, pos.getX(), pos.getY() + 1, pos.getZ());
                if (random.nextInt(10) == 0) {
                    level.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), ModSoundEvents.NOXIOUS_GAS.get(), SoundSource.AMBIENT, 1.0F, 1.0F, false);
                }
            }
        }
    }

    private static void spawnBubbleParticlesAt(Level level, RandomSource random, double x, double y, double z) {
        level.addAlwaysVisibleParticle(ModParticleType.SULFUR_BUBBLES.get(), x + random.nextFloat(), y + random.nextFloat(), z + random.nextFloat(), 0.0, 0.0, 0.0);
    }

    @Override
    public boolean triggerEvent(BlockState state, Level level, BlockPos pos, int b0, int b1) {
        if (level.getBlockEntity(pos) instanceof PotentSulfurBlockEntity entity) {
            entity.eruptionTick = level.getGameTime();
        }

        return true;
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        boolean client = level.isClientSide();

        BlockEntityTicker blockEntityTicker = switch (blockState.getValue(STATE)) {
                    case DRY -> null;
                    case WET -> client ? PotentSulfurBlockEntity.CLIENT_NOXIOUS_GAS_TICKER : PotentSulfurBlockEntity.SERVER_NAUSEA_EFFECT_TICKER;
                    case DORMANT -> client
                            ? PotentSulfurBlockEntity.CLIENT_NOXIOUS_GAS_TICKER
                            : PotentSulfurBlockEntity.SERVER_WAITING_COUNTDOWN_TICKER.andThen(PotentSulfurBlockEntity.SERVER_NAUSEA_EFFECT_TICKER);
                    case ERUPTING -> client
                            ? PotentSulfurBlockEntity.CLIENT_GEYSER_PLUME_TICKER.apply(ModSoundEvents.GEYSER_ERUPTION_ACTIVE.get()).andThen(PotentSulfurBlockEntity.LAUNCH_ENTITY_TICKER)
                            : PotentSulfurBlockEntity.LAUNCH_ENTITY_TICKER.andThen(PotentSulfurBlockEntity.SERVER_WAITING_COUNTDOWN_TICKER);
                    case CONTINUOUS -> client
                            ? PotentSulfurBlockEntity.CLIENT_GEYSER_PLUME_TICKER.apply(ModSoundEvents.GEYSER_CONTINUOUS_ACTIVE.get()).andThen(PotentSulfurBlockEntity.LAUNCH_ENTITY_TICKER)
                            : PotentSulfurBlockEntity.LAUNCH_ENTITY_TICKER;
                };

        return createTickerHelper(type, ModBlockEntityType.POTENT_SULFUR.get(), blockEntityTicker);
    }

    public interface CustomBlockEntityTicker<T extends BlockEntity> extends BlockEntityTicker<T> {
        default BlockEntityTicker<T> andThen(BlockEntityTicker<? super T> after) {
            return (level, pos, state, entity) -> {
                this.tick(level, pos, state, entity);
                after.tick(level, pos, state, entity);
            };
        }
    }
}
