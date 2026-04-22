package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.tags.SwTags;

// Можливість ремонтувати елітри предметами з теґом ELYTRA_REPAIRABLE
@Mixin(ElytraItem.class)
public class MixinElytraItem {
    @Inject(method = "isValidRepairItem", at = @At("HEAD"), cancellable = true)
    public void isValidRepairItem(ItemStack p_41134_, ItemStack p_41135_, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(p_41135_.is(SwTags.ELYTRA_REPAIRABLE));
    }
}
