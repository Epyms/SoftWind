package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class LeafLitterBlock extends PinkPetalsBlock {
//    private final Function<BlockState, VoxelShape> shapes;

    public LeafLitterBlock(Properties properties) {
        super(properties);
//        this.shapes = this.makeShapes();ї
    }

    @SuppressWarnings("NullableProblems")
    public VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return Block.box(0.0D, 0.0D, 0.0D, 16.0D, 1.0D, 16.0D);
    }

//    public Function<BlockState, VoxelShape> getShapeCalculator(EnumProperty<Direction> facing, IntegerProperty amount) {
//        Map<Direction, VoxelShape> shapes = rotateHorizontal(Block.box(0.0, 0.0, 0.0, 8.0, 1, 8.0));
//        return state -> {
//            VoxelShape shape = Shapes.empty();
//            Direction direction = state.getValue(facing);
//            int count = state.getValue(amount);
//
//            for (int i = 0; i < count; i++) {
//                shape = Shapes.or(shape, shapes.get(direction));
//                direction = direction.getCounterClockWise();
//            }
//
//            return singleEncompassing(shape);
//        };
//    }
//
//    private Function<BlockState, VoxelShape> makeShapes() {
//        return this.getShapeForEachState(this.getShapeCalculator(FACING, AMOUNT))::get;
//    }
//
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    private static final Vec3 BLOCK_CENTER = new Vec3(0.5F, 0.5F, 0.5F);
//
//    public static VoxelShape singleEncompassing(VoxelShape shape) {
//        return shape.isEmpty() ? Shapes.empty() : Shapes.box(shape.min(Direction.Axis.X), shape.min(Direction.Axis.Y), shape.min(Direction.Axis.Z), shape.max(Direction.Axis.X), shape.max(Direction.Axis.Y), shape.max(Direction.Axis.Z));
//    }
//
//    public static Map<Direction, VoxelShape> rotateHorizontal(VoxelShape north) {
//        return rotateHorizontal(north, OctahedralGroup.IDENTITY, BLOCK_CENTER);
//    }
//
////    public static Map<Direction, VoxelShape> rotateHorizontal(VoxelShape north, OctahedralGroup initial) {
////        return rotateHorizontal(north, initial, BLOCK_CENTER);
////    }
//
//    public static VoxelShape rotate(VoxelShape shape, OctahedralGroup rotation) {
//        return rotate(shape, rotation, BLOCK_CENTER);
//    }
//
//    public static VoxelShape rotate(VoxelShape shape, OctahedralGroup rotation, Vec3 rotationPoint) {
//        if (rotation == OctahedralGroup.IDENTITY) {
//            return shape;
//        } else {
//            DiscreteVoxelShape newDiscreteShape = shape.shape.rotate(rotation);
//            if (shape instanceof CubeVoxelShape && BLOCK_CENTER.equals(rotationPoint)) {
//                return new CubeVoxelShape(newDiscreteShape);
//            } else {
//                Direction.Axis newX = rotation.permutation().permuteAxis(Direction.Axis.X);
//                Direction.Axis newY = rotation.permutation().permuteAxis(Direction.Axis.Y);
//                Direction.Axis newZ = rotation.permutation().permuteAxis(Direction.Axis.Z);
//                DoubleList newXs = shape.getCoords(newX);
//                DoubleList newYs = shape.getCoords(newY);
//                DoubleList newZs = shape.getCoords(newZ);
//                boolean flipX = rotation.inverts(Direction.Axis.X);
//                boolean flipY = rotation.inverts(Direction.Axis.Y);
//                boolean flipZ = rotation.inverts(Direction.Axis.Z);
//                return new ArrayVoxelShape(newDiscreteShape, flipAxisIfNeeded(newXs, flipX, rotationPoint.get(newX), rotationPoint.x), flipAxisIfNeeded(newYs, flipY, rotationPoint.get(newY), rotationPoint.y), flipAxisIfNeeded(newZs, flipZ, rotationPoint.get(newZ), rotationPoint.z));
//            }
//        }
//    }
//
//    @VisibleForTesting
//    static DoubleList flipAxisIfNeeded(DoubleList newAxis, boolean flip, double newRelative, double oldRelative) {
//        if (!flip && newRelative == oldRelative) {
//            return newAxis;
//        } else {
//            int size = newAxis.size();
//            DoubleList newList = new DoubleArrayList(size);
//            if (flip) {
//                for(int i = size - 1; i >= 0; --i) {
//                    newList.add(-(newAxis.getDouble(i) - newRelative) + oldRelative);
//                }
//            } else {
//                for(int i = 0; i >= 0 && i < size; ++i) {
//                    newList.add(newAxis.getDouble(i) - newRelative + oldRelative);
//                }
//            }
//
//            return newList;
//        }
//    }
//
//    public static Map<Direction, VoxelShape> rotateHorizontal(VoxelShape north, OctahedralGroup initial, Vec3 rotationCenter) {
//        return Maps.newEnumMap(Map.of(Direction.NORTH, rotate(north, initial), Direction.EAST, rotate(north, OctahedralGroup.ROT_90_Y_NEG.compose(initial), rotationCenter), Direction.SOUTH, rotate(north, OctahedralGroup.ROT_180_FACE_XY.compose(initial), rotationCenter), Direction.WEST, rotate(north, OctahedralGroup.ROT_90_Z_POS.compose(initial), rotationCenter)));
//    }
}
