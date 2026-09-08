package ua.zeros.softwind.entity.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;

/// Звичайна поведінка випадкового бродіння по світу, але наявний множник швидкості для транспорту (коня)
public class WaterAvoidingRandomStrollWithVehicleGoal extends WaterAvoidingRandomStrollGoal {
    private final double vehicleSpeedMultiplier; // множник швидкості якщо моб сидить на комусь

    public WaterAvoidingRandomStrollWithVehicleGoal(PathfinderMob pathfinderMob, double speedModifier, double vehicleSpeedMultiplier) {
        super(pathfinderMob, speedModifier);
        this.vehicleSpeedMultiplier = vehicleSpeedMultiplier;
    }

    @Override
    public void start() {
        this.mob.getNavigation().moveTo(this.wantedX, this.wantedY, this.wantedZ, this.getSpeed(this.speedModifier));
    }

    @Override
    public void tick() {
        super.tick();

        if (this.mob.getVehicle() != null) {
            this.mob.getLookControl().setLookAt(this.wantedX, this.wantedY, this.wantedZ, 30.0F, 30.0F);

            // отримання кута повороту у напрямку руху
            double d0 = this.wantedX - this.mob.getX();
            double d1 = this.wantedZ - this.mob.getZ();
            if (d0 * d0 + d1 * d1 > 1.0E-5D) {
                float targetYRot = (float)(Mth.atan2(d1, d0) * (double)(180F / (float)Math.PI)) - 90.0F;
                this.mob.setYRot(targetYRot);
                this.mob.yHeadRot = targetYRot;
            }
        }
    }

    protected double getSpeed(double speed) {
        return this.mob.getVehicle() != null ? speed * this.vehicleSpeedMultiplier : speed;
    }
}
