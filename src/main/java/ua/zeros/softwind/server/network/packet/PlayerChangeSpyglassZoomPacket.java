package ua.zeros.softwind.server.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record PlayerChangeSpyglassZoomPacket() {
    public static void encode(PlayerChangeSpyglassZoomPacket msg, FriendlyByteBuf buf) {}

    public static PlayerChangeSpyglassZoomPacket decode(FriendlyByteBuf buf) {
        return new PlayerChangeSpyglassZoomPacket();
    }

    public static void handle(PlayerChangeSpyglassZoomPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isServer()) {
                ServerPlayer serverPlayer = ctx.get().getSender();
                // програє звук зуму для усіх крім гравця
                if (serverPlayer != null) serverPlayer.playSound(SoundEvents.SPYGLASS_USE, 0.6F, 1.0F);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
