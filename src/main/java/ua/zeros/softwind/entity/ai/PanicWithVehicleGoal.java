package ua.zeros.softwind.entity.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.PanicGoal;

public class PanicWithVehicleGoal extends PanicGoal {
    private final double vehicleSpeedMultiplier; // множник швидкості якщо моб сидить на комусь

    public PanicWithVehicleGoal(PathfinderMob pathfinderMob, double speedModifier, double vehicleSpeedMultiplier) {
        super(pathfinderMob, speedModifier);
        this.vehicleSpeedMultiplier = vehicleSpeedMultiplier;
    }

    @Override
    public void start() {
        this.mob.getNavigation().moveTo(this.posX, this.posY, this.posZ, this.getSpeed(this.speedModifier));
        this.isRunning = true;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.mob.getVehicle() != null) {
            this.mob.getLookControl().setLookAt(this.posX, this.posY, this.posZ, 30.0F, 30.0F);

            // отримання кута повороту у напрямку руху
            double d0 = this.posX - this.mob.getX();
            double d1 = this.posZ - this.mob.getZ();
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
