package ua.zeros.softwind.mixin.minecraft.soul_fire_enchantment;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.enchantments.ModEnchantments;
import ua.zeros.softwind.interfaces.ISoulFireEntity;

@Mixin(Player.class)
public class MixinPlayer {
    @Redirect(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getFireAspect(Lnet/minecraft/world/entity/LivingEntity;)I"))
    public int attack(LivingEntity livingEntity, Entity entity) {
        boolean flag = false;

        if (entity instanceof ISoulFireEntity iSoulFire && entity instanceof LivingEntity) {
            int j = EnchantmentHelper.getEnchantmentLevel(ModEnchantments.SOUL_FIRE.get(), livingEntity);
            if (j > 0 && !iSoulFire.sw$isOnSoulFire()) {
                iSoulFire.sw$setSecondsOnSoulFire(j * 4);
                flag = true;
            }
        }

        return flag ? 0 : EnchantmentHelper.getFireAspect(livingEntity);
    }
}
