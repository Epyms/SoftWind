package ua.zeros.softwind.server;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.ServerLifecycleHooks;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;

public class ServerUtils {
    public static final int FARLANDS_START = 12550821;

    public static int getFarlandsStart() {
        MinecraftServer minecraftServer = ServerLifecycleHooks.getCurrentServer();
        if (minecraftServer != null && minecraftServer.getWorldData() instanceof CustomPrimaryLevelData customPrimaryLevelData) {
            return customPrimaryLevelData.sw$getFarlandsStart();
        }
        return FARLANDS_START;
    }
}
