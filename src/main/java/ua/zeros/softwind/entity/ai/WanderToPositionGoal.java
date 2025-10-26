package ua.zeros.softwind.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.interfaces.IWanderTarget;

import java.util.EnumSet;

// Просто копія класу, тому що оригінальний клас приватний
public class WanderToPositionGoal extends Goal {
    private final WanderingTrader trader;
    private final double stopDistance;
    private final double speedModifier;

    public WanderToPositionGoal(WanderingTrader wanderingTrader, double stopDistance, double speedModifier) {
        this.trader = wanderingTrader;
        this.stopDistance = stopDistance;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    public void stop() {
        this.trader.setWanderTarget(null);
        this.trader.getNavigation().stop();
    }

    public boolean canUse() {
        if (this.trader instanceof IWanderTarget iWanderTarget) {
            BlockPos blockpos = iWanderTarget.softwind$getWanderTarget();
            return blockpos != null && this.isTooFarAway(blockpos, this.stopDistance);
        }
        return false;
    }

    public void tick() {
        if (this.trader instanceof IWanderTarget iWanderTarget) {
            BlockPos blockpos = iWanderTarget.softwind$getWanderTarget();
            if (blockpos != null && this.trader.getNavigation().isDone()) {
                if (this.isTooFarAway(blockpos, 10.0D)) {
                    Vec3 vec3 = (new Vec3((double) blockpos.getX() - this.trader.getX(), (double) blockpos.getY() - this.trader.getY(), (double) blockpos.getZ() - this.trader.getZ())).normalize();
                    Vec3 vec31 = vec3.scale(10.0D).add(this.trader.getX(), this.trader.getY(), this.trader.getZ());
                    this.trader.getNavigation().moveTo(vec31.x, vec31.y, vec31.z, this.speedModifier);
                } else {
                    this.trader.getNavigation().moveTo(blockpos.getX(), blockpos.getY(), blockpos.getZ(), this.speedModifier);
                }
            }
        }
    }

    private boolean isTooFarAway(BlockPos blockPos, double p_35905_) {
        return !blockPos.closerToCenterThan(this.trader.position(), p_35905_);
    }
}
