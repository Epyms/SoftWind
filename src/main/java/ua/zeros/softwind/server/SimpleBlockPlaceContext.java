package ua.zeros.softwind.server;

import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

/// Контекст без наявності Player, замінено на простий Entity
public class SimpleBlockPlaceContext extends BlockPlaceContext {
    private final Entity entity;

    public SimpleBlockPlaceContext(Level level, Entity entity, InteractionHand interactionHand, ItemStack itemStack, BlockHitResult blockHitResult) {
        super(level, null, interactionHand, itemStack, blockHitResult);
        this.entity = entity;
    }

    @Override
    public @NotNull Direction getNearestLookingDirection() {
        return Direction.orderedByNearest(this.entity)[0];
    }

    @Override
    public @NotNull Direction getNearestLookingVerticalDirection() {
        return Direction.getFacingAxis(this.entity, Direction.Axis.Y);
    }

    @Override
    public Direction @NotNull [] getNearestLookingDirections() {
        Direction[] adirection = Direction.orderedByNearest(this.entity);
        if (this.replaceClicked) {
            return adirection;
        } else {
            Direction direction = this.getClickedFace();

            int i;
            for(i = 0; i < adirection.length && adirection[i] != direction.getOpposite(); ++i) {}

            if (i > 0) {
                System.arraycopy(adirection, 0, adirection, 1, i);
                adirection[0] = direction.getOpposite();
            }

            return adirection;
        }
    }
}
