package ua.zeros.softwind.mixin.minecraft.combat;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.ShieldBlockEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.ISwordShield;

// Вимикає блокування шкоди від вибухів
@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity extends Entity {
    public MixinLivingEntity(EntityType<?> entityType, Level level) {super(entityType, level);}

    @Inject(method = "isDamageSourceBlocked", at = @At("HEAD"), cancellable = true)
    public void isDamageSourceBlocked(DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
        if (damageSource.is(DamageTypeTags.IS_EXPLOSION)) cir.setReturnValue(false);
    }
    // Змінює звук блокування щита на звичайний звук шкоди
    @Redirect(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;broadcastEntityEvent(Lnet/minecraft/world/entity/Entity;B)V"))
    public void changeSound(Level instance, Entity entity, byte eventByte, DamageSource damageSource) {
        this.level().broadcastDamageEvent(this, damageSource);
    }

    // Повертає заблоковану шкоду
    @Redirect(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/event/entity/living/ShieldBlockEvent;getBlockedDamage()F"))
    public float changeBlockedDamage(ShieldBlockEvent instance, DamageSource damageSource, float damage) {
        LivingEntity livingEntity = instance.getEntity();
        ItemStack usedItem = livingEntity.getUseItem();

        if (usedItem.getItem() instanceof ISwordShield iSwordShield) {
            return iSwordShield.softwind$getBlockedDamage(damage);
        } else {
            return instance.getBlockedDamage();
        }
    }
}
