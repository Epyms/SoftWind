package ua.zeros.softwind.server.network.packet;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.ClientPacketHandler;

import java.util.function.Supplier;

public record SWClientboundGameEventPacket(Type eventType, float param) {
    public static final Type BLOOD_MOON_LEVEL_CHANGE = new Type(0);
    public static final Type BLOOD_MOON_SKY_COLOR = new Type(1);
    public static final Type BLOOD_MOON_CLOUD_COLOR = new Type(2);
    public static final Type BLOOD_MOON_COLOR = new Type(3);
    public static final Type BETA_KNOCKBACK = new Type(4);

    public static void encode(SWClientboundGameEventPacket msg, FriendlyByteBuf buf) {
        buf.writeByte(msg.eventType.id);
        buf.writeFloat(msg.param);
    }

    public static SWClientboundGameEventPacket decode(FriendlyByteBuf buf) {
        Type eventType = Type.TYPES.get(buf.readUnsignedByte());
        float param = buf.readFloat();
        return new SWClientboundGameEventPacket(eventType, param);
    }

    public static void handle(SWClientboundGameEventPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) {
                ClientPacketHandler.getInstance().handleGameEventsPacket(msg);
            }
        });
        ctx.get().setPacketHandled(true);
    }

    public static class Type {
        static final Int2ObjectMap<Type> TYPES = new Int2ObjectOpenHashMap<>();
        final int id;

        public Type(int id) {
            this.id = id;
            TYPES.put(id, this);
        }
    }
}
