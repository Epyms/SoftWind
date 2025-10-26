package ua.zeros.softwind.entity.ai;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.item.Items;
import ua.zeros.softwind.entity.animal.Duck;

public class DuckJockeyTridentAttackGoal extends RangedAttackGoal {
    private final Mob mob;

    public DuckJockeyTridentAttackGoal(RangedAttackMob rangedAttackMob, double speedModifier, int attackInterval, float attackRadius) {
        super(rangedAttackMob, speedModifier, attackInterval, attackRadius);
        this.mob = (Mob) rangedAttackMob;
    }

    public boolean canUse() {
        return this.mob.isBaby() && this.mob.getVehicle() instanceof Duck && super.canUse() && this.mob.getMainHandItem().is(Items.TRIDENT);
    }

    public void start() {
        super.start();
        this.mob.setAggressive(true);
        this.mob.startUsingItem(InteractionHand.MAIN_HAND);
    }

    public void stop() {
        super.stop();
        this.mob.stopUsingItem();
        this.mob.setAggressive(false);
    }
}
