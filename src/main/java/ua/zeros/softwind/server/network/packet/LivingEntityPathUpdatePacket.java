package ua.zeros.softwind.server.network.packet;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import ua.zeros.softwind.client.render.EntityPathRenderer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

// Пакет для оновлення шляхів мобів які використаються для їхнього рендера
public class LivingEntityPathUpdatePacket {

    private final List<EntityPatch> entityPatchList;

    public LivingEntityPathUpdatePacket(List<EntityPatch> entityPatchList) {
        this.entityPatchList = entityPatchList;
    }

    public static void encode(LivingEntityPathUpdatePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.entityPatchList.size());
        msg.entityPatchList.forEach(entityPatch -> entityPatch.encode(buf));
    }

    public static LivingEntityPathUpdatePacket decode(FriendlyByteBuf buf) {
        int size = buf.readInt();
        List<EntityPatch> entityPatchList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            entityPatchList.add(EntityPatch.decode(buf));
        }
        return new LivingEntityPathUpdatePacket(entityPatchList);
    }

    public static void handle(LivingEntityPathUpdatePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            EntityPathRenderer.clearNodeToRender();
            EntityPathRenderer.setNodeToRender(msg.entityPatchList);
        });
        ctx.get().setPacketHandled(true);
    }

    public static class EntityPatch {
        public int currentNode;
        public List<BlockPos> path;

        public EntityPatch(List<BlockPos> path, int currentNode) {
            this.currentNode = currentNode;
            this.path = path;
        }

        public void encode(FriendlyByteBuf buf) {
            buf.writeInt(currentNode);
            buf.writeInt(path.size());
            path.forEach(buf::writeBlockPos);
        }

        public static EntityPatch decode(FriendlyByteBuf buf) {
            int currentNode = buf.readInt();
            int pathSize = buf.readInt();
            List<BlockPos> pathPoints = new ArrayList<>();
            for (int i = 0; i < pathSize; i++) {
                pathPoints.add(buf.readBlockPos());
            }

            return new EntityPatch(pathPoints, currentNode);
        }
    }
}
