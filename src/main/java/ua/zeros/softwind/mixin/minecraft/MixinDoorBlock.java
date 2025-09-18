package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

import static net.minecraft.world.level.block.DiodeBlock.POWERED;
import static net.minecraft.world.level.block.DoorBlock.*;

// Додає можливість заповнювати блок дверей водою, щоб при встановленні їх під водою гравець не міг відновлювати запас повітря
@SuppressWarnings("deprecation")
@Mixin(DoorBlock.class)
public abstract class MixinDoorBlock extends Block implements SimpleWaterloggedBlock {
    @Shadow @Final public static DirectionProperty FACING;

    @Shadow
    protected abstract DoorHingeSide getHinge(BlockPlaceContext p_52805_);

    @Unique
    private static final BooleanProperty SW$WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public MixinDoorBlock(Properties properties) { super(properties); }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(BlockBehaviour.Properties properties, BlockSetType blockSetType, CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(SW$WATERLOGGED, false));
    }

    @Inject(method = "createBlockStateDefinition", at = @At("RETURN"))
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockStateBuilder, CallbackInfo ci) {
        blockStateBuilder.add(SW$WATERLOGGED);
    }

    @Override @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        BlockPos blockpos = blockPlaceContext.getClickedPos();
        FluidState fluidstate = blockPlaceContext.getLevel().getFluidState(blockpos);


        Level level = blockPlaceContext.getLevel();
        if (blockpos.getY() < level.getMaxBuildHeight() - 1 && level.getBlockState(blockpos.above()).canBeReplaced(blockPlaceContext)) {
            boolean flag = level.hasNeighborSignal(blockpos) || level.hasNeighborSignal(blockpos.above());
            return this.defaultBlockState().setValue(FACING, blockPlaceContext.getHorizontalDirection()).setValue(HINGE, this.getHinge(blockPlaceContext)).setValue(POWERED, flag).setValue(OPEN, flag).setValue(HALF, DoubleBlockHalf.LOWER).setValue(SW$WATERLOGGED, fluidstate.getType() == Fluids.WATER);
        } else {
            return null;
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos blockPos, BlockState blockState, LivingEntity livingEntity, @NotNull ItemStack itemStack) {
        BlockPos blockPosAbove = blockPos.above();
        FluidState fluidstate = level.getFluidState(blockPosAbove);
        level.setBlock(blockPosAbove, blockState.setValue(HALF, DoubleBlockHalf.UPPER).setValue(SW$WATERLOGGED, fluidstate.getType() == Fluids.WATER), 3);
    }

    /// Потрібно щоб вода рендерилася на блоці та могла текти
    @Override
    public @NotNull FluidState getFluidState(BlockState state) {
        return state.getValue(SW$WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }
}
