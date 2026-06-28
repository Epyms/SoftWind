package ua.zeros.softwind.server.network.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.interfaces.IStarRender;

import java.util.function.Supplier;

public record WorldSeedPacked(long seed) {
    public static void encode(WorldSeedPacked msg, FriendlyByteBuf buf) {
        buf.writeLong(msg.seed);
    }

    public static WorldSeedPacked decode(FriendlyByteBuf buf) {
        return new WorldSeedPacked(buf.readLong());
    }

    public static void handle(WorldSeedPacked msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isServer()) return;

            if (Minecraft.getInstance().levelRenderer instanceof IStarRender iStarRender) {
                iStarRender.sw$setStarSeed(msg.seed);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
