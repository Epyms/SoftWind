package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.entity.ai.GiantAttackGoal;

import javax.annotation.ParametersAreNonnullByDefault;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
@Mixin(Giant.class)
public class MixinGiant extends Monster {
    protected MixinGiant(EntityType<? extends Monster> entityType, Level level) {super(entityType, level);}


    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(EntityType<? extends Giant> entityType, Level level, CallbackInfo ci) {
        this.refreshDimensions();
    }

    // невеличке коригування розміру хітбокса гіганта
    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return new EntityDimensions(3.0F, 11.7F, false);
    }

    @Inject(method = "createAttributes", at = @At("HEAD"), cancellable = true)
    private static void createAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.setReturnValue(Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.4D)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.ATTACK_DAMAGE, 50.0D));
//                .add(Attributes.ARMOR, 4.0D).add(Attributes.SPAWN_REINFORCEMENTS_CHANCE));
    }

    @Override
    protected void registerGoals() {
//        this.goalSelector.addGoal(4, new Zombie.ZombieAttackTurtleEggGoal(this, 1.0D, 3));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.softwind$addBehaviourGoals();
    }

    @Unique
    protected void softwind$addBehaviourGoals() {
        this.goalSelector.addGoal(2, new GiantAttackGoal((Giant)(Object)this, 1.0D, false));
//        this.goalSelector.addGoal(2, new ZombieAttackGoal(this, 1.0D, false));
//        this.goalSelector.addGoal(6, new MoveThroughVillageGoal(this, 1.0D, true, 4, this::canBreakDoors));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers(ZombifiedPiglin.class));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
//        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
//        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
//        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Turtle.class, 10, true, false, Turtle.BABY_ON_LAND_SELECTOR));
    }


//    private float swimAmount;
//    private float swimAmountO;
//    private void updateSwimAmount() {
//        this.swimAmountO = this.swimAmount;
//        if (this.isVisuallySwimming()) {
//            this.swimAmount = Math.min(1.0F, this.swimAmount + 0.09F);
//        } else {
//            this.swimAmount = Math.max(0.0F, this.swimAmount - 0.09F);
//        }
//
//    }


//    @Override
//    public void tick() {
//        System.out.printf("isNoAi: %s, followRange: %s \n", this.isNoAi(), this.getAttribute(Attributes.ATTACK_DAMAGE).getValue());
//        super.tick();
//    }

//    @Override
//    public float getSwimAmount(float p_20999_) {
//        return Mth.lerp(p_20999_, this.swimAmountO, this.swimAmount);
//    }

    ///  Spawn  ////////////////////////////////////////////////////////////////////////////////////////////////////////
//    @Override
//    public SpawnGroupData finalizeSpawn(ServerLevelAccessor p_34297_, DifficultyInstance p_34298_, MobSpawnType p_34299_, @Nullable SpawnGroupData p_34300_, @Nullable CompoundTag p_34301_) {
//        return super.finalizeSpawn(p_34297_, p_34298_, p_34299_, p_34300_, p_34301_);
//    }

    @Override public boolean checkSpawnRules(LevelAccessor levelAccessor, MobSpawnType mobSpawnType) { return true; }
    @Override public boolean checkSpawnObstruction(LevelReader levelReader) { return true; }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    protected float nextStep() {
        return this.moveDist + 2.0F; // наступний звук кроку через 2-ва блока
    }

    ///  Sounds  ///////////////////////////////////////////////////////////////////////////////////////////////////////
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;
    }
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.ZOMBIE_HURT;
    }
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
    }
    @Unique protected SoundEvent softwind$getStepSound() {
        return SoundEvents.ZOMBIE_STEP;
    }

    @Override
    public float getVoicePitch() { return (this.random.nextFloat() - this.random.nextFloat()) * 0.2F; }

    @Override // збільшує гучність усіх звуків гіганта на +2, таким чином збільшується радіус, на якому чутно гіганта
    protected float getSoundVolume() { return super.getSoundVolume() + 2.0F; }

    @Override
    protected void playStepSound(BlockPos blockPos, BlockState blockState) {
        this.playSound(this.softwind$getStepSound(), 2.0F, getVoicePitch());
    }
}
