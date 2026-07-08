package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.entity.ai.ZombieNearestAttackableTargetGoal;
import ua.zeros.softwind.interfaces.SWBloodMoon;
import ua.zeros.softwind.item.DoorItem;

import javax.annotation.ParametersAreNonnullByDefault;

// Збільшено ймовірність для зомбі, щоб вибивати двері в легкій й нормальній складності, завжди вибивати двері в складній складності й вище
// Змінює поведінку ламання дверей, а саме час ламання дверей та додає додаткову перевірку на існування дверей, щоб моби не ламали двері які вже не існують
@ParametersAreNonnullByDefault
@Mixin(Zombie.class)
public abstract class MixinZombie extends Monster {
    protected MixinZombie(EntityType<? extends Monster> entityType, Level level) { super(entityType, level); }

    @Shadow protected abstract boolean supportsBreakDoorGoal();
    @Shadow public abstract boolean canBreakDoors();

    @Inject(method = "addBehaviourGoals", at = @At("HEAD"), cancellable = true)
    protected void addBehaviourGoals(CallbackInfo ci) {
        this.goalSelector.addGoal(2, new ZombieAttackGoal((Zombie) (Object)this, 1.0D, false));
        this.goalSelector.addGoal(6, new MoveThroughVillageGoal(this, 1.0D, true, 4, this::canBreakDoors));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers(ZombifiedPiglin.class));
//        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new ZombieNearestAttackableTargetGoal<>(this, Player.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Turtle.class, 10, true, false, Turtle.BABY_ON_LAND_SELECTOR));
        ci.cancel();
    }


    @Redirect(method = "finalizeSpawn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Zombie;setCanBreakDoors(Z)V"))
    public void canBreakDoor(Zombie instance, boolean canBreakDoor, ServerLevelAccessor serverLevelAccessor, DifficultyInstance difficultyInstance) {
        instance.setCanBreakDoors(this.supportsBreakDoorGoal() && serverLevelAccessor.getRandom().nextFloat() < (difficultyInstance.getSpecialMultiplier() > 0 ? 1.0F : 0.2F));
    }

    // Зомбі завжди можуть підбирати предмети якщо можуть ламати двері
    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    public void finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance difficultyInstance, MobSpawnType mobSpawnType, SpawnGroupData spawnGroupData, CompoundTag compoundTag, CallbackInfoReturnable<SpawnGroupData> cir) {
        Zombie zombie = ((Zombie)(Object)this);
        zombie.setCanPickUpLoot(zombie.canBreakDoors());

        if (!this.level().isClientSide() && this.level().getDifficulty().equals(Difficulty.HARD) && this.level() instanceof SWBloodMoon iBloodMoon && iBloodMoon.softwind$isBloodMoon()) {
            if (this.getItemInHand(InteractionHand.MAIN_HAND).isEmpty() && this.random.nextInt(30) == 0) {
                this.setItemInHand(InteractionHand.MAIN_HAND, Items.IRON_DOOR.getDefaultInstance());
            }
        }
    }

    @SuppressWarnings("ConstantValue")
    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        if ( !((Object)this instanceof ZombieVillager) && this.isBaby()) this.remove(RemovalReason.DISCARDED);
    }

//    public boolean canHoldItem(ItemStack p_34332_) {
//        return p_34332_.is(Items.EGG) && this.isBaby() && this.isPassenger() ? false : super.canHoldItem(p_34332_);
//    }
//
//    public boolean wantsToPickUp(ItemStack p_182400_) {
//        return p_182400_.is(Items.GLOW_INK_SAC) ? false : super.wantsToPickUp(p_182400_);
//    }


//    @Override
//    public boolean isDamageSourceBlocked(DamageSource damageSource) {
//        return super.isDamageSourceBlocked(damageSource);
//    }


//    @Override
//    public boolean doHurtTarget(Entity p_21372_) {
//        return super.doHurtTarget(p_21372_);
//    }

    ///  Блокування дверима  ///////////////////////////////////////////////////////////////////////////////////////////
    // Розрахунок блокування шкоди дверима
    @Unique
    public boolean softwind$isDamageSourceBlockedByDoor(DamageSource damageSource) {
        Entity entity = damageSource.getDirectEntity();
        boolean flag = false;
        if (entity instanceof AbstractArrow abstractarrow) {
            if (abstractarrow.getPierceLevel() > 0) {
                flag = true;
            }
        }

        if (!damageSource.is(DamageTypeTags.BYPASSES_SHIELD) && this.softwind$isBlocking() && !flag) {
            Vec3 vec32 = damageSource.getSourcePosition();
            if (vec32 != null) {
//                Vec3 vec3 = this.calculateViewVector(this.getXRot(), this.getYRot()); // Отримання вектора на основі повороту тіла моба замість його погляду
                Vec3 vec3 = this.calculateViewVector(0, this.getVisualRotationYInDegrees()); // Отримання вектора на основі повороту тіла моба замість його погляду
                Vec3 vec31 = vec32.vectorTo(this.position()).normalize();
                vec31 = new Vec3(vec31.x, 0.0D, vec31.z);
                return vec31.dot(vec3) < -0.70D;
            }
        }

        return false;
    }

    // Чи блокує моб дверима в поточний час
    @Unique
    public boolean softwind$isBlocking() {
        return this.getMainHandItem().getItem() instanceof DoorItem;
    }

    @Override
    public boolean hurt(DamageSource damageSource, float damage) {
        if (this.softwind$isDamageSourceBlockedByDoor(damageSource) && this.getMainHandItem().getItem() instanceof DoorItem doorItem) {
            if (damageSource.is(DamageTypeTags.IS_PROJECTILE) || damageSource.is(DamageTypeTags.IS_EXPLOSION)) {
                damage = 0.0F;
            } else {
                damage = doorItem.getFinalDamageWithProtection(damage);
            }

            this.level().playSound(null, this.getOnPos(), doorItem.getSoundEvent(), this.getSoundSource(), 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
            if (damage <= 0) return false;
        }

        return super.hurt(damageSource, damage);
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override @SuppressWarnings("RedundantIfStatement")
    protected boolean canReplaceCurrentItem(ItemStack newItemStack, ItemStack equipedItemStack) {
        if (equipedItemStack.isEmpty()) {
            return true;
        } else if (newItemStack.getItem() instanceof DoorItem newDoorItem) {
            if (equipedItemStack.getItem() instanceof DoorItem equipedDoorItem) {
                return newDoorItem.getDamage() > equipedDoorItem.getDamage() || (newDoorItem.getDamage() == equipedDoorItem.getDamage() && newDoorItem.getProtection() > equipedDoorItem.getProtection());
            }
            if (equipedItemStack.getItem() instanceof SwordItem swordItem) {
                return swordItem.getDamage() <= newDoorItem.getDamage();
            }
            return true;
        }

        // Щит із дверей ніколи не замінюватиметься на інший інструмент чи меч якщо шкода менша ніж у двічі за шкоду від дверей
        if (equipedItemStack.getItem() instanceof DoorItem doorItem) {
            if (newItemStack.getItem() instanceof SwordItem swordItem && swordItem.getDamage() > doorItem.getDamage() * 2) return true;
            if (newItemStack.getItem() instanceof DiggerItem diggerItem && diggerItem.getAttackDamage() > doorItem.getDamage() * 2) return true;
            return false;
        }

        return super.canReplaceCurrentItem(newItemStack, equipedItemStack);
    }
}
