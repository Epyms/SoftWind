package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.screen.DevScreen;
import ua.zeros.softwind.server.network.ModNetwork;

import java.util.function.Supplier;

public class WeatherCycleStatePacket {

    private final boolean state;

    public WeatherCycleStatePacket() { this.state = false; }

    public WeatherCycleStatePacket(boolean state) { this.state = state; }

    public static void encode(WeatherCycleStatePacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.state);
    }

    public static WeatherCycleStatePacket decode(FriendlyByteBuf buf) {
        return new WeatherCycleStatePacket(buf.readBoolean());
    }

    public static void handle(WeatherCycleStatePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) {
                DevScreen.WEATHER_CYCLE = msg.state;
                Screen screen = Minecraft.getInstance().screen;
                if (screen instanceof DevScreen devScreen) {
                    devScreen.updateWeatherLockButton(msg.state);
                }
            } else {
                ServerPlayer serverPlayer = ctx.get().getSender();
                if (serverPlayer == null) return;
                ServerLevel serverLevel = serverPlayer.serverLevel();
                boolean current = serverLevel.getGameRules().getRule(GameRules.RULE_WEATHER_CYCLE).get();
                ModNetwork.sendClientWeatherCycleStatePacket(serverPlayer, current);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
