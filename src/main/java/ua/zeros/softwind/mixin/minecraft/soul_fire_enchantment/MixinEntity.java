package ua.zeros.softwind.mixin.minecraft.soul_fire_enchantment;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.ISoulFireEntity;

@Mixin(Entity.class)
public abstract class MixinEntity implements ISoulFireEntity {

    @Unique private static final EntityDataAccessor<Boolean> DATA_ON_SOUL_FIRE = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.BOOLEAN);
    @Unique private int sw$remainingSoulFireTicks = -this.getFireImmuneTicks();

    @Unique
    public void sw$setSecondsOnSoulFire(int ticks) {
        int i = ticks * 20;
        if ((Object)this instanceof LivingEntity) {
            i = ProtectionEnchantment.getFireAfterDampener((LivingEntity)(Object)this, i);
        }

        if (this.sw$remainingSoulFireTicks < i) {
            this.sw$setRemainingSoulFireTicks(i);
        }
    }

    @Unique public void sw$setSyncDataOnSoulFire(boolean onFire) { this.getEntityData().set(DATA_ON_SOUL_FIRE, onFire); }
    @Unique public void sw$setRemainingSoulFireTicks(int ticks) {
        this.sw$remainingSoulFireTicks = ticks;
        if (this.sw$remainingSoulFireTicks > 0 && this.remainingFireTicks > 0) {
            this.setRemainingFireTicks(0);
            this.setSharedFlagOnFire(false);
        }
    }
    @Unique public int sw$getRemainingSoulFireTicks() { return this.sw$remainingSoulFireTicks; }
    @Unique public void sw$clearSoulFire() { this.sw$setRemainingSoulFireTicks(0); }
    @Unique public boolean sw$displaySoulFireAnimation() { return this.sw$isOnSoulFire() && !this.isSpectator(); }
    @Unique public boolean sw$isOnSoulFire() {
        boolean flag = this.level() != null && this.level().isClientSide;
        return !this.fireImmune() && (this.sw$remainingSoulFireTicks > 0 || flag && this.getEntityData().get(DATA_ON_SOUL_FIRE));
    }

    ///  Shadows  //////////////////////////////////////////////////////////////////////////////////////////////////////
    @Shadow public abstract Level level();
    @Shadow public abstract boolean fireImmune();
    @Shadow protected abstract int getFireImmuneTicks();
    @Shadow public abstract SynchedEntityData getEntityData();
    @Shadow public abstract int getTicksFrozen();
    @Shadow public abstract void setTicksFrozen(int p_146918_);
    @Shadow private BlockPos blockPosition;
    @Shadow public abstract DamageSources damageSources();
    @Shadow public abstract boolean hurt(DamageSource p_19946_, float p_19947_);
    @Shadow public abstract boolean isInLava();
    @Shadow public abstract boolean isSpectator();
    @Shadow private int remainingFireTicks;
    @Shadow public abstract void setRemainingFireTicks(int p_20269_);

    @Shadow
    public abstract void setSharedFlagOnFire(boolean p_146869_);

    @Inject(method = "<init>", at = @At("RETURN"))
    public void Entity(EntityType<?> entityType, Level level, CallbackInfo ci) {
        this.getEntityData().define(DATA_ON_SOUL_FIRE, false);
    }

    @Inject(method = "setRemainingFireTicks", at = @At("HEAD"), cancellable = true)
    public void setRemainingFireTicks(int ticks, CallbackInfo ci) {
        if (ticks > 0 && this.sw$getRemainingSoulFireTicks() > 0) ci.cancel();
    }

    @Inject(method = "baseTick", at = @At("TAIL"))
    public void baseTick(CallbackInfo ci) {
        if (this.level().isClientSide) {
            this.sw$clearSoulFire();
        } else if (this.sw$remainingSoulFireTicks > 0) {
            if (this.fireImmune()) {
                this.sw$setRemainingSoulFireTicks(this.sw$remainingSoulFireTicks - 4);
                if (this.sw$remainingSoulFireTicks < 0) {
                    this.sw$clearSoulFire();
                }
            } else {
                if (this.sw$remainingSoulFireTicks % 20 == 0 && !this.isInLava()) {
                    this.hurt(this.damageSources().onFire(), 1.0F);
                }

                this.sw$setRemainingSoulFireTicks(this.sw$remainingSoulFireTicks - 1);
            }

            if (this.getTicksFrozen() > 0) {
                this.setTicksFrozen(0);
                this.level().levelEvent(null, 1009, this.blockPosition, 1);
            }
        }

        if (!this.level().isClientSide) {
            this.sw$setSyncDataOnSoulFire(this.sw$remainingSoulFireTicks > 0);
        }
    }

    @ModifyReturnValue(method = "displayFireAnimation", at = @At("RETURN"))
    public boolean displayFireAnimationModified(boolean original) {
        return original && !this.sw$displaySoulFireAnimation();
    }

    @ModifyReturnValue(method = "isOnFire", at = @At("RETURN"))
    public boolean isOnFireModified(boolean original) {
        return original || this.sw$isOnSoulFire();
    }

    @Inject(method = "saveWithoutId", at = @At("RETURN"))
    public void saveWithoutId(CompoundTag compoundTag, CallbackInfoReturnable<CompoundTag> cir) {
        compoundTag.putShort("SoulFire", (short)this.sw$remainingSoulFireTicks);
    }

    @Inject(method = "load", at = @At("RETURN"))
    public void load(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("SoulFire")) this.sw$remainingSoulFireTicks = compoundTag.getShort("SoulFire");
    }
}
