package ua.zeros.softwind.integrations;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;
import ua.zeros.softwind.integrations.screen.AdvancedInventoryMenu;
import ua.zeros.softwind.integrations.screen.AdvancedInventoryScreen;
import ua.zeros.softwind.server.network.ModNetwork;

public class AetherClient {
    public static void openAdvancedInventory(Minecraft minecraft, Player player) {
        if (minecraft.level != null && !minecraft.level.isClientSide()) return;

        // наступний id контейнера
        int nextWindowId = player.containerMenu.containerId + 1;
        if (nextWindowId < 1 || nextWindowId > 100) nextWindowId = 1;

        // створення контейнера та вікна
        AdvancedInventoryMenu clientMenu = new AdvancedInventoryMenu(player.getInventory(), nextWindowId, true, player);
        Screen screen = new AdvancedInventoryScreen(clientMenu, player);
        minecraft.setScreen(screen);

        // прив'язка контейнера
        player.containerMenu = clientMenu;

        // пакет про відкриття на сервер, для створення нового AdvancedInventoryMenu контейнера з тим самим id
        ModNetwork.sendOpenAdvancedInventoryPacket(nextWindowId);
    }
}
