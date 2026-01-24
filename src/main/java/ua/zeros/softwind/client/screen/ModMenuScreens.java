package ua.zeros.softwind.client.screen;

import net.minecraft.client.gui.screens.MenuScreens;
import ua.zeros.softwind.client.screen.inventory.BackpackScreen;
import ua.zeros.softwind.server.ModMenuType;

public class ModMenuScreens {
    public static void register() {
        MenuScreens.register(ModMenuType.BACKPACK_6X15.get(), BackpackScreen::create6x15);
        MenuScreens.register(ModMenuType.BACKPACK_6X11.get(), BackpackScreen::create6x11);
        MenuScreens.register(ModMenuType.BACKPACK_5X9.get(), BackpackScreen::create5x9);
        MenuScreens.register(ModMenuType.BACKPACK_3X9.get(), BackpackScreen::create3x9);
        MenuScreens.register(ModMenuType.BACKPACK_2X9.get(), BackpackScreen::create2x9);
        MenuScreens.register(ModMenuType.BACKPACK_1X9.get(), BackpackScreen::create1x9);
    }
}
