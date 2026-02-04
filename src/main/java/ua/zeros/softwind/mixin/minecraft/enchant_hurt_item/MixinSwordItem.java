package ua.zeros.softwind.mixin.minecraft.enchant_hurt_item;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Додатково ламає інструмент на одну одиницю шкоди за кожен рівень зачарування Грабунок
@Mixin(SwordItem.class)
public class MixinSwordItem {
    @Inject(method = "hurtEnemy", at = @At("HEAD"), cancellable = true)
    public void hurtEnemy(ItemStack swordItemStack, LivingEntity livingEntity, LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
        int damage = 1 + EnchantmentHelper.getEnchantmentLevel(Enchantments.MOB_LOOTING, target);
        swordItemStack.hurtAndBreak(damage, target, (entity) -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        cir.setReturnValue(true);
    }
}
