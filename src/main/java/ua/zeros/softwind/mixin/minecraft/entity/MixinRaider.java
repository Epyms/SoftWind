package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Видаляє накладання ефекту погана прикмета після вбивства розбійника зі стягом на голові
@Mixin(Raider.class)
public class MixinRaider {
    @Redirect(method = "die", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;matches(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z"))
    public boolean die(ItemStack itemStack, ItemStack itemStack1) {
        return false;
    }
}
