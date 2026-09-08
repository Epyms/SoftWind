package ua.zeros.softwind.entity.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.item.Items;
import ua.zeros.softwind.entity.animal.Duck;

import java.util.EnumSet;

public class DuckJockeyTridentAttackGoal extends Goal {
    private final RangedAttackMob rangedAttackMob;
    private LivingEntity target;
    private int attackTime = -1;
    private final double speedModifier;
    private int seeTime;
    private final int attackIntervalMin;
    private final int attackIntervalMax;
    private final float attackRadius;
    private final float attackRadiusSqr;
    private final float avoidTargetRadiusSqr;
    private final PathfinderMob mob;
    private Duck duckVehicle;
    private int strafingTime = -1;
    private boolean strafingClockwise;

    public DuckJockeyTridentAttackGoal(RangedAttackMob rangedAttackMob, double speedModifier, int attackIntervalMix, int attackIntervalMax, float attackRadius) {
        if (!(rangedAttackMob instanceof LivingEntity)) {
            throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
        } else {
            this.rangedAttackMob = rangedAttackMob;
            this.mob = (PathfinderMob)rangedAttackMob;
            this.speedModifier = speedModifier;
            this.attackIntervalMin = attackIntervalMix;
            this.attackIntervalMax = attackIntervalMax;
            this.attackRadius = attackRadius;
            this.attackRadiusSqr = attackRadius * attackRadius;
            this.avoidTargetRadiusSqr = this.attackRadiusSqr / 6;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }
    }

    public boolean canContinueToUse() {
        return this.canUse();
    }

    public boolean canUse() {
        LivingEntity livingentity = this.mob.getTarget();
        boolean canUse = false;
        if (livingentity != null && livingentity.isAlive() && !livingentity.isInvisible()) {
            this.target = livingentity;
            canUse = true;
        }

        this.duckVehicle = this.mob.getVehicle() instanceof Duck duck ? duck : null;
        return this.mob.isBaby() && this.duckVehicle != null && this.duckVehicle.isAlive() && canUse && this.mob.getMainHandItem().is(Items.TRIDENT);
    }

    public void start() {
        super.start();
        this.mob.setAggressive(true);
        this.mob.startUsingItem(InteractionHand.MAIN_HAND);
    }

    public void stop() {
        this.target = null;
        this.seeTime = 0;
        this.attackTime = -1;
        this.mob.stopUsingItem();
        this.mob.setAggressive(false);
    }

    public void tick() {
        double sqrDistance = this.mob.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
        boolean flag = this.mob.getSensing().hasLineOfSight(this.target);
        if (flag) {
            ++this.seeTime;
        } else {
            this.seeTime = 0;
        }


        if (!(sqrDistance > (double) this.attackRadiusSqr) && this.seeTime >= 5) {
            this.mob.getNavigation().stop();
            ++this.strafingTime;
        } else {
            this.mob.getNavigation().moveTo(this.target, this.speedModifier);
            this.strafingTime = -1;
        }

        if (this.strafingTime >= 20) {
            if ((double)this.mob.getRandom().nextFloat() < 0.3D) {
                this.strafingClockwise = !this.strafingClockwise;
            }
            this.strafingTime = 0;
        }

        if (this.strafingTime > -1 && sqrDistance <= (double) this.avoidTargetRadiusSqr) {
            this.mob.getNavigation().stop();
            this.mob.getMoveControl().strafe(-0.5F, this.strafingClockwise ? 0.5F : -0.5F);
            this.mob.lookAt(this.target, 30.0F, 30.0F);
            this.duckVehicle.lookAt(this.target, 30.0F, 30.0F);
        } else {
            this.mob.getLookControl().setLookAt(this.target, 30.0F, 30.0F);
        }

        if (--this.attackTime == 0) {
            if (!flag) {
                return;
            }

            float f = (float)Math.sqrt(sqrDistance) / this.attackRadius;
            float f1 = Mth.clamp(f, 0.1F, 1.0F);
            this.rangedAttackMob.performRangedAttack(this.target, f1);
            this.attackTime = Mth.floor(f * (float)(this.attackIntervalMax - this.attackIntervalMin) + (float)this.attackIntervalMin);
        } else if (this.attackTime < 0) {
            this.attackTime = Mth.floor(Mth.lerp(Math.sqrt(sqrDistance) / (double)this.attackRadius, this.attackIntervalMin, this.attackIntervalMax));
        }
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }
}
