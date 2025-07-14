package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.screen.DevScreen;
import ua.zeros.softwind.server.network.ModNetwork;

import java.util.function.Supplier;

@SuppressWarnings({"unused"})
public class WeatherLockPacket {

    private final boolean state;

    public WeatherLockPacket(){ this.state = false; }
    public WeatherLockPacket(boolean state){ this.state = state; }

    public static void encode(WeatherLockPacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.state);
    }

    public static WeatherLockPacket decode(FriendlyByteBuf buf) {
        return new WeatherLockPacket(buf.readBoolean());
    }

    public static void handle(WeatherLockPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) {
                DevScreen.WEATHER_CYCLE = msg.state;
            } else {
                ServerPlayer serverPlayer = ctx.get().getSender();
                if (serverPlayer == null) return;
                ServerLevel serverLevel = serverPlayer.serverLevel();
                boolean current = serverLevel.getGameRules().getRule(GameRules.RULE_WEATHER_CYCLE).get();
                serverLevel.getGameRules().getRule(GameRules.RULE_WEATHER_CYCLE).set(!current, serverLevel.getServer());

                ModNetwork.sendClientWeatherCycleStatePacket(serverPlayer, !current);
            }

        });
        ctx.get().setPacketHandled(true);
    }
}
