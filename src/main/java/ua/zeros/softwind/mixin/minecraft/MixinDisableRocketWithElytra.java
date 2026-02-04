package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Скасовує використання феєрверків з елітрами для прискорення
@Mixin(FireworkRocketItem.class)
public class MixinDisableRocketWithElytra {
    // прискорення відбувається завдяки прикріпленням ентіті ракети феєрверка до гравця
    @Inject(method = "use", at = @At(value = "HEAD"), cancellable = true)
    public void use(Level level, Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        cir.setReturnValue(InteractionResultHolder.pass(player.getItemInHand(interactionHand)));
    }
}
