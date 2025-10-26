package ua.zeros.softwind.mixin.minecraft.entity.goal;

import net.minecraft.world.entity.monster.EnderMan;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.IEnderMan;

// Невелечка зміна в goal, якщо є ентіті в руках, то блок не брати
@Mixin(targets = "net.minecraft.world.entity.monster.EnderMan$EndermanTakeBlockGoal")
public class MixinEndermanTakeBlockGoal {
    @Shadow @Final private EnderMan enderman;

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
    public void canUse(CallbackInfoReturnable<Boolean> cir) {
        if (this.enderman instanceof IEnderMan iEnderMan) {
            if (iEnderMan.softwind$getCarriedEntity().isPresent()) cir.setReturnValue(false);
        }
    }
}
