package ua.zeros.softwind.data.worldgen.features;

import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import ua.zeros.softwind.mixin.minecraft.worldgen.TreeFeatureAccessor;
import ua.zeros.softwind.server.levelgen.feature.BetaBigTreeConfiguration;

import java.util.List;
import java.util.Set;

@SuppressWarnings({"FieldCanBeLocal", "FieldMayBeFinal"})
public class BigBetaOakTree {
    private static final byte[] axisConversionArray = new byte[] { 2, 0, 0, 1, 2, 1 };

    private final RandomSource randomSource;
    private final LevelAccessor levelAccessor;
    private final BlockPos origin;
    private int trunkHeight = 0;
    private int height = 0;

    private final double trunkHeightScale = 0.618D;
//    private final double branchDensity = 1.0D;
    private final double branchSlope = 0.381D;
    private double widthScale; // = 1.0D;
    private double foliageDensity; // = 1.0D;

    private int trunkWidth = 1;
    private int heightVariance; // = 12;
    private int foliageHeight = 4;
    private int[][] foliageCoords;

    private final BlockStateProvider trunkProvider;
    private final BlockStateProvider foliageProvider;
    private final List<TreeDecorator> decorators;

    private final Set<BlockPos> logSet = Sets.newHashSet(); // містить позиції колод
    private final Set<BlockPos> leavesSet = Sets.newHashSet(); // містить позиції листя
    private final Set<BlockPos> decoratorSet = Sets.newHashSet(); // містить позиції декорацій

    void prepare() {
        // Initialize the instance variables.
        // Populate the list of foliage cluster locations.
        // Designed to be overridden in child classes to change basic
        // tree properties (trunk width, branch angle, foliage density, etc..).
        this.trunkHeight = (int)((double)this.height * this.trunkHeightScale);
        if(this.trunkHeight >= this.height) {
            this.trunkHeight = this.height - 1;
        }

        int clustersPerY = (int)(1.382D + Math.pow(this.foliageDensity * (double)this.height / 13.0D, 2.0D));
        if(clustersPerY < 1) clustersPerY = 1;

        // The foliage coordinates are a list of [x,y,z,y of branch base] values for each cluster
        int[][] tempFoliageCoords = new int[clustersPerY * this.height][4];
        int y = this.origin.getY() + this.height - this.foliageHeight;
        int clusterCount = 1;
        int trunkTop = this.origin.getY() + this.trunkHeight;
        int relativeY = y - this.origin.getY();

        tempFoliageCoords[0][0] = this.origin.getX();
        tempFoliageCoords[0][1] = y;
        tempFoliageCoords[0][2] = this.origin.getZ();
        tempFoliageCoords[0][3] = trunkTop;
        y--;

        while(relativeY >= 0) {
            int num = 0;
            float shapeFac = this.treeShape(relativeY);
            if(shapeFac < 0.0F) {
                y--;
                relativeY--;
                continue;
            }

            // The originOffset is to put the value in the middle of the block.
            double originOffset = 0.5; // var9
            while (num < clustersPerY) {
                double radius = this.widthScale * (double)shapeFac * ((double)this.randomSource.nextFloat() + 0.328D);
                double angle = (double)this.randomSource.nextFloat() * 2.0D * 3.14159D;
                int x = Mth.floor(radius * Math.sin(angle) + (double)this.origin.getX() + originOffset);
                int z = Mth.floor(radius * Math.cos(angle) + (double)this.origin.getZ() + originOffset);
                int[] checkStart = new int[]{x, y, z};
                int[] checkEnd = new int[]{x, y + this.foliageHeight, z};

                if(this.checkLine(checkStart, checkEnd) == -1) {
                    int[] checkBranchBase = new int[]{this.origin.getX(), this.origin.getY(), this.origin.getZ()};
                    double distance = Math.sqrt(Math.pow(Math.abs(this.origin.getX() - checkStart[0]), 2.0D) + Math.pow(Math.abs(this.origin.getZ() - checkStart[2]), 2.0D));
                    double branchHeight = distance * this.branchSlope;
                    if((double)checkStart[1] - branchHeight > (double)trunkTop) {
                        checkBranchBase[1] = trunkTop;
                    } else {
                        checkBranchBase[1] = (int)((double)checkStart[1] - branchHeight);
                    }

                    if(this.checkLine(checkBranchBase, checkStart) == -1) {
                        tempFoliageCoords[clusterCount][0] = x;
                        tempFoliageCoords[clusterCount][1] = y;
                        tempFoliageCoords[clusterCount][2] = z;
                        tempFoliageCoords[clusterCount][3] = checkBranchBase[1];
                        clusterCount++;
                    }
                }
                num++;
            }
            y--;
            relativeY--;
        }

        this.foliageCoords = new int[clusterCount][4];
        System.arraycopy(tempFoliageCoords, 0, this.foliageCoords, 0, clusterCount);
    }

    void crossection(int x, int y, int z, float radius) {
        // Create a circular cross section.
        //
        // Used to nearly everything in the foliage, branches, and trunk.
        // This is a good target for performance optimization.

        // Passed values:
        // x,y,z is the center location of the cross section
        // radius is the radius of the section from the center
        // direction is the direction the cross section is pointed, 0 for x, 1 for y, 2 for z
        // material is the index number for the material to use
        int rad = (int)((double)radius + 0.618D);
        byte secIdx1 = axisConversionArray[(byte) 1];
        byte secIdx2 = axisConversionArray[(byte) 1 + (byte) 3]; // (byte) 1 + 3
        int[] center = new int[]{x, y, z};
        int[] position = new int[]{0, 0, 0};
        int offset1 = -rad;
        int offset2;

        position[(byte) 1] = center[(byte) 1];
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        while (offset1 <= rad) {

            position[secIdx1] = center[secIdx1] + offset1;
            offset2 = -rad;

            while (offset2 <= rad) {
                double thisDistance = Math.pow(Math.abs(offset1) + 0.5D, 2.0D) + Math.pow(Math.abs(offset2) + 0.5D, 2.0D);
                if (thisDistance > radius * radius) {
                    offset2++;
                    continue;
                }

                position[secIdx2] = center[secIdx2] + offset2;
                BlockState blockState = this.levelAccessor.getBlockState(mutableBlockPos.set(position[0], position[1], position[2]));
                if ( !(blockState.isAir() || blockState.is(BlockTags.LEAVES)) ) {
                    // If the material of the checked block is anything other than
                    // air or foliage, skip this tile.
                    offset2++;
                    continue;
                }

                this.leavesPlacer(mutableBlockPos, this.foliageProvider.getState(this.randomSource, mutableBlockPos));
//                this.levelAccessor.setBlock(mutableBlockPos, this.foliageProvider.getState(this.randomSource, mutableBlockPos), 19);
                offset2++;
            }
            offset1++;
        }
    }

    float treeShape(int y) {
        // Take the y position relative to the base of the tree.
        // Return the distance the foliage should be from the trunk axis.
        // Return a negative number if foliage should not be created at this height.
        // This method is intended for overriding in child classes, allowing
        // different shaped trees.
        // This method should return a consistent value for each y (don't randomize).
        if (y < this.height * 0.3D) return -1.618F;
        float radius = this.height / 2.0F;
        float adjacent = radius - y;
        float distance;
        if(adjacent == 0.0F) {
            distance = radius;
        } else if(Math.abs(adjacent) >= radius) {
            distance = 0.0F;
        } else {
            distance = (float)Math.sqrt(Math.pow(Math.abs(radius), 2.0D) - Math.pow(Math.abs(adjacent), 2.0D));
        }
        // Alter this factor to change the overall width of the tree.
        distance *= 0.5F;
        return distance;
    }

    float foliageShape(int y) {
        // Take the y position relative to the base of the foliage cluster.
        // Return the radius of the cluster at this y
        // Return a negative number if no foliage should be created at this level
        // this method is intended for overriding in child classes, allowing
        // foliage of different sizes and shapes.
        return y >= 0 && y < this.foliageHeight ? (y != 0 && y != this.foliageHeight - 1 ? 3.0F : 2.0F) : -1.0F;
    }

    void foliageCluster(int x, int y, int z) {
        // Generate a cluster of foliage, with the base at x, y, z.
        // The shape of the cluster is derived from  foliageShape
        // crossection is called to make each level.
        int topY = y + foliageHeight;
        int curY = topY - 1;
        float radius;

        // Generate foliage from the top down so that we don't keep recalculating heightmaps
        while (curY >= y) {
            radius = foliageShape(curY - y);
            this.crossection(x, curY, z, radius);
            curY--;
        }
    }

    void limb(int[] start, int[] end) {
        // Create a limb from the start position to the end position.
        // Used for creating the branches and trunk.

        // Populate delta, the difference between start and end for all three axies.
        // Set primIdx to the index with the largest overall distance traveled.
        int[] delta = new int[]{0, 0, 0};
        byte primIdx = 0;
        for(byte idx = 0; idx < 3; idx++) {
            delta[idx] = end[idx] - start[idx];
            if(Math.abs(delta[idx]) > Math.abs(delta[primIdx])) {
                primIdx = idx;
            }
        }

        // If the largest distance is zero, don't bother to do anything else.
        if(delta[primIdx] == 0) return;
        // set up the other two axis indices.
        byte secIdx1 = axisConversionArray[primIdx];
        byte secIdx2 = axisConversionArray[primIdx + 3];
        // primSign is digit 1 or -1 depending on whether the limb is headed
        // along the positive or negative primIdx axis.
        byte primSign = delta[primIdx] > 0 ? (byte) 1 : -1;
        // Initialize the per-step movement for the non-primary axies.
        double secFac1 = (double) delta[secIdx1] / (double) delta[primIdx];
        double secFac2 = (double) delta[secIdx2] / (double) delta[primIdx];
        // Initialize the coordinates.
        int[] coordinate = new int[]{0, 0, 0};
        // Loop through each crossection along the primary axis, from start to end
        int primOffset = 0;

        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for(int endOffset = delta[primIdx] + primSign; primOffset != endOffset; primOffset += primSign) {
            coordinate[primIdx] = Mth.floor((double)(start[primIdx] + primOffset) + 0.5D);
            coordinate[secIdx1] = Mth.floor((double)start[secIdx1] + (double)primOffset * secFac1 + 0.5D);
            coordinate[secIdx2] = Mth.floor((double)start[secIdx2] + (double)primOffset * secFac2 + 0.5D);

            mutableBlockPos.set(coordinate[0], coordinate[1], coordinate[2]);
            this.logPlacer(mutableBlockPos, this.trunkProvider.getState(this.randomSource, mutableBlockPos));
//            this.levelAccessor.setBlock(mutableBlockPos, this.trunkProvider.getState(this.randomSource, mutableBlockPos), 19);
        }
    }

    void makeFoliage() {
        // Create the tree foliage.
        // Call foliageCluster at the correct locations
        for (int[] foliageCoord : this.foliageCoords) {
            int x = foliageCoord[0];
            int y = foliageCoord[1];
            int z = foliageCoord[2];
            this.foliageCluster(x, y, z);
        }
    }

    boolean trimBranches(int localY) {
        // For larger trees, randomly "prune" the branches so there
        // aren't too many.
        // Return true if the branch should be created.
        // This method is intended for overriding in child classes, allowing
        // decent amounts of branches on very large trees.
        // Can also be used to disable branches on some tree types, or
        // make branches more sparse.
        return (double)localY >= (double)this.height * 0.2D;
    }

    void makeTrunk() {
        // Create the trunk of the tree.
        int x = this.origin.getX();
        int startY = this.origin.getY();
        int topY = this.origin.getY() + this.trunkHeight;
        int z = this.origin.getZ();
        int[] startCoord = new int[]{ x, startY, z };
        int[] endCoord = new int[]{ x, topY, z };
        this.limb(startCoord, endCoord);
        if(this.trunkWidth == 2) {
            startCoord[0]++;
            endCoord[0]++;
            this.limb(startCoord, endCoord);
            startCoord[2]++;
            endCoord[2]++;
            this.limb(startCoord, endCoord);
            startCoord[0]--;
            endCoord[0]--;
            this.limb(startCoord, endCoord);
        }

    }

    void makeBranches() {
        // Create the tree branches.
        // Call trimBranches for each branch to see if you should create it.
        // Call taperedLimb to the correct locations
        int[] baseCoord = new int[]{ this.origin.getX(), this.origin.getY(), this.origin.getZ() };
        for (int[] coordValues : this.foliageCoords) {
            int[] endCoord = new int[]{ coordValues[0], coordValues[1], coordValues[2] };
            baseCoord[1] = coordValues[3];
            int localY = baseCoord[1] - this.origin.getY();
            if (this.trimBranches(localY)) {
                this.limb(baseCoord, endCoord);
            }
        }
    }

    int checkLine(int[] start, int[] end) {
        // Check from coordinates start to end (both inclusive) for blocks other than air and foliage
        // If a block other than air and foliage is found, return the number of steps taken.
        // If no block other than air and foliage is found, return -1.
        // Examples:
        // If the third block searched is stone, return 2
        // If the first block searched is lava, return 0

        int[] delta = new int[]{0, 0, 0};
        byte primIdx = 0;

        for(byte idx = 0; idx < 3; idx++) {
            delta[idx] = end[idx] - start[idx];
            if(Math.abs(delta[idx]) > Math.abs(delta[primIdx])) {
                primIdx = idx;
            }
        }

        // If the largest distance is zero, don't bother to do anything else.
        if(delta[primIdx] == 0) return -1;
        // set up the other two axis indices.
        byte secIdx1 = axisConversionArray[primIdx];
        byte secIdx2 = axisConversionArray[primIdx + 3];

        // primSign is digit 1 or -1 depending on whether the limb is headed
        // along the positive or negative primIdx axis.
        byte primSign =  delta[primIdx] > 0 ? (byte) 1 : -1;
        // Initialize the per-step movement for the non-primary axies.
        double secFac1 = (double) delta[secIdx1] / (double) delta[primIdx];
        double secFac2 = (double) delta[secIdx2] / (double) delta[primIdx];
        // Initialize the coordinates.
        int[] coordinate = new int[]{0, 0, 0};
        // Loop through each crossection along the primary axis, from start to end
        int primOffset = 0;
        int endOffset = delta[primIdx] + primSign;

        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        while (primOffset != endOffset) {
            coordinate[primIdx] = start[primIdx] + primOffset;
            coordinate[secIdx1] = Mth.floor((double)start[secIdx1] + (double)primOffset * secFac1);
            coordinate[secIdx2] = Mth.floor((double)start[secIdx2] + (double)primOffset * secFac2);
            BlockState blockState = this.levelAccessor.getBlockState(mutableBlockPos.set(coordinate[0], coordinate[1], coordinate[2]));
            if ( !(blockState.isAir() || blockState.is(BlockTags.LEAVES)) ) {
                // If the material of the checked block is anything other than
                // air or foliage, skip this tile.
                break;
            }
            primOffset += primSign;
        }

        return primOffset == endOffset ? -1 : Math.abs(primOffset);
    }

    private boolean checkLocation() {
        // Return true if the tree can be placed here.
        // Return false if the tree can not be placed here.

        // Examine the square under the trunk.  Is it grass or dirt?
        // If not, return false
        // Examine center column for how tall the tree can be.
        // If the checked height is shorter than height, but taller
        // than 4, set the tree to the maximum height allowed.
        // If the space is too short, return false.
        int[] startPosition = new int[]{ this.origin.getX(), this.origin.getY(), this.origin.getZ() };
        int[] endPosition = new int[]{ this.origin.getX(), this.origin.getY() + this.height - 1, this.origin.getZ() };

        BlockState blockState = this.levelAccessor.getBlockState(this.origin.below());
        // Check the location it is resting on
        if (!blockState.is(BlockTags.DIRT)) return false;
        // If the set height is good, go with that
        int allowedHeight = this.checkLine(startPosition, endPosition);
        if(allowedHeight == -1) return true;
        // If the space is too short, tell the build to abort
        if(allowedHeight < 6) return false;
        // If the space is shorter than the set height, but not too short
        // shorten the height, and tell the build to continue
        this.height = allowedHeight;
        return true;
    }

    // Викликати не обов'язково
    public BigBetaOakTree(LevelAccessor levelAccessor, RandomSource randomSource, BlockPos treePos, BetaBigTreeConfiguration configuration) {
        this.trunkProvider  = configuration.trunkProvider;
        this.foliageProvider = configuration.foliageProvider;
        this.decorators = configuration.decorators;

        // Initialize the instance fields for the level and the seed.
        this.levelAccessor = levelAccessor;
        this.randomSource = randomSource;
        // Initialize the origin of the tree trunk
        this.origin = treePos;

        // all of the parameters should be from 0.0 to 1.0
        // height scales the maximum overall height of the tree (still randomizes height within the possible range)
        // width scales the maximum overall width of the tree (keep this above 0.3 or so)
        // foliageDensity scales how many foliage clusters are created.
        //
        // Note, you can call "place" without calling "init".
        // This is the same as calling init(1.0,1.0,1.0) and then calling place.s
        this.heightVariance = configuration.height;
        if(configuration.height > 6) this.foliageHeight = 5;
        this.widthScale = configuration.width;
        this.foliageDensity = configuration.foliageDensity;
    }

//    // Викликати не обов'язково
//    public void init(BlockState trunkBlock, BlockState leavesBlock, double height, double width, double foliageDensity) {
//        this.trunkBlock  = trunkBlock;
//        this.leavesBlock = leavesBlock;
//
//        // all of the parameters should be from 0.0 to 1.0
//        // height scales the maximum overall height of the tree (still randomizes height within the possible range)
//        // width scales the maximum overall width of the tree (keep this above 0.3 or so)
//        // foliageDensity scales how many foliage clusters are created.
//        //
//        // Note, you can call "place" without calling "init".
//        // This is the same as calling init(1.0,1.0,1.0) and then calling place.s
//        this.heightVariance = (int) (height * 12.0D);
//        if(height > 0.5D) this.foliageHeight = 5;
//        this.widthScale = width;
//        this.foliageDensity = foliageDensity;
//    }

//    public boolean generate(LevelAccessor levelAccessor, RandomSource randomSource, BlockPos treePos) {
    @SuppressWarnings("ConstantValue")
    public boolean generate() {
        // Note to Markus.
        // currently the following fields are set randomly.  If you like, make them
        // parameters passed into "place".
        //
        // height: so the map generator can intelligently set the height of the tree,
        // and make forests with large trees in the middle and smaller ones on the edges.

//        // Initialize the instance fields for the level and the seed.
//        this.levelAccessor = levelAccessor;
//        this.randomSource = randomSource;
//        // Initialize the origin of the tree trunk
//        this.origin = treePos;
        // Sets the height.  Take out this line if height is passed as a parameter
        if(this.height == 0) {
            this.height = 5 + this.randomSource.nextInt(this.heightVariance);
        }

        if (!this.checkLocation()) return false;
        this.prepare();
        this.makeFoliage();
        this.makeTrunk();
        this.makeBranches();

        // застосовуємо декоратори
        Set<BlockPos> emptySet = Sets.newHashSet(); // пустий декоратор
        if (!this.decorators.isEmpty()) {
            TreeDecorator.Context context = new TreeDecorator.Context(this.levelAccessor, this::decoratorPlacer, this.randomSource, this.logSet, this.leavesSet, emptySet);
            this.decorators.forEach((treeDecorator) -> treeDecorator.place(context));
        }

        // Оновлення відстаней у листя до колод
        return BoundingBox.encapsulatingPositions(Iterables.concat(emptySet, this.logSet, this.leavesSet, emptySet, this.decoratorSet)).map((boundingBox) -> {
            DiscreteVoxelShape discretevoxelshape = TreeFeatureAccessor.updateLeaves(this.levelAccessor, boundingBox, this.logSet, this.decoratorSet, emptySet);
            StructureTemplate.updateShapeAtEdge(this.levelAccessor, 3, discretevoxelshape, boundingBox.minX(), boundingBox.minY(), boundingBox.minZ());
            return true;
        }).orElse(false);
    }


    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private void logPlacer(BlockPos blockPos, BlockState blockState) {
        this.logSet.add(blockPos.immutable());
        this.levelAccessor.setBlock(blockPos, blockState, 19);
    }

    private void leavesPlacer(BlockPos blockPos, BlockState blockState) {
        this.leavesSet.add(blockPos.immutable());
        this.levelAccessor.setBlock(blockPos, blockState, 19);
    }

    private void decoratorPlacer(BlockPos blockPos, BlockState blockState) {
        this.decoratorSet.add(blockPos.immutable());
        this.levelAccessor.setBlock(blockPos, blockState, 19);
    }
}
