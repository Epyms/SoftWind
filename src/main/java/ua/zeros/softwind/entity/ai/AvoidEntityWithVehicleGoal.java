package ua.zeros.softwind.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;


/// Звичайна поведінка уникнення, але наявний множник швидкості для транспорту (коня)
public class AvoidEntityWithVehicleGoal<T extends LivingEntity> extends AvoidEntityGoal<T> {
    private final double sprintSpeedModifier;
    private final double walkSpeedModifier;
    private final double vehicleSpeedMultiplier; // множник швидкості якщо моб сидить на комусь
    private int stuckTimer = 60;

    public AvoidEntityWithVehicleGoal(PathfinderMob pathfinderMob, Class<T> avoidClass, float maxDist, double walkSpeedModifier, double sprintSpeedModifier, double vehicleSpeedMultiplier) {
        super(pathfinderMob, avoidClass, maxDist, walkSpeedModifier, sprintSpeedModifier);
        this.sprintSpeedModifier = sprintSpeedModifier;
        this.walkSpeedModifier = walkSpeedModifier;
        this.vehicleSpeedMultiplier = vehicleSpeedMultiplier;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.toAvoid == null || !this.toAvoid.isAlive()) return false;
        return !this.mob.getNavigation().isDone();
    }

    @Override
    public void start() {
        // Якщо моб на транспорті, то перераховуємо шлях з урахуванням розмірів коня/транспорту
        if (this.mob.isPassenger()) {
            BlockPos targetPos = this.path.getTarget();
            this.mob.getNavigation().moveTo(targetPos.getX(), targetPos.getY(), targetPos.getZ(), this.getSpeed(this.walkSpeedModifier));
        } else {
            this.mob.getNavigation().moveTo(this.path, this.getSpeed(this.walkSpeedModifier));
        }
    }

    @Override
    public void stop() {
        this.toAvoid = null;
        this.mob.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (this.mob.getNavigation().isStuck()) {
            if (--this.stuckTimer == 0) {
                this.mob.getNavigation().stop();
                return;
            }
        } else {
            this.stuckTimer = 60;
        }


        if (this.toAvoid != null && this.mob.distanceToSqr(this.toAvoid) < 49.0D) {
            this.mob.getNavigation().setSpeedModifier(this.getSpeed(this.sprintSpeedModifier));
        } else {
            this.mob.getNavigation().setSpeedModifier(this.getSpeed(this.walkSpeedModifier));
        }

        BlockPos targetPos = this.mob.getNavigation().getTargetPos();
        if (this.mob.getVehicle() instanceof Mob vehicleMob && targetPos != null ) {
            this.mob.getLookControl().setLookAt(targetPos.getX(), targetPos.getY(), targetPos.getZ(), 30.0F, 30.0F);

            // отримання кута повороту у напрямку руху
            double d0 = targetPos.getX() - this.mob.getX();
            double d1 = targetPos.getZ() - this.mob.getZ();
            if (d0 * d0 + d1 * d1 > 1.0E-5D) {
                float targetYRot = (float)(Mth.atan2(d1, d0) * (double)(180F / (float)Math.PI)) - 90.0F;
                this.mob.setYRot(targetYRot);
                this.mob.yHeadRot = targetYRot;

                this.mob.getLookControl().setLookAt(targetPos.getX(), targetPos.getY(), targetPos.getZ(), 30.0F, 30.0F);
                vehicleMob.getLookControl().setLookAt(targetPos.getX(), targetPos.getY(), targetPos.getZ(), 30.0F, 30.0F);
            }
        }
    }

    protected double getSpeed(double speed) {
        return this.mob.getVehicle() != null ? speed * this.vehicleSpeedMultiplier : speed;
    }
}
