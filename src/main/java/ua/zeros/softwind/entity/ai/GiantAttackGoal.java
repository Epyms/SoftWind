package ua.zeros.softwind.entity.ai;

import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.monster.Giant;

public class GiantAttackGoal extends MeleeAttackGoal {
    public GiantAttackGoal(Giant giant, double speedModifier, boolean followingTargetEvenIfNotSeen) {
        super(giant, speedModifier, followingTargetEvenIfNotSeen);
    }
}
