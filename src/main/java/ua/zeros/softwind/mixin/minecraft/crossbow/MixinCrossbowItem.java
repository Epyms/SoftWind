package ua.zeros.softwind.mixin.minecraft.crossbow;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.entity.projectile.ThrownBlockProjectile;
import ua.zeros.softwind.tags.SwTags;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

import static net.minecraft.world.item.ProjectileWeaponItem.ARROW_OR_FIREWORK;

/// Стрільба смолоскипами з арбалету (можливо будь-якими блоками на яких є тег SwTags.TORCH_AMMO)
@Mixin(CrossbowItem.class)
public class MixinCrossbowItem {
    @Unique
    private static final Predicate<ItemStack> SW$$ARROW_OR_FIREWORK_OR_TORCH = ARROW_OR_FIREWORK.or((itemStack) -> itemStack.is(SwTags.TORCH_AMMO));

    @Unique
    private static final Map<Item, Integer> SW$TORCH_COLORS = new HashMap<>();
    static {
        SW$TORCH_COLORS.put(Items.REDSTONE_TORCH, 16580608);
        SW$TORCH_COLORS.put(Items.SOUL_TORCH, 8059903);
        SW$TORCH_COLORS.put(Items.TORCH, 16766976);
    }

    @Shadow
    private static AbstractArrow getArrow(Level p_40915_, LivingEntity p_40916_, ItemStack p_40917_, ItemStack p_40918_) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method = "shootProjectile", at = @At("HEAD"), cancellable = true)
    private static void shootProjectile(Level level, LivingEntity livingEntity, InteractionHand interactionHand, ItemStack crossbow, ItemStack ammo, float p_40900_, boolean p_40901_, float p_40902_, float p_40903_, float p_40904_, CallbackInfo ci) {
        if (!level.isClientSide) {
            boolean isFirework = ammo.is(Items.FIREWORK_ROCKET);
            boolean isTorchAmmo = ammo.is(SwTags.TORCH_AMMO);
            Projectile projectile;

            if (isFirework) {
                projectile = new FireworkRocketEntity(level, ammo, livingEntity, livingEntity.getX(), livingEntity.getEyeY() - (double)0.15F, livingEntity.getZ(), true);
            } else if (isTorchAmmo) {
                projectile = new ThrownBlockProjectile(level, livingEntity, ammo);
            } else {
                projectile = getArrow(level, livingEntity, crossbow, ammo);
                if (p_40901_ || p_40904_ != 0.0F) {
                    ((AbstractArrow)projectile).pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                }
            }

            if (livingEntity instanceof CrossbowAttackMob) {
                CrossbowAttackMob attackMob = (CrossbowAttackMob)livingEntity;
                attackMob.shootCrossbowProjectile(attackMob.getTarget(), crossbow, projectile, p_40904_);
            } else {
                Vec3 vec31 = livingEntity.getUpVector(1.0F);
                Quaternionf quaternionf = (new Quaternionf()).setAngleAxis(p_40904_ * ((float)Math.PI / 180F), vec31.x, vec31.y, vec31.z);
                Vec3 vec3 = livingEntity.getViewVector(1.0F);
                Vector3f vector3f = vec3.toVector3f().rotate(quaternionf);
                projectile.shoot(vector3f.x(), vector3f.y(), vector3f.z(), p_40902_, p_40903_);
            }

            crossbow.hurtAndBreak(isFirework || isTorchAmmo ? 3 : 1, livingEntity, (entity) -> {
                entity.broadcastBreakEvent(interactionHand);
            });
            level.addFreshEntity(projectile);
            level.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.CROSSBOW_SHOOT, SoundSource.PLAYERS, 1.0F, p_40900_);
        }

        ci.cancel();
    }

    @Inject(method = "addChargedProjectile", at = @At("TAIL"))
    private static void addChargedProjectile(ItemStack crossbow, ItemStack ammoStack, CallbackInfo ci) {
        CompoundTag compoundtag = crossbow.getTag();
        assert compoundtag != null;
        compoundtag.putBoolean("torch_ammo", ammoStack.is(SwTags.TORCH_AMMO));
        compoundtag.putInt("torch_color", SW$TORCH_COLORS.getOrDefault(ammoStack.getItem(), 16766976));

        // Отримання запакованих кольорів
//        System.out.println("смолоскип " + (255 << 16 | 143 << 8 | 0));
//        System.out.println("душ       " + (0 << 16 | 168 << 8 | 170));
//        System.out.println("редстоун  " + (253 << 16 | 0 << 8 | 0));
    }

    @Inject(method = "clearChargedProjectiles", at = @At("TAIL"))
    private static void clearChargedProjectiles(ItemStack crossbow, CallbackInfo ci) {
        CompoundTag compoundtag = crossbow.getTag();
        if (compoundtag != null) {
            compoundtag.putBoolean("torch_ammo", false);
            compoundtag.putInt("torch_color", -1);
        }
    }

    @Inject(method = "getSupportedHeldProjectiles", at = @At("HEAD"), cancellable = true)
    public void getSupportedHeldProjectiles(CallbackInfoReturnable<Predicate<ItemStack>> cir) {
        cir.setReturnValue(SW$$ARROW_OR_FIREWORK_OR_TORCH);
    }
}
