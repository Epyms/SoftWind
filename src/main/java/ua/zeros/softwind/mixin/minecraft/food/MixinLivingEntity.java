package ua.zeros.softwind.mixin.minecraft.food;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Зміни для миттєвого споживання їжі, без анімації
@Mixin(LivingEntity.class)
public class MixinLivingEntity {

    @Shadow protected int useItemRemaining;

    @Inject(method = "updateUsingItem", at = @At("HEAD"), cancellable = true)
    protected void updateUsingItem(ItemStack itemStack, CallbackInfo ci) {
        if (itemStack.isEdible()) {
            this.useItemRemaining = 0;
            this.completeUsingItem();
            ci.cancel();
        }
    }

    @Shadow protected void completeUsingItem() {}
}
