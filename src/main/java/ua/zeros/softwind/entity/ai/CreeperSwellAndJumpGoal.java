package ua.zeros.softwind.entity.ai;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.interfaces.ICreeperBedTarget;

import java.util.EnumSet;

// Поліпшена версія поведінки кріпера для підриву гравця
// кріпер не зупиняється коли близько, але знаходиться за стіною та з певною ймовірністю стрибає в ціль коли вибухає
public class CreeperSwellAndJumpGoal extends Goal {
    private final RandomSource randomSource = RandomSource.create();
    private final Creeper creeper;
    private LivingEntity target;

    public CreeperSwellAndJumpGoal(Creeper creeper) {
        this.creeper = creeper;
        this.setFlags(EnumSet.of(Flag.JUMP, Goal.Flag.MOVE));
    }

    // Додає перевірку на пряму видимість цілі, щоб навігація не зупинялася коли ціль за стінкою і в зоні дії цього goal
    public boolean canUse() {
        if (this.creeper instanceof ICreeperBedTarget iCreeper) {
            LivingEntity livingentity = this.creeper.getTarget();
            boolean flag = livingentity != null && this.creeper.distanceToSqr(livingentity) < 9.0D && this.creeper.getSensing().hasLineOfSight(livingentity);
            return (!iCreeper.sw$haveBedTarget() && this.creeper.getSwellDir() > 0) || flag;
        }
        return false;
    }

    public boolean canContinueToUse() {
        return this.canUse();
    }

    public void start() {
        this.creeper.getNavigation().stop();
        this.target = this.creeper.getTarget();
        if (this.target != null && this.randomSource.nextFloat() < 0.75 && this.creeper.distanceToSqr(this.target) > 5.0D) this.jumpToTarget();
    }

    public void stop() {
        this.target = null;
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        if (this.target == null) {
            this.creeper.setSwellDir(-1);
        } else if (this.creeper.distanceToSqr(this.target) > 49.0D) {
            this.creeper.setSwellDir(-1);
        } else if (!this.creeper.getSensing().hasLineOfSight(this.target)) {
            this.creeper.setSwellDir(-1);
        } else {
            this.creeper.setSwellDir(1);
        }
    }


    public void jumpToTarget() {
        if (this.target == null) return;
        Vec3 vec3 = this.creeper.getDeltaMovement();
        Vec3 vec31 = new Vec3(this.target.getX() - this.creeper.getX(), 0.0D, this.target.getZ() - this.creeper.getZ());
        if (vec31.lengthSqr() > 1.0E-7D) {
            vec31 = vec31.normalize().scale(0.4D).add(vec3.scale(0.2D));
        }

        // 0.4F сила стрибка
        this.creeper.setDeltaMovement(vec31.x, 0.4F, vec31.z);
    }
}
