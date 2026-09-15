package ua.zeros.softwind.server.network;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.network.packet.*;
import ua.zeros.softwind.server.network.packet.devmenu.*;
import ua.zeros.softwind.utils.ModGoalUtil;

import java.util.List;

@SuppressWarnings({"InstantiationOfUtilityClass", "UnusedAssignment"})
public class ModNetwork {

    private static final String PROTOCOL_VERSION = "1.0";

    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void register() {
        int id = 0;
        INSTANCE.registerMessage(id++, LivingEntityPathUpdatePacket.class, LivingEntityPathUpdatePacket::encode, LivingEntityPathUpdatePacket::decode, LivingEntityPathUpdatePacket::handle);

        // Game packed
        INSTANCE.registerMessage(id++, SWClientboundGameEventPacket.class, SWClientboundGameEventPacket::encode, SWClientboundGameEventPacket::decode, SWClientboundGameEventPacket::handle);
        INSTANCE.registerMessage(id++, OpenBackpackPacket.class, OpenBackpackPacket::encode, OpenBackpackPacket::decode, OpenBackpackPacket::handle);
        INSTANCE.registerMessage(id++, ServerOpenAdvancedInventoryPacked.class, ServerOpenAdvancedInventoryPacked::encode, ServerOpenAdvancedInventoryPacked::decode, ServerOpenAdvancedInventoryPacked::handle);
        INSTANCE.registerMessage(id++, PlayerChangeSpyglassZoomPacket.class, PlayerChangeSpyglassZoomPacket::encode, PlayerChangeSpyglassZoomPacket::decode, PlayerChangeSpyglassZoomPacket::handle);
        INSTANCE.registerMessage(id++, BubbleGunSyncPacket.class, BubbleGunSyncPacket::encode, BubbleGunSyncPacket::decode, BubbleGunSyncPacket::handle);

        // Dev menu packet
        INSTANCE.registerMessage(id++, TimeSetPacket.class, TimeSetPacket::encode, TimeSetPacket::decode, TimeSetPacket::handle);
        INSTANCE.registerMessage(id++, TimeLockPacket.class, TimeLockPacket::encode, TimeLockPacket::decode, TimeLockPacket::handle);
        INSTANCE.registerMessage(id++, WeatherSetPacket.class, WeatherSetPacket::encode, WeatherSetPacket::decode, WeatherSetPacket::handle);
        INSTANCE.registerMessage(id++, WeatherLockPacket.class, WeatherLockPacket::encode, WeatherLockPacket::decode, WeatherLockPacket::handle);
        INSTANCE.registerMessage(id++, WeatherCycleStatePacket.class, WeatherCycleStatePacket::encode, WeatherCycleStatePacket::decode, WeatherCycleStatePacket::handle);
        INSTANCE.registerMessage(id++, LivingEntityTickFreezePacket.class, LivingEntityTickFreezePacket::encode, LivingEntityTickFreezePacket::decode, LivingEntityTickFreezePacket::handle);
        INSTANCE.registerMessage(id++, WorldSeedPacked.class, WorldSeedPacked::encode, WorldSeedPacked::decode, WorldSeedPacked::handle);

        // Develop
        INSTANCE.registerMessage(id++, SpawnVillagerPacket.class, SpawnVillagerPacket::encode, SpawnVillagerPacket::decode, SpawnVillagerPacket::handle);
        INSTANCE.registerMessage(id++, MobActiveGoalsDebugPacket.class, MobActiveGoalsDebugPacket::encode, MobActiveGoalsDebugPacket::decode, MobActiveGoalsDebugPacket::handle);
        INSTANCE.registerMessage(id++, BiomeParameterPacket.class, BiomeParameterPacket::encode, BiomeParameterPacket::decode, BiomeParameterPacket::handle);
    }

    ///  Ігровий пакет  ////////////////////////////////////////////////////////////////////////////////////////////////
    public static void sendModClientboundGameEventPacket(SWClientboundGameEventPacket.Type eventType, float param, ResourceKey<Level> dimension) {
        INSTANCE.send(PacketDistributor.DIMENSION.with(() -> dimension), new SWClientboundGameEventPacket(eventType, param));
    }

    // надсилає пакет Кривавого Місяця до конкретного гравця
    public static void sendModClientboundGameEventPacket(SWClientboundGameEventPacket.Type eventType, float param, ServerPlayer serverPlayer) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new SWClientboundGameEventPacket(eventType, param));
    }

    // надсилає пакет Кривавого Місяця до всіх гравців на сервері
    public static void sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.Type eventType, float param) {
        INSTANCE.send(PacketDistributor.ALL.noArg(), new SWClientboundGameEventPacket(eventType, param));
    }

    public static void sendOpenBackpackPacket() {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new OpenBackpackPacket());
    }

    public static void sendWorldSeedPacket(ServerPlayer serverPlayer, long seed) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new WorldSeedPacked(seed));
    }

    public static void sendBubbleGunSyncPacket(ServerPlayer serverPlayer, boolean mainHand, int fuel) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new BubbleGunSyncPacket(mainHand, fuel));
    }

    public static void sendOpenAdvancedInventoryPacket(int windowId) {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new ServerOpenAdvancedInventoryPacked(windowId));
    }

    public static void sendPlayerChangeSpyglassZoomPacket() {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new PlayerChangeSpyglassZoomPacket());
    }

    ///  Пакети для розробки  //////////////////////////////////////////////////////////////////////////////////////////
    public static void sendEntityPathUpdatePacket(ServerPlayer player, List<LivingEntityPathUpdatePacket.EntityPatch> pathPoints) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), new LivingEntityPathUpdatePacket(pathPoints));
    }

    public static void sendTimeSetPacket(int time) {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new TimeSetPacket(time));
    }

    public static void sendTimeLockPacket() {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new TimeLockPacket());
    }

    public static void sendWeatherSetPacket(WeatherSetPacket.Weather weather) {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new WeatherSetPacket(weather));
    }

    public static void sendWeatherLockPacket() {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new WeatherLockPacket());
    }

    public static void sendGetWeatherCycleStatePacket() {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new WeatherCycleStatePacket());
    }

    public static void sendClientWeatherCycleStatePacket(ServerPlayer serverPlayer, boolean state) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new WeatherCycleStatePacket(state));
    }

    public static void sendLivingEntityTickFreezePacket(boolean freeze) {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new LivingEntityTickFreezePacket(freeze));
    }

    // Dev
    public static void sendSpawnVillagerPacket(VillagerProfession profession) {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new SpawnVillagerPacket(profession));
    }

    public static void sendMobActiveGoalsDebugPacket(ServerPlayer serverPlayer, GoalSelector goalSelector) {
        if (serverPlayer == null || goalSelector == null) return;
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new MobActiveGoalsDebugPacket(ModGoalUtil.getActiveGoals(goalSelector)));
    }

    public static void sendGetBiomeParameterPacket() {
        INSTANCE.send(PacketDistributor.SERVER.noArg(), new BiomeParameterPacket());
    }

    public static void sendBiomeParameterReplyPacket(ServerPlayer serverPlayer, float temperature, float humidity, float continentalness, float erosion, float depth, float weirdness) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new BiomeParameterPacket(temperature, humidity, continentalness, erosion, depth, weirdness));
    }
}
