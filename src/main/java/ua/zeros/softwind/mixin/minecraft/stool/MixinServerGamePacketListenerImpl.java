package ua.zeros.softwind.mixin.minecraft.stool;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.interfaces.ISitting;

// Прибирає warn "SomePlayer moved wrongly!" додавши додаткову перевірку чи сидить гравець на пуфіку
@Mixin(ServerGamePacketListenerImpl.class)
public class MixinServerGamePacketListenerImpl {

    @Shadow
    public ServerPlayer player;

    @Redirect(method = "handleMovePlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayerGameMode;isCreative()Z"))
    public boolean handleMovePlayer(ServerPlayerGameMode instance) {
        return instance.isCreative() || (this.player instanceof ISitting iSitting && iSitting.softwind$isSitting());
    }
}
