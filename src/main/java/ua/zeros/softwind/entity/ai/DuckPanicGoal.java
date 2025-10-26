package ua.zeros.softwind.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.EnumSet;

@SuppressWarnings("SameParameterValue")
public class DuckPanicGoal extends Goal {
    protected final PathfinderMob duck;
    protected final double speedModifier;
    protected double posX;
    protected double posY;
    protected double posZ;
    protected boolean isRunning;

    public DuckPanicGoal(PathfinderMob pathfinderMob, double speedModifier) {
        this.duck = pathfinderMob;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    public boolean canUse() {
        if (!this.shouldPanic()) {
            return false;
        } else {
            if (this.duck.isOnFire()) {
                BlockPos blockpos = this.lookForWater(this.duck.level(), this.duck, 5);
                if (blockpos != null) {
                    this.posX = blockpos.getX();
                    this.posY = blockpos.getY();
                    this.posZ = blockpos.getZ();
                    return true;
                }
            }

            return this.findRandomPosition();
        }
    }

    protected boolean shouldPanic() {
        return this.duck.getLastHurtByMob() != null || this.duck.isFreezing() || this.duck.isOnFire();
    }

    protected boolean findRandomPosition() {
        Vec3 vec3; //= DefaultRandomPos.getPos(this.mob, 5, 4);

        boolean flag = false;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i = 0; i < 10; i++) {
            vec3 = DefaultRandomPos.getPos(this.duck, 5, 4);
            if (vec3 != null) {
                mutableBlockPos.set(vec3.x, vec3.y, vec3.z);
                if (this.duck.level().getBlockState(mutableBlockPos).is(Blocks.WATER)) {
                    if (this.duck.level().getBlockState(mutableBlockPos.above()).is(Blocks.AIR)) {
                        flag = true;
                    }
                } else {
                    flag = true;
                }
                if (flag) {
                    this.posX = vec3.x;
                    this.posY = vec3.y;
                    this.posZ = vec3.z;
                    return true;
                }
            }
        }

        return false;


//        this.mob.level().getBlockState(new )


//        if (vec3 == null) {
//            return false;
//        } else {
//            this.posX = vec3.x;
//            this.posY = vec3.y;
//            this.posZ = vec3.z;
//            return true;
//        }
    }

    public void start() {
        this.duck.getNavigation().moveTo(this.posX, this.posY, this.posZ, this.speedModifier);
        this.isRunning = true;
    }

    public void stop() {
        this.isRunning = false;
    }

    public boolean canContinueToUse() {
        return !this.duck.getNavigation().isDone();
    }

    @Nullable
    protected BlockPos lookForWater(BlockGetter blockGetter, Entity entity, int p_198175_) {
        BlockPos blockpos = entity.blockPosition();
        return !blockGetter.getBlockState(blockpos).getCollisionShape(blockGetter, blockpos).isEmpty() ? null : BlockPos.findClosestMatch(entity.blockPosition(), p_198175_, 1, (p_196649_) -> blockGetter.getFluidState(p_196649_).is(FluidTags.WATER)).orElse(null);
    }
}
