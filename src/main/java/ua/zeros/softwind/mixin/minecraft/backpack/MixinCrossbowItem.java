package ua.zeros.softwind.mixin.minecraft.backpack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;

@Mixin(CrossbowItem.class)
public class MixinCrossbowItem {
    @Inject(method = "loadProjectile", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;split(I)Lnet/minecraft/world/item/ItemStack;", shift = At.Shift.AFTER))
    private static void loadProjectile(LivingEntity livingEntity, ItemStack crossBowStack, ItemStack arrowItemStack, boolean p_40866_, boolean p_40867_, CallbackInfoReturnable<Boolean> cir) {
        if (livingEntity instanceof IPlayerBackpackInventory iPlayerBackpackInventory) {
            iPlayerBackpackInventory.sw$onChangeItem(arrowItemStack);
        }
    }
}
