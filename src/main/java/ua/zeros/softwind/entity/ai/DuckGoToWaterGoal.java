package ua.zeros.softwind.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.animal.Duck;

public class DuckGoToWaterGoal extends MoveToBlockGoal {
    private static final int GIVE_UP_TICKS = 1200;
    private final Duck duck;

    public DuckGoToWaterGoal(Duck duck, double speedModifier) {
        super(duck, speedModifier, 24, 3);
        this.duck = duck;
    }

    public boolean canUse() {
        return !this.duck.isBaby() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return !this.duck.isInWater() && this.tryTicks <= GIVE_UP_TICKS && this.isValidTarget(this.duck.level(), this.blockPos);
    }

    @Override
    public void start() {
        super.start();
    }

    protected void moveMobToBlock() {
        this.mob.getNavigation().moveTo((double)((float)this.blockPos.getX()) + 0.5D, (this.blockPos.getY()), (double)((float)this.blockPos.getZ()) + 0.5D, this.speedModifier);
    }

    @Override
    public boolean shouldRecalculatePath() {
        return this.tryTicks % 160 == 0;
    }

    @Override
    protected boolean isValidTarget(LevelReader levelReader, @NotNull BlockPos blockPos) {
        return levelReader.getBlockState(blockPos).is(Blocks.WATER) && levelReader.getBlockState(blockPos.above()).is(Blocks.AIR);
    }
}
