package ua.zeros.softwind.entity.ai;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Path;

import java.util.EnumSet;

public class MeleeAttackWithVehicleGoal extends Goal {
    protected final PathfinderMob mob;
    private final double speedModifier;
    private final boolean followingTargetEvenIfNotSeen;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private int ticksUntilNextPathRecalculation;
    private int ticksUntilNextAttack;
    private long lastCanUseCheck;
    private Path path;
    private final double vehicleSpeedMultiplier; // множник швидкості якщо моб сидить на комусь

    public MeleeAttackWithVehicleGoal(PathfinderMob pathfinderMob, double speedModifier, double vehicleSpeedMultiplier, boolean followingTargetEvenIfNotSeen) {
        this.mob = pathfinderMob;
        this.speedModifier = speedModifier;
        this.followingTargetEvenIfNotSeen = followingTargetEvenIfNotSeen;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        this.vehicleSpeedMultiplier = vehicleSpeedMultiplier;
    }

    public boolean canUse() {
        long i = this.mob.level().getGameTime();
        if (i - this.lastCanUseCheck < 20L) {
            return false;
        } else {
            this.lastCanUseCheck = i;
            LivingEntity livingentity = this.mob.getTarget();
            if (livingentity == null) {
                return false;
            } else if (!livingentity.isAlive()) {
                return false;
            } else {
                this.path = this.mob.getNavigation().createPath(livingentity, 0);
                if (this.path != null) {
                    return true;
                } else {
                    return this.getAttackReachSqr(livingentity) >= this.mob.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ());
                }
            }
        }
    }

    public boolean canContinueToUse() {
        LivingEntity livingentity = this.mob.getTarget();
        if (livingentity == null) {
            return false;
        } else if (!livingentity.isAlive()) {
            return false;
        } else if (!this.followingTargetEvenIfNotSeen) {
            return !this.mob.getNavigation().isDone();
        } else if (!this.mob.isWithinRestriction(livingentity.blockPosition())) {
            return false;
        } else {
            return !(livingentity instanceof Player) || !livingentity.isSpectator() && !((Player)livingentity).isCreative();
        }
    }

    public void start() {
        /// Якщо на коні, то створити новий шлях з урахуванням розмірів транспорту
        if (this.mob.isPassenger()) {
            this.mob.getNavigation().moveTo(this.mob.getTarget(), this.getSpeed(this.speedModifier));
        } else {
            this.mob.getNavigation().moveTo(this.path, this.speedModifier);
        }
        this.mob.setAggressive(true);
        this.ticksUntilNextPathRecalculation = 0;
        this.ticksUntilNextAttack = 0;
    }

    public void stop() {
        LivingEntity livingentity = this.mob.getTarget();
        if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity)) {
            this.mob.setTarget(null);
        }

        this.mob.setAggressive(false);
        this.mob.getNavigation().stop();
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        LivingEntity livingentity = this.mob.getTarget();
        if (livingentity != null) {
            this.mob.getLookControl().setLookAt(livingentity, 30.0F, 30.0F);
            double dist;
            if (this.mob.getVehicle() != null) {
                // Рахуємо дистанцію від самого транспорту, щоб уникнути похибки через висоту посадки вершника (Y-координату)
                dist = this.mob.getVehicle().distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ());
            } else {
                dist = this.mob.getPerceivedTargetDistanceSquareForMeleeAttack(livingentity);
            }

            this.ticksUntilNextPathRecalculation = Math.max(this.ticksUntilNextPathRecalculation - 1, 0);
            if ((this.followingTargetEvenIfNotSeen || this.mob.getSensing().hasLineOfSight(livingentity)) && this.ticksUntilNextPathRecalculation <= 0 && (this.pathedTargetX == 0.0D && this.pathedTargetY == 0.0D && this.pathedTargetZ == 0.0D || livingentity.distanceToSqr(this.pathedTargetX, this.pathedTargetY, this.pathedTargetZ) >= 1.0D || this.mob.getRandom().nextFloat() < 0.05F)) {
                this.pathedTargetX = livingentity.getX();
                this.pathedTargetY = livingentity.getY();
                this.pathedTargetZ = livingentity.getZ();
                this.ticksUntilNextPathRecalculation = 4 + this.mob.getRandom().nextInt(7);
                if (dist > 1024.0D) {
                    this.ticksUntilNextPathRecalculation += 10;
                } else if (dist > 256.0D) {
                    this.ticksUntilNextPathRecalculation += 5;
                }

                if (!this.mob.getNavigation().moveTo(livingentity, this.getSpeed(this.speedModifier))) {
                    this.ticksUntilNextPathRecalculation += 15;
                }

                this.ticksUntilNextPathRecalculation = this.adjustedTickDelay(this.ticksUntilNextPathRecalculation);
            }

            this.ticksUntilNextAttack = Math.max(this.ticksUntilNextAttack - 1, 0);
            this.checkAndPerformAttack(livingentity, dist);
        }
    }

    protected void checkAndPerformAttack(LivingEntity livingEntity, double p_25558_) {
        double dist = this.getAttackReachSqr(livingEntity);
        if (p_25558_ <= dist && this.ticksUntilNextAttack <= 0) {
            this.resetAttackCooldown();
            this.mob.swing(InteractionHand.MAIN_HAND);
            this.mob.doHurtTarget(livingEntity);
        }
    }

    protected void resetAttackCooldown() {
        this.ticksUntilNextAttack = this.adjustedTickDelay(20);
    }

    protected double getAttackReachSqr(LivingEntity livingEntity) {
        float reach = this.mob.getBbWidth() * 2;

        // Якщо моб на транспорті, збільшуємо радіус
        if (this.mob.getVehicle() != null) {
            // Беремо ширину транспорту (вона зазвичай більша)
            float vehicleWidth = this.mob.getVehicle().getBbWidth();

            // Беремо більше значення і додаємо бонус дальності атаки (наприклад, + 1.0 блок)
            // Цей бонус компенсує те, що вершник сидить високо і трохи позаду
            reach = Math.max(reach, vehicleWidth * 2.0F) + 1.0F;
        }

        return reach * reach + livingEntity.getBbWidth();
    }

    protected double getSpeed(double speed) {
        return this.mob.getVehicle() != null ? speed * this.vehicleSpeedMultiplier : speed;
    }
}
