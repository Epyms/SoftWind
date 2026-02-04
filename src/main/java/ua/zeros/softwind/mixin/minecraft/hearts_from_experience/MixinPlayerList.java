package ua.zeros.softwind.mixin.minecraft.hearts_from_experience;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.utils.PlayerHealthUtil;

@Mixin(PlayerList.class)
public class MixinPlayerList {
    @Redirect(method = "respawn", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;setHealth(F)V"))
    public void respawn(ServerPlayer serverPlayer, float health) {
        if (!PlayerHealthUtil.calculateAndSetPlayerMaxHealth(serverPlayer, true)) {
            serverPlayer.setHealth(health);
        }
    }
}
