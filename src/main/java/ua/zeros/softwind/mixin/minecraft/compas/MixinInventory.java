package ua.zeros.softwind.mixin.minecraft.compas;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Скасовує дроп компаса відродження після смерті
@Mixin(Inventory.class)
public class MixinInventory {
    @Redirect(method = "dropAll", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"))
    public boolean saveCompass(ItemStack itemStack) {
        return itemStack.is(Items.RECOVERY_COMPASS) || itemStack.isEmpty();
    }
}
