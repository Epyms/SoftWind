package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.StringRepresentable;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class WeatherSetPacket {

    private final Weather weather;

    public WeatherSetPacket(Weather weather){
        this.weather = weather;
    }

    public static void encode(WeatherSetPacket msg, FriendlyByteBuf buf) {
        buf.writeEnum(msg.weather);
    }

    public static WeatherSetPacket decode(FriendlyByteBuf buf) {
        return new WeatherSetPacket(buf.readEnum(Weather.class));
    }

    public static void handle(WeatherSetPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) return;

            ServerPlayer serverPlayer = ctx.get().getSender();
            if (serverPlayer == null) return;
            ServerLevel serverLevel = serverPlayer.serverLevel();

            switch (msg.weather) {
                case CLEAR: // clear
                    serverLevel.setWeatherParameters(-1, 0, false, false);
                    break;
                case RAIN: // rain
                    serverLevel.setWeatherParameters(-1, 0, true, false);
                    break;
                case THUNDER: // thunder
                    serverLevel.setWeatherParameters(-1, 0, true, true);
                    break;
            }
        });
        ctx.get().setPacketHandled(true);
    }

    public enum Weather implements StringRepresentable {

        CLEAR("clear"),
        RAIN("rain"),
        THUNDER("thunder");

        private final String name;

        Weather(String name) {
            this.name = name;
        }

        @Override
        public @NotNull String getSerializedName() {
            return this.name;
        }

        public String toString() {
            return this.name;
        }
    }
}
