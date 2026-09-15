package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.block.PedestalBlockEntity;
import ua.zeros.softwind.server.ModBlockStateProperties;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("deprecation")
@ParametersAreNonnullByDefault
public class PedestalBlock extends Block implements EntityBlock {
    public static final BooleanProperty COLUMN_TOP = ModBlockStateProperties.COLUMN_TOP;
    public static final BooleanProperty COLUMN_BOTTOM = ModBlockStateProperties.COLUMN_BOTTOM;

    protected final VoxelShape[] shapeByIndex;

    public PedestalBlock(Properties properties) {
        super(properties);
        this.shapeByIndex = this.makeShapes();
        this.registerDefaultState(this.stateDefinition.any().setValue(COLUMN_TOP, false).setValue(COLUMN_BOTTOM, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockBlockStateBuilder) {
        blockBlockStateBuilder.add(COLUMN_TOP).add(COLUMN_BOTTOM);
    }

    @Override
    public @NotNull InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        boolean result = false;
        if (level.getBlockEntity(blockPos) instanceof PedestalBlockEntity pedestalBlockEntity) {
            if (!level.isClientSide()) {
                if (pedestalBlockEntity.haveItem()) {
                    ItemStack itemStack = player.getMainHandItem();
                    if (itemStack.isEmpty()) {
                        player.setItemSlot(EquipmentSlot.MAINHAND, pedestalBlockEntity.getItem());
                        result = true;
                    } else if (ItemStack.isSameItemSameTags(itemStack, pedestalBlockEntity.getItem()) && itemStack.getCount() < itemStack.getMaxStackSize()) {
                        itemStack.grow(1);
                        result = true;
                    }

                    if (result) pedestalBlockEntity.clearItem();
                } else {
                    ItemStack itemStack = player.getItemInHand(interactionHand);
                    if (!itemStack.isEmpty()) {
                        pedestalBlockEntity.placeItem(itemStack.copyWithCount(1));
                        if (!player.getAbilities().instabuild) itemStack.shrink(1);
                        result = true;
                    }
                }
            }
        }
        return result ? InteractionResult.SUCCESS : InteractionResult.CONSUME;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext placeContext) {
        Level level = placeContext.getLevel();
        BlockState above = level.getBlockState(placeContext.getClickedPos().above());
        BlockState below = level.getBlockState(placeContext.getClickedPos().below());
        return this.defaultBlockState().setValue(COLUMN_TOP, above.is(this)).setValue(COLUMN_BOTTOM, below.is(this));
    }

    @Override
    public @NotNull BlockState updateShape(BlockState selfState, Direction direction, BlockState neighborState, LevelAccessor levelAccessor, BlockPos selfPos, BlockPos neighborPos) {
        if (direction == Direction.UP) {
            selfState = selfState.setValue(COLUMN_TOP, neighborState.is(this));
        } else if (direction == Direction.DOWN) {
            selfState = selfState.setValue(COLUMN_BOTTOM, neighborState.is(this));
        }
        return selfState;
    }

    private VoxelShape[] makeShapes() {
        VoxelShape columnShape = Block.box(2.0D,  2.0D, 2.0D, 14.0D, 16.0D, 14.0D);
        VoxelShape topShape    = Block.box(0.0D, 14.0D, 0.0D, 16.0D, 16.0D, 16.0D);
        VoxelShape bottomShape = Block.box(0.0D,  0.0D, 0.0D, 16.0D, 2.0D, 16.0D);
        VoxelShape[] shapes = new VoxelShape[4];
        shapes[0] = Shapes.or(bottomShape, columnShape, topShape);  // top, bottom = false
        shapes[1] = Shapes.or(topShape, columnShape);               // top = false
        shapes[2] = Shapes.or(bottomShape, columnShape);            // bottom = false
        shapes[3] = Shapes.or(columnShape);                         // top, bottom = true
        return shapes;
    }

    /// Вихід сигналу у компаратор  ////////////////////////////////////////////////////////////////////////////////////
    @Override
    public boolean hasAnalogOutputSignal(BlockState blockState) { return true; }

    @Override
    public int getAnalogOutputSignal(BlockState blockState, Level level, BlockPos blockPos) {
        if (level.getBlockEntity(blockPos) instanceof PedestalBlockEntity pedestalBlockEntity)
            return pedestalBlockEntity.haveItem() ? 15 : 0;
        return 0;
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    public void onRemove(BlockState blockState, Level level, BlockPos blockPos, BlockState blockState1, boolean p_51542_) {
        if (!blockState.is(blockState1.getBlock())) {
            BlockEntity blockentity = level.getBlockEntity(blockPos);
            if (blockentity instanceof PedestalBlockEntity pedestalBlockEntity) {
                pedestalBlockEntity.dropItem();
            }
            super.onRemove(blockState, level, blockPos, blockState1, p_51542_);
        }
    }

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        short top    =  blockState.getValue(COLUMN_TOP)    ? (short) 2 : (short) 0;
        short bottom =  blockState.getValue(COLUMN_BOTTOM) ? (short) 1 : (short) 0;
        return this.shapeByIndex[top + bottom];
    }

    @Override
    public @NotNull BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new PedestalBlockEntity(blockPos, blockState);
    }
}
