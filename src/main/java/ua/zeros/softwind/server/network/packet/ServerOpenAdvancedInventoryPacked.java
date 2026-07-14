package ua.zeros.softwind.server.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.integrations.screen.AdvancedInventoryMenu;

import java.util.function.Supplier;

public record ServerOpenAdvancedInventoryPacked(int windowId) {

    public static void encode(ServerOpenAdvancedInventoryPacked msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.windowId());
    }

    public static ServerOpenAdvancedInventoryPacked decode(FriendlyByteBuf buf) {
        return new ServerOpenAdvancedInventoryPacked(buf.readInt());
    }

    public static void handle(ServerOpenAdvancedInventoryPacked msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isServer()) {
                ServerPlayer player = ctx.get().getSender();
                if (player == null) {
                    System.out.println("[ServerOpenAdvancedInventoryPacked] Помилка відкриття AdvancedInventory");
                    return;
                }

                AdvancedInventoryMenu menu = new AdvancedInventoryMenu(
                        player.getInventory(),
                        msg.windowId(),
                        true,
                        player
                );

                player.containerMenu = menu;
                player.initMenu(menu);
            }
        });
        ctx.get().setPacketHandled(true);
    }

}
