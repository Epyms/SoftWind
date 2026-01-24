package ua.zeros.softwind.mixin.minecraft.blood_moon;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.SWBloodMoon;

@Mixin(PlayerList.class)
public class MixinPlayerList {
    @Inject(method = "sendLevelInfo", at = @At("RETURN"))
    public void sendLevelInfo(ServerPlayer serverPlayer, ServerLevel serverLevel, CallbackInfo ci) {
        if (serverLevel instanceof SWBloodMoon swBloodMoon && swBloodMoon.softwind$isBloodMoon()) {
            swBloodMoon.softwind$getBloodMoonData().sendLevelInfo(serverPlayer);
        }
    }
}
