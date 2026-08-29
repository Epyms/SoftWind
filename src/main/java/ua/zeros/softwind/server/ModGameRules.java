package ua.zeros.softwind.server;

import net.minecraft.world.level.GameRules;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.SWClientboundGameEventPacket;

@SuppressWarnings("CodeBlock2Expr")
public class ModGameRules {
    public static final GameRules.Key<GameRules.BooleanValue> BETA_KNOCKBACK = GameRules.register("betaKnockback", GameRules.Category.MOBS, GameRules.BooleanValue.create(true, (server, value) -> {
        ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BETA_KNOCKBACK, value.get() ? 1.0F : 0.0F);
    }));
    public static final GameRules.Key<GameRules.BooleanValue> BLOOD_MOON_CYCLE = GameRules.register("doBloodMoon", GameRules.Category.MISC, GameRules.BooleanValue.create(true));

    // BLOOD_MOON_SKY_COLOR 2490368 BLOOD_MOON_COLOR 6684672
    public static final GameRules.Key<GameRules.IntegerValue> BLOOD_MOON_SKY_COLOR = GameRules.register("blood_moon_sky_color", GameRules.Category.MISC, GameRules.IntegerValue.create(2490368, (server, value) -> {
        ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BLOOD_MOON_SKY_COLOR, (float) value.get());
    }));
    public static final GameRules.Key<GameRules.IntegerValue> BLOOD_MOON_CLOUD_COLOR = GameRules.register("blood_moon_cloud_color", GameRules.Category.MISC, GameRules.IntegerValue.create(2490368, (server, value) -> {
        ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BLOOD_MOON_CLOUD_COLOR, (float) value.get());
    }));
    public static final GameRules.Key<GameRules.IntegerValue> BLOOD_MOON_COLOR = GameRules.register("blood_moon_color", GameRules.Category.MISC, GameRules.IntegerValue.create(6684672, (server, value) -> {
        ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BLOOD_MOON_COLOR, (float) value.get());
    }));

    public static void register(){}
}
