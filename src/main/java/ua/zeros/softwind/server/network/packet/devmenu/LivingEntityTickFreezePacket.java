package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.server.ServerData;

import java.util.function.Supplier;

public class LivingEntityTickFreezePacket {

    private final boolean enable;

    public LivingEntityTickFreezePacket(boolean enable){
        this.enable = enable;
    }

    public static void encode(LivingEntityTickFreezePacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.enable);
    }

    public static LivingEntityTickFreezePacket decode(FriendlyByteBuf buf) {
        boolean enable = buf.readBoolean();
        return new LivingEntityTickFreezePacket(enable);
    }

    public static void handle(LivingEntityTickFreezePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isServer()) {
                ServerPlayer serverPlayer = ctx.get().getSender();
                if (serverPlayer != null && serverPlayer.hasPermissions(2) && ServerData.getInstance() != null)
                    ServerData.getInstance().setFreezeLivingEntityTick(msg.enable);
            }
        });
        ctx.get().setPacketHandled(true);
    }

}
