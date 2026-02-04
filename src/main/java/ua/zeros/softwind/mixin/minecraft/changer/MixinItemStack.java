package ua.zeros.softwind.mixin.minecraft.changer;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.changer.DisabledEnchantments;

// Скасовує накладання зачарування на предмет
@Mixin(ItemStack.class)
public class MixinItemStack {
    @Inject(method = "enchant", at = @At("HEAD"), cancellable = true)
    public void enchant(Enchantment enchantment, int enchantLevel, CallbackInfo ci) {
        if (DisabledEnchantments.isDisabled(enchantment)) ci.cancel();
    }
}
