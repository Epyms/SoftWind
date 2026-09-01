package ua.zeros.softwind.mixin.minecraft.food;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// Зміни для миттєвого споживання їжі, без анімації
@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
    @Shadow protected int useItemRemaining;
    @Shadow public abstract ItemStack getItemInHand(InteractionHand interactionHand);
    @Shadow protected void completeUsingItem() {}

    @Inject(method = "updateUsingItem", at = @At("HEAD"), cancellable = true)
    protected void updateUsingItem(ItemStack itemStack, CallbackInfo ci) {
        if (itemStack.isEdible()) {
            // Додає невелику затримку при безперервно затиснутій кнопці використання предмета, якщо затримка більша за 4 тіка, то перевизначаємо її
            if (this.useItemRemaining == 0) this.useItemRemaining = 4; // скидування при наступних
            if (this.useItemRemaining > 4) this.useItemRemaining = 0; // якщо це перше вживання їжі
            if (--this.useItemRemaining <= 0) this.completeUsingItem();
            ci.cancel();
        }
    }
}
