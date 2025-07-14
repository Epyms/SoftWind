package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class TimeSetPacket {

    private final int time;

    public TimeSetPacket(int time){
        this.time = time;
    }

    public static void encode(TimeSetPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.time);
    }

    public static TimeSetPacket decode(FriendlyByteBuf buf) {
        int time = buf.readInt();
        return new TimeSetPacket(time);
    }

    public static void handle(TimeSetPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) return;

            ServerPlayer serverPlayer = ctx.get().getSender();
            if (serverPlayer == null) return;
            ServerLevel serverLevel = serverPlayer.serverLevel();
            serverLevel.setDayTime(msg.time);
        });
        ctx.get().setPacketHandled(true);
    }
}
