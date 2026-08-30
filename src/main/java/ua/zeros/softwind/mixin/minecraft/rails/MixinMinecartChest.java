package ua.zeros.softwind.mixin.minecraft.rails;

import net.minecraft.world.entity.vehicle.MinecartChest;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Змінює офсет по Y для скрині у вагонетці
@Mixin(MinecartChest.class)
public class MixinMinecartChest {
    @Inject(method = "getDefaultDisplayOffset", at =  @At("HEAD"), cancellable = true)
    public void getDefaultDisplayOffset(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(6);
    }
}
