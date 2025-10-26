package ua.zeros.softwind.server.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.render.DebugOverlayRenderer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record MobActiveGoalsDebugPacket(List<String> goalsName) {
    public static void encode(MobActiveGoalsDebugPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.goalsName.size());
        msg.goalsName.forEach(buf::writeUtf);
    }

    public static MobActiveGoalsDebugPacket decode(FriendlyByteBuf buf) {
        int size = buf.readInt();
        List<String> goals = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            goals.add(buf.readUtf());
        }
        return new MobActiveGoalsDebugPacket(goals);
    }

    public static void handle(MobActiveGoalsDebugPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) {
                DebugOverlayRenderer.setMobActiveGoals(msg.goalsName());
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
