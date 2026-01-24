package ua.zeros.softwind.server.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.item.BackpackItem;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public record OpenBackpackPacket() {
    public static void encode(OpenBackpackPacket msg, FriendlyByteBuf buf) {
    }

    public static OpenBackpackPacket decode(FriendlyByteBuf buf) {
        return new OpenBackpackPacket();
    }

    public static void handle(OpenBackpackPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isServer()) {
                ServerPlayer serverPlayer = ctx.get().getSender();
                if (serverPlayer != null) BackpackItem.openMenu(serverPlayer);
            }
        });
        ctx.get().setPacketHandled(true);
    }

}
