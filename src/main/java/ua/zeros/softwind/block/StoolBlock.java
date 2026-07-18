package ua.zeros.softwind.block;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.entity.block.StoolBlockEntity;
import ua.zeros.softwind.interfaces.ISitting;
import ua.zeros.softwind.server.ModBlockStateProperties;

import java.util.Optional;

@SuppressWarnings({"NullableProblems", "deprecation"})
public class StoolBlock extends Block implements EntityBlock {
    public static final BooleanProperty TOP = ModBlockStateProperties.TOP;
    public static final BooleanProperty OCCUPIED = BlockStateProperties.OCCUPIED;
    private static final VoxelShape SHAPE_TOP = Block.box(0.0D, 7.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    private static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 9.0D, 16.0D);

    public StoolBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(TOP, false).setValue(OCCUPIED, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockBlockStateBuilder) {
        blockBlockStateBuilder.add(TOP, OCCUPIED);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return blockState.getValue(TOP) ? SHAPE_TOP : SHAPE;
    }

    @Override
    public boolean isPathfindable(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, PathComputationType pathComputationType) {
        return false;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new StoolBlockEntity(blockPos, blockState);
    }

    public static void setOccupied(ServerLevel serverLevel, BlockPos blockPos, LivingEntity livingEntity, boolean isOccupied) {
        BlockState blockState = serverLevel.getBlockState(blockPos);
        setOccupied(serverLevel, blockState, blockPos, livingEntity, isOccupied);
    }

    public static void setOccupied(ServerLevel serverLevel, BlockState blockState, BlockPos blockPos, LivingEntity livingEntity, boolean isOccupied) {
        BlockEntity blockEntity = serverLevel.getBlockEntity(blockPos);
        if (blockState.getBlock() instanceof StoolBlock && blockEntity instanceof StoolBlockEntity stoolBlockEntity) {
            serverLevel.setBlock(blockPos, blockState.setValue(StoolBlock.OCCUPIED, isOccupied), 3);
            stoolBlockEntity.setSittingUUID(isOccupied ? livingEntity : null);
        }
    }

    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        BlockState blockState = this.defaultBlockState();
        BlockPos blockpos = blockPlaceContext.getClickedPos();
        Direction direction = blockPlaceContext.getClickedFace();
        return direction != Direction.DOWN && (direction == Direction.UP || !(blockPlaceContext.getClickLocation().y() - (double) blockpos.getY() > 0.5D)) ? blockState : blockState.setValue(TOP, true);
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Optional<Vec3> findStandUpPosition(EntityType<?> entityType, CollisionGetter collisionGetter, BlockPos blockPos, Direction playerLookDirection) {
        BlockState blockState = collisionGetter.getBlockState(blockPos);
        if (blockState.hasProperty(TOP) && blockState.getValue(TOP)) {
            return Optional.of(new Vec3(blockPos.getX() + 0.5F, blockPos.getY() + 0.95F, blockPos.getZ() + 0.5F));
        }

        int[][] aint = stoolStandUpOffsets(playerLookDirection);
        Optional<Vec3> optional = findStandUpPositionAtOffset(entityType, collisionGetter, blockPos, aint, true);
        optional = optional.isPresent() ? optional : findStandUpPositionAtOffset(entityType, collisionGetter, blockPos, aint, false);
        return optional;
    }

    private static Optional<Vec3> findStandUpPositionAtOffset(EntityType<?> entityType, CollisionGetter collisionGetter, BlockPos blockPos, int[][] offsets, boolean p_49474_) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        for(int[] aint : offsets) {
            blockpos$mutableblockpos.set(blockPos.getX() + aint[0], blockPos.getY(), blockPos.getZ() + aint[1]);
            Vec3 vec3 = DismountHelper.findSafeDismountLocation(entityType, collisionGetter, blockpos$mutableblockpos, p_49474_);
            if (vec3 != null) {
                return Optional.of(vec3);
            }
        }

        return Optional.empty();
    }

    /// Офсети
    private static int[][] stoolStandUpOffsets(Direction lookDirection) {
//        return ArrayUtils.addAll(stoolSurroundStandUpOffsets(lookDirection, lookDirection.getClockWise()));
        return ArrayUtils.addAll(stoolSurroundStandUpOffsets(lookDirection, lookDirection.getClockWise()), stoolAboveStandUpOffsets());
    }

//    private static int[][] stoolCornersStandUpOffsets(Direction lookDirection) {
//        return ArrayUtils.addAll(stoolCornersSurroundStandUpOffsets(lookDirection, lookDirection.getClockWise()), stoolAboveStandUpOffsets());
//    }

    // Офсети спереду, право, ліво та позаду
    private static int[][] stoolSurroundStandUpOffsets(Direction lookDirection, Direction perpendicular) {
        return new int[][]{
                {lookDirection.getStepX(), lookDirection.getStepZ()},
                {perpendicular.getStepX(), perpendicular.getStepZ()},
                {-perpendicular.getStepX(), -perpendicular.getStepZ()},
                {-lookDirection.getStepX(), -lookDirection.getStepZ()}
        };
    }

    // Офсети кутів передній правий, передній лівий, задній правий, задній лівий
//    private static int[][] stoolCornersSurroundStandUpOffsets(Direction lookDirection, Direction perpendicular) {
//        return new int[][]{
//                {lookDirection.getStepX(), -perpendicular.getStepZ()},
//                {lookDirection.getStepX(), perpendicular.getStepZ()},
//                {-lookDirection.getStepX(), perpendicular.getStepZ()},
//                {-lookDirection.getStepX(), -perpendicular.getStepZ()}
//        };
//    }

    // Позиції зверху пуфіка
    private static int[][] stoolAboveStandUpOffsets() {
        return new int[][]{{0, 0}, {-Direction.UP.getStepX(), -Direction.UP.getStepZ()}};
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (!(player instanceof ISitting iSitting)) return InteractionResult.CONSUME;

        if (level.isClientSide) {
            if (!iSitting.softwind$isSitting()) {
                player.displayClientMessage(Component.translatable("mount.onboard",  Minecraft.getInstance().options.keyShift.getTranslatedKeyMessage()), true);
            }
            return InteractionResult.CONSUME;
        } else {
            iSitting.softwind$startSitting(blockPos);
            return InteractionResult.SUCCESS;
        }
    }

    /// Підстрибування на пуфіку  //////////////////////////////////////////////////////////////////////////////////////
    public void updateEntityAfterFallOn(BlockGetter blockGetter, Entity entity) {
        if (entity.isSuppressingBounce()) {
            super.updateEntityAfterFallOn(blockGetter, entity);
        } else {
            this.bounceUp(entity);
        }
    }

    private void bounceUp(Entity entity) {
        Vec3 vec3 = entity.getDeltaMovement();
        if (vec3.y < 0.0D) {
            double d0 = entity instanceof LivingEntity ? 1.0D : 0.8D;
            entity.setDeltaMovement(vec3.x, -vec3.y * (double)0.66F * d0, vec3.z);
        }
    }
}
