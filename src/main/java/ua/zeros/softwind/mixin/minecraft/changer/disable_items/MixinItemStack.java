package ua.zeros.softwind.mixin.minecraft.changer.disable_items;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.DisableItem;

import javax.annotation.Nullable;

// Створює пустий ItemStack для вимкнених предметів
@Mixin(ItemStack.class)
public abstract class MixinItemStack {

    @Shadow @Final @Mutable @Nullable private Item item;
    @Shadow @Final @Mutable @Nullable private net.minecraft.core.Holder.Reference<Item> delegate;

    @Shadow public abstract Item getItem();

    @Inject(method = "<init>(Lnet/minecraft/world/level/ItemLike;ILnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    public void ItemStack(ItemLike itemLike, int p_41605_, CompoundTag p_41606_, CallbackInfo ci) {
        if (DisableItem.getInstance().isDisabled(this.getItem())) {
            this.item = null;
            this.delegate = null;
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    private void ItemStack(CompoundTag p_41608_, CallbackInfo ci) {
        if (DisableItem.getInstance().isDisabled(this.getItem())) {
            this.item = null;
            this.delegate = null;
        }
    }

    @Inject(method = "isEmpty", at = @At("HEAD"), cancellable = true)
    public void isEmpty(CallbackInfoReturnable<Boolean> cir) {
        if (this.item == null) cir.setReturnValue(true);
    }
}
