package ua.zeros.softwind.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.server.ModBlockStateProperties;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Optional;

@ParametersAreNonnullByDefault
public interface ISimpleFluidloggedBlock extends SimpleWaterloggedBlock {

    /// Для виклику за межами
    static boolean canPlaceLiquidStatic(BlockGetter blockGetter, BlockPos blockPos, BlockState blockState, Fluid fluid) {
        return blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).isEmpty() && (fluid == Fluids.WATER || fluid == Fluids.LAVA);
    }

    default boolean canPlaceLiquid(BlockGetter blockGetter, BlockPos blockPos, BlockState blockState, Fluid fluid) {
        return canPlaceLiquidStatic(blockGetter, blockPos, blockState, fluid);
    }

    /// Для виклику за межами
    static boolean placeLiquidStatic(LevelAccessor levelAccessor, BlockPos blockPos, BlockState blockState, FluidState fluidState) {
        FluidLoggedType fluidLoggedType = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED);
        if (fluidLoggedType.isEmpty() && FluidLoggedType.isSupportFluidType(fluidState.getType())) {
            if (!levelAccessor.isClientSide()) {
                levelAccessor.setBlock(blockPos, blockState.setValue(BlockStateProperties.WATERLOGGED, true).setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.getTypeFromFluid(fluidState.getType())), 3);
                levelAccessor.scheduleTick(blockPos, fluidState.getType(), fluidState.getType().getTickDelay(levelAccessor));
            }
            return true;
        } else {
            return false;
        }
    }

    default boolean placeLiquid(LevelAccessor levelAccessor, BlockPos blockPos, BlockState blockState, FluidState fluidState) {
        return placeLiquidStatic(levelAccessor, blockPos, blockState, fluidState);
    }

    default @NotNull ItemStack pickupBlock(LevelAccessor levelAccessor, BlockPos blockPos, BlockState blockState) {
        FluidLoggedType fluidLoggedType = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED);

        if (fluidLoggedType != FluidLoggedType.EMPTY) {
            levelAccessor.setBlock(blockPos, blockState.setValue(BlockStateProperties.WATERLOGGED, false).setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.EMPTY), 3);
            if (!blockState.canSurvive(levelAccessor, blockPos)) {
                levelAccessor.destroyBlock(blockPos, true);
            }

            return fluidLoggedType.getFilledBucked();
        } else {
            return ItemStack.EMPTY;
        }
    }

    default Optional<SoundEvent> getPickupSound(BlockState blockState) {
        return blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).getFluid().getPickupSound();
    }
}
