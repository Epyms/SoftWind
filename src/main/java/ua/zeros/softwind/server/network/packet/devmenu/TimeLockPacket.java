package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

@SuppressWarnings({"InstantiationOfUtilityClass", "unused"})
public class TimeLockPacket {

    public TimeLockPacket(){}

    public static void encode(TimeLockPacket msg, FriendlyByteBuf buf) {
    }

    public static TimeLockPacket decode(FriendlyByteBuf buf) {
        return new TimeLockPacket();
    }

    public static void handle(TimeLockPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) return;

            ServerPlayer serverPlayer = ctx.get().getSender();
            if (serverPlayer == null) return;
            ServerLevel serverLevel = serverPlayer.serverLevel();
            boolean current = serverLevel.getGameRules().getRule(GameRules.RULE_DAYLIGHT).get();
            serverLevel.getGameRules().getRule(GameRules.RULE_DAYLIGHT).set(!current, serverLevel.getServer());
        });
        ctx.get().setPacketHandled(true);
    }
}
