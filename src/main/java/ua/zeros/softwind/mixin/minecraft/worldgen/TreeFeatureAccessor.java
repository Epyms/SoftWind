package ua.zeros.softwind.mixin.minecraft.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Set;

@Mixin(TreeFeature.class)
public interface TreeFeatureAccessor {
    @Invoker("updateLeaves")
    static DiscreteVoxelShape updateLeaves(LevelAccessor levelAccessor, BoundingBox boundingBox, Set<BlockPos> logSet, Set<BlockPos> decoratorSet, Set<BlockPos> decoratorSet1) {
        throw new UnsupportedOperationException();
    }
}
