package ua.zeros.softwind.client;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;
import ua.zeros.softwind.client.screen.EnderLensScreen;

// Клас для клієнтської логіки, потрібно, щоб не імпортувалися клієнтські пакети на виділеному сервері,
// але викликалися клієнтські методи такі як відкриття екрана
public class ClientHooks {
    public static void openEnderLensScreen(BlockPos enderLensPos) {
        if (Minecraft.getInstance().screen == null) {
            Minecraft.getInstance().setScreen(new EnderLensScreen(Minecraft.getInstance(), enderLensPos));
        }
    }

    public static Vector3f unpackColor(int packedColor) {
        return new Vector3f(FastColor.ARGB32.red(packedColor) / 255.0F, FastColor.ARGB32.green(packedColor) / 255.0F, FastColor.ARGB32.blue(packedColor) / 255.0F);
    }

    // Безпечне отримання локального гравця, щоб не потрапляв на серверну сторону
    public static Player getLocalPlayer() {
        return Minecraft.getInstance().player;
    }
}
