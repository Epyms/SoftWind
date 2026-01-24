package ua.zeros.softwind.mixin.minecraft.backpack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;

// додає виклик оновлення контейнера наплічника, щоб зберегти інвентар наплічника при зміні кількості стріл
@Mixin(BowItem.class)
public class MixinBowItem {
    @Inject(method = "releaseUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V", shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILSOFT)
    public void releaseUsing(ItemStack bowItemStack, Level level, LivingEntity livingEntity, int p_40670_, CallbackInfo ci, Player player, boolean flag, ItemStack arrowItemStack, int i, float f, boolean flag1) {
        if (livingEntity instanceof IPlayerBackpackInventory iPlayerBackpackInventory) {
            iPlayerBackpackInventory.sw$onChangeItem(arrowItemStack);
        }
    }
}
