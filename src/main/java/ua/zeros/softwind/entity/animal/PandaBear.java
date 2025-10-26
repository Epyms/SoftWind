package ua.zeros.softwind.entity.animal;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.PolarBear;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import ua.zeros.softwind.entity.ModEntityType;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PandaBear extends PolarBear {
    public PandaBear(EntityType<? extends PandaBear> entityType, Level level) {
        super(entityType, level);
    }

    // Копіювання поведінки, бо деякі поведінки прив'язані до класу PolarBear
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PandaBear.PolarBearMeleeAttackGoal());
        this.goalSelector.addGoal(1, new PandaBear.PolarBearPanicGoal());
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.25D));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new PandaBear.PolarBearHurtByTargetGoal());
//        this.targetSelector.addGoal(2, new GrizzlyBear.PolarBearAttackPlayersGoal()); // Атакувати гравців коли поруч дитина ведмедя
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, this::isAngryAt));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Fox.class, 10, true, true, null));
        this.targetSelector.addGoal(5, new ResetUniversalAngerTargetGoal<>(this, false));
    }

    @Nullable
    public AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return ModEntityType.PANDA_BEAR.get().create(serverLevel);
    }


    protected class PolarBearMeleeAttackGoal extends MeleeAttackGoal {
        public PolarBearMeleeAttackGoal() {
            super(PandaBear.this, 1.25D, true);
        }

        protected void checkAndPerformAttack(LivingEntity livingEntity, double p_29590_) {
            double d0 = this.getAttackReachSqr(livingEntity);
            if (p_29590_ <= d0 && this.isTimeToAttack()) {
                this.resetAttackCooldown();
                this.mob.doHurtTarget(livingEntity);
                PandaBear.this.setStanding(false);
            } else if (p_29590_ <= d0 * 2.0D) {
                if (this.isTimeToAttack()) {
                    PandaBear.this.setStanding(false);
                    this.resetAttackCooldown();
                }

                if (this.getTicksUntilNextAttack() <= 10) {
                    PandaBear.this.setStanding(true);
                    PandaBear.this.playWarningSound();
                }
            } else {
                this.resetAttackCooldown();
                PandaBear.this.setStanding(false);
            }

        }

        public void stop() {
            PandaBear.this.setStanding(false);
            super.stop();
        }

        protected double getAttackReachSqr(LivingEntity livingEntity) {
            return 4.0F + livingEntity.getBbWidth();
        }
    }

    protected class PolarBearPanicGoal extends PanicGoal {
        public PolarBearPanicGoal() {
            super(PandaBear.this, 2.0D);
        }

        protected boolean shouldPanic() {
            return this.mob.getLastHurtByMob() != null && this.mob.isBaby() || this.mob.isOnFire();
        }
    }

    protected class PolarBearHurtByTargetGoal extends HurtByTargetGoal {
        public PolarBearHurtByTargetGoal() {
            super(PandaBear.this);
        }

        public void start() {
            super.start();
            if (PandaBear.this.isBaby()) {
                this.alertOthers();
                this.stop();
            }

        }

        protected void alertOther(Mob mob, LivingEntity livingEntity) {
            if (mob instanceof PandaBear && !mob.isBaby()) {
                super.alertOther(mob, livingEntity);
            }

        }
    }
}
