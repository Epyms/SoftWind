package ua.zeros.softwind.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.interfaces.SWClientLevel;
import ua.zeros.softwind.server.network.packet.SWClientboundGameEventPacket;

public class ClientPacketHandler {
    private final Logger logger = LoggerFactory.getLogger(SoftWind.MODID + "/ClientPacketHandler");
    private static ClientPacketHandler instance;
    private final Minecraft minecraft;

    private ClientPacketHandler() {
        this.minecraft = Minecraft.getInstance();
    }

    public static ClientPacketHandler getInstance() {
        if (instance == null) instance = new ClientPacketHandler();
        return instance;
    }

    public void handleGameEventsPacket(SWClientboundGameEventPacket msg) {
        LocalPlayer localPlayer = this.minecraft.player;
        ClientLevel clientLevel = this.minecraft.level;

        if (localPlayer == null) {
            this.logger.atWarn().log("Client player is null");
            return;
        }

        if (!(clientLevel instanceof SWClientLevel swClientLevel)) {
            this.logger.atWarn().log("Failed cast ClientLevel to SWClientLevel or clientLevel is null");
            return;
        }

        if (msg.eventType() == SWClientboundGameEventPacket.BLOOD_MOON_LEVEL_CHANGE) {
            swClientLevel.sw$setBloodMoonLevel(msg.param());
        }
    }
}
