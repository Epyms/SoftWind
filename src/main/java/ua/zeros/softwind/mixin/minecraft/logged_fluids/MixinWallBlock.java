package ua.zeros.softwind.mixin.minecraft.logged_fluids;

import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WallSide;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.server.ModBlockStateProperties;

import java.util.Map;

@SuppressWarnings({"deprecation", "DataFlowIssue"})
@Mixin(WallBlock.class)
public abstract class MixinWallBlock extends Block {
    @SuppressWarnings("DataFlowIssue") public MixinWallBlock() { super(null); }

    @Shadow protected abstract boolean connectsTo(BlockState p_58021_, boolean p_58022_, Direction p_58023_);
    @Shadow protected abstract BlockState topUpdate(LevelReader p_57975_, BlockState p_57976_, BlockPos p_57977_, BlockState p_57978_);
    @Shadow protected abstract BlockState sideUpdate(LevelReader p_57989_, BlockPos p_57990_, BlockState p_57991_, BlockPos p_57992_, BlockState p_57993_, Direction p_57994_);
    @Shadow protected abstract BlockState updateShape(LevelReader p_57980_, BlockState p_57981_, BlockPos p_57982_, BlockState p_57983_, boolean p_57984_, boolean p_57985_, boolean p_57986_, boolean p_57987_);
    @Shadow private static VoxelShape applyWallShape(VoxelShape p_58034_, WallSide p_58035_, VoxelShape p_58036_, VoxelShape p_58037_) { return null; }

    @Inject(method = "makeShapes", at = @At("HEAD"), cancellable = true)
    private void makeShapes(float p_57966_, float p_57967_, float p_57968_, float p_57969_, float p_57970_, float p_57971_, CallbackInfoReturnable<Map<BlockState, VoxelShape>> cir) {
        float f = 8.0F - p_57966_;
        float f1 = 8.0F + p_57966_;
        float f2 = 8.0F - p_57967_;
        float f3 = 8.0F + p_57967_;
        VoxelShape voxelshape = Block.box(f, 0.0D, f, f1, p_57968_, f1);
        VoxelShape voxelshape1 = Block.box(f2, p_57969_, 0.0D, f3, p_57970_, f3);
        VoxelShape voxelshape2 = Block.box(f2, p_57969_, f2, f3, p_57970_, 16.0D);
        VoxelShape voxelshape3 = Block.box(0.0D, p_57969_, f2, f3, p_57970_, f3);
        VoxelShape voxelshape4 = Block.box(f2, p_57969_, f2, 16.0D, p_57970_, f3);
        VoxelShape voxelshape5 = Block.box(f2, p_57969_, 0.0D, f3, p_57971_, f3);
        VoxelShape voxelshape6 = Block.box(f2, p_57969_, f2, f3, p_57971_, 16.0D);
        VoxelShape voxelshape7 = Block.box(0.0D, p_57969_, f2, f3, p_57971_, f3);
        VoxelShape voxelshape8 = Block.box(f2, p_57969_, f2, 16.0D, p_57971_, f3);
        ImmutableMap.Builder<BlockState, VoxelShape> builder = ImmutableMap.builder();

        for(Boolean obool : WallBlock.UP.getPossibleValues()) {
            for(WallSide wallside : WallBlock.EAST_WALL.getPossibleValues()) {
                for(WallSide wallside1 : WallBlock.NORTH_WALL.getPossibleValues()) {
                    for(WallSide wallside2 : WallBlock.WEST_WALL.getPossibleValues()) {
                        for(WallSide wallside3 : WallBlock.SOUTH_WALL.getPossibleValues()) {
                            for(FluidLoggedType fluidLoggedType : ModBlockStateProperties.FLUIDLOGGED.getPossibleValues()) {
                                VoxelShape voxelshape9 = Shapes.empty();
                                voxelshape9 = applyWallShape(voxelshape9, wallside, voxelshape4, voxelshape8);
                                voxelshape9 = applyWallShape(voxelshape9, wallside2, voxelshape3, voxelshape7);
                                voxelshape9 = applyWallShape(voxelshape9, wallside1, voxelshape1, voxelshape5);
                                voxelshape9 = applyWallShape(voxelshape9, wallside3, voxelshape2, voxelshape6);
                                if (obool) {
                                    voxelshape9 = Shapes.or(voxelshape9, voxelshape);
                                }

                                BlockState blockstate = this.defaultBlockState()
                                        .setValue(WallBlock.UP, obool)
                                        .setValue(WallBlock.EAST_WALL, wallside)
                                        .setValue(WallBlock.WEST_WALL, wallside2)
                                        .setValue(WallBlock.NORTH_WALL, wallside1)
                                        .setValue(WallBlock.SOUTH_WALL, wallside3)
                                        .setValue(ModBlockStateProperties.FLUIDLOGGED, fluidLoggedType);

                                builder.put(blockstate.setValue(WallBlock.WATERLOGGED, false), voxelshape9);
                                builder.put(blockstate.setValue(WallBlock.WATERLOGGED, true), voxelshape9);
                            }
                        }
                    }
                }
            }
        }

        cir.setReturnValue(builder.build());
    }

    @Inject(method = "getStateForPlacement", at = @At("HEAD"), cancellable = true)
    public void getStateForPlacement(BlockPlaceContext placeContext, CallbackInfoReturnable<BlockState> cir) {
        LevelReader levelreader = placeContext.getLevel();
        BlockPos blockpos = placeContext.getClickedPos();

        FluidState fluidstate = placeContext.getLevel().getFluidState(placeContext.getClickedPos());
        FluidLoggedType fluidLoggedType = FluidLoggedType.getTypeFromFluid(fluidstate.getType());
        boolean haveFluids = fluidLoggedType != FluidLoggedType.EMPTY;

        BlockPos blockpos1 = blockpos.north();
        BlockPos blockpos2 = blockpos.east();
        BlockPos blockpos3 = blockpos.south();
        BlockPos blockpos4 = blockpos.west();
        BlockPos blockpos5 = blockpos.above();
        BlockState blockstate = levelreader.getBlockState(blockpos1);
        BlockState blockstate1 = levelreader.getBlockState(blockpos2);
        BlockState blockstate2 = levelreader.getBlockState(blockpos3);
        BlockState blockstate3 = levelreader.getBlockState(blockpos4);
        BlockState blockstate4 = levelreader.getBlockState(blockpos5);
        boolean flag = this.connectsTo(blockstate, blockstate.isFaceSturdy(levelreader, blockpos1, Direction.SOUTH), Direction.SOUTH);
        boolean flag1 = this.connectsTo(blockstate1, blockstate1.isFaceSturdy(levelreader, blockpos2, Direction.WEST), Direction.WEST);
        boolean flag2 = this.connectsTo(blockstate2, blockstate2.isFaceSturdy(levelreader, blockpos3, Direction.NORTH), Direction.NORTH);
        boolean flag3 = this.connectsTo(blockstate3, blockstate3.isFaceSturdy(levelreader, blockpos4, Direction.EAST), Direction.EAST);
        BlockState blockstate5 = this.defaultBlockState()
                .setValue(WallBlock.WATERLOGGED, haveFluids)
                .setValue(ModBlockStateProperties.FLUIDLOGGED, fluidLoggedType);

        cir.setReturnValue(this.updateShape(levelreader, blockstate5, blockpos5, blockstate4, flag, flag1, flag2, flag3));
    }


    @Inject(method = "updateShape(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;", at = @At("HEAD"), cancellable = true)
    public void updateShape(BlockState blockState, Direction direction, BlockState blockState1, LevelAccessor levelAccessor, BlockPos blockPos, BlockPos blockPos1, CallbackInfoReturnable<BlockState> cir) {
        FluidLoggedType fluidLoggedType = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED);
        if (!fluidLoggedType.isEmpty()) {
            levelAccessor.scheduleTick(blockPos, fluidLoggedType.getFluid(), fluidLoggedType.getFluid().getTickDelay(levelAccessor));
        }


        if (direction == Direction.DOWN) {
            cir.setReturnValue(super.updateShape(blockState, direction, blockState1, levelAccessor, blockPos, blockPos1));
        } else {
            cir.setReturnValue(direction == Direction.UP ? this.topUpdate(levelAccessor, blockState, blockPos1, blockState1) : this.sideUpdate(levelAccessor, blockPos, blockState, blockPos1, blockState1, direction));
        }
    }
}
