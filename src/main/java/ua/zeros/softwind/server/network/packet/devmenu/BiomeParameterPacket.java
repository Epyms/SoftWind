package ua.zeros.softwind.server.network.packet.devmenu;

import net.minecraft.core.QuartPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.render.ModOverlayRenderer;
import ua.zeros.softwind.server.network.ModNetwork;

import java.util.function.Supplier;

public record BiomeParameterPacket(float temperature, float humidity, float continentalness, float erosion, float depth, float weirdness) {

    public BiomeParameterPacket() { this(0, 0, 0, 0, 0, 0); }

    public static void encode(BiomeParameterPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.temperature);
        buf.writeFloat(msg.humidity);
        buf.writeFloat(msg.continentalness);
        buf.writeFloat(msg.erosion);
        buf.writeFloat(msg.depth);
        buf.writeFloat(msg.weirdness);
    }

    public static BiomeParameterPacket decode(FriendlyByteBuf buf) {
        return new BiomeParameterPacket(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat());
    }

    public static void handle(BiomeParameterPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) {
                ModOverlayRenderer.getInstance().climateRenderer.setBiomeClimateParameters(msg);
            } else {
                ServerPlayer serverPlayer = ctx.get().getSender();
                if (serverPlayer == null) return;

                ServerLevel serverLevel = serverPlayer.serverLevel();
                RandomState randomState = serverLevel.getChunkSource().randomState();
                Climate.Sampler sampler = randomState.sampler();

                // координати у block → quart (noise використовує quart coords)
                int qx = QuartPos.fromBlock(Mth.floor(serverPlayer.getX()));
                int qy = QuartPos.fromBlock(Mth.floor(serverPlayer.getY()));
                int qz = QuartPos.fromBlock(Mth.floor(serverPlayer.getZ()));

                Climate.TargetPoint point = sampler.sample(qx, qy, qz);

                float temperature = Climate.unquantizeCoord(point.temperature());
                float humidity = Climate.unquantizeCoord(point.humidity());
                float continentalness = Climate.unquantizeCoord(point.continentalness());
                float erosion = Climate.unquantizeCoord(point.erosion());
                float depth = Climate.unquantizeCoord(point.depth());
                float weirdness = Climate.unquantizeCoord(point.weirdness());

                ModNetwork.sendBiomeParameterReplyPacket(serverPlayer, temperature, humidity, continentalness, erosion, depth, weirdness);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
