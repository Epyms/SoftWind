package ua.zeros.softwind.mixin.minecraft.potion;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// Заміняє крафт зілля повільного падіння
@Mixin(PotionBrewing.class)
public class MixinPotionBrewing {
    @Shadow
    private static void addMix(Potion p_43514_, Item p_43515_, Potion p_43516_) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method = "addMix", at = @At("HEAD"), cancellable = true)
    private static void change(Potion from, Item ingredient, Potion to, CallbackInfo ci) {
        if (Items.PHANTOM_MEMBRANE.equals(ingredient)) {
            addMix(Potions.AWKWARD, Items.FEATHER, Potions.SLOW_FALLING);
            ci.cancel();
        }
    }
}
