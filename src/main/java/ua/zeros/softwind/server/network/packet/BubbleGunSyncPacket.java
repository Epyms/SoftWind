package ua.zeros.softwind.server.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.ClientHooks;
import ua.zeros.softwind.item.BubblesGunItem;
import ua.zeros.softwind.item.ModItems;

import java.util.function.Supplier;

public record BubbleGunSyncPacket(boolean mainHand, int fuel) {
    public static void encode(BubbleGunSyncPacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.mainHand);
        buf.writeInt(msg.fuel);
    }

    public static BubbleGunSyncPacket decode(FriendlyByteBuf buf) {
        return new BubbleGunSyncPacket(buf.readBoolean(), buf.readInt());
    }

    public static void handle(BubbleGunSyncPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isServer()) return;
            Player player = ClientHooks.getLocalPlayer();
            if (player == null) return;

            ItemStack bubbleGun = player.getItemInHand(msg.mainHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
            if (!bubbleGun.is(ModItems.BUBBLE_GUN.get())) return;
            BubblesGunItem.getCapability(bubbleGun).setFuel(msg.fuel);
        });
        ctx.get().setPacketHandled(true);
    }
}
