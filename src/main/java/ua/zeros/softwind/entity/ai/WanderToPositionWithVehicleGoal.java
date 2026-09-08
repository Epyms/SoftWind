package ua.zeros.softwind.entity.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.npc.WanderingTrader;

/// Звичайна поведінка "йти до позиції", але наявний множник швидкості для транспорту (коня)
public class WanderToPositionWithVehicleGoal extends WanderToPositionGoal {
    private final double vehicleSpeedMultiplier; // множник швидкості якщо моб сидить на комусь

    public WanderToPositionWithVehicleGoal(WanderingTrader wanderingTrader, double stopDistance, double speedModifier, double vehicleSpeedMultiplier) {
        super(wanderingTrader, stopDistance, speedModifier);
        this.vehicleSpeedMultiplier = vehicleSpeedMultiplier;
    }

    protected void moveAndLook(double x, double y, double z) {
        super.moveAndLook(x, y, z);

        // Поворот крамаря у напрямку руху
        if (this.trader.getVehicle() != null) {
            this.trader.getLookControl().setLookAt(x, y, z, 30.0F, 30.0F);

            // отримання кута повороту у напрямку руху
            double d0 = x - this.trader.getX();
            double d1 = z - this.trader.getZ();
            if (d0 * d0 + d1 * d1 > 1.0E-5D) {
                float targetYRot = (float)(Mth.atan2(d1, d0) * (double)(180F / (float)Math.PI)) - 90.0F;
                this.trader.setYRot(targetYRot);
                this.trader.yHeadRot = targetYRot;
            }
        }
    }

    @Override
    protected double getSpeed(double speed) {
        return this.trader.getVehicle() != null ? speed * this.vehicleSpeedMultiplier : speed;
    }
}
