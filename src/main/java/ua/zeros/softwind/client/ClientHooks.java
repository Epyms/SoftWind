package ua.zeros.softwind.client;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// Клас для клієнтської логіки, потрібно, щоб не імпортувалися клієнтські пакети на виділеному сервері,
// але викликалися клієнтські методи такі як відкриття екрана
public class ClientHooks {
    public static void openEnderLensScreen(BlockPos enderLensPos) {
        if (Minecraft.getInstance().screen == null) {
            Minecraft.getInstance().setScreen(new EnderLensScreen(Minecraft.getInstance(), enderLensPos));
        }
    }
}
