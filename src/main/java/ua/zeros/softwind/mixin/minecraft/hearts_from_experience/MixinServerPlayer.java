package ua.zeros.softwind.mixin.minecraft.hearts_from_experience;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.utils.PlayerHealthUtil;

@Mixin(ServerPlayer.class)
public class MixinServerPlayer {

    // додає рівні досвіту командами
    @Inject(method = "setExperienceLevels", at = @At("TAIL"))
    public void setExperienceLevels(int levels, CallbackInfo ci) {
        PlayerHealthUtil.calculateAndSetPlayerMaxHealth((ServerPlayer)(Object)this, true);
    }

    // додає рівні досвіту звичайним підбиранням сфер досвіду або витрачанням в зачарування і подібному
    @Inject(method = "giveExperienceLevels", at = @At("TAIL"))
    public void giveExperienceLevels(int levels, CallbackInfo ci) {
        PlayerHealthUtil.calculateAndSetPlayerMaxHealth((ServerPlayer)(Object)this, false);
    }
}
