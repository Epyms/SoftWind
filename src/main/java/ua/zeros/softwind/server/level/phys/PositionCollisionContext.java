package ua.zeros.softwind.server.level.phys;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class PositionCollisionContext implements CollisionContext {
    private final double y;

    public PositionCollisionContext(double y) {
        this.y = y;
    }

    @Override
    public boolean isDescending() {
        return false;
    }

    @Override
    public boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue) {
        return this.y > pos.getY() + shape.max(Direction.Axis.Y) - 1.0E-5F;
    }

    @Override
    public boolean isHoldingItem(@NotNull Item item) {
        return false;
    }

    @Override
    public boolean canStandOnFluid(@NotNull FluidState fluidStateAbove, @NotNull FluidState fluid) {
        return false;
    }
}
