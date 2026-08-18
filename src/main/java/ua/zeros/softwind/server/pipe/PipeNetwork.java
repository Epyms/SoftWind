package ua.zeros.softwind.server.pipe;

import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import ua.zeros.softwind.entity.block.PipeBlockEntity;
import ua.zeros.softwind.server.data.PipeManagerData;

import java.util.*;

public class PipeNetwork {
    private final UUID networkId;
    public final Long2ByteOpenHashMap pipes = new Long2ByteOpenHashMap();
    private final LongOpenHashSet containers = new LongOpenHashSet();


    // Кеш маршрутів (щоб не рахувати шлях щоразу)
//    private final Map<RouteKey, List<BlockPos>> routeCache = new HashMap<>();

    public PipeNetwork(UUID id) {
        this.networkId = id;
    }

    public void tick() {
        // TODO рухати предмети мережею
    }

    public Long2ByteOpenHashMap getPipes() {
        return this.pipes.clone();
    }

    public void addPipe(long packedPos, byte directionMask) {
        this.pipes.addTo(packedPos, directionMask);
        this.updateNeighborConnectionsMask(packedPos, true);
    }

    public void removePipe(long packedPos) {
        this.pipes.remove(packedPos);
        this.updateNeighborConnectionsMask(packedPos, false);
    }

    public void addContainers(LongOpenHashSet containerPackedPos) {
        this.containers.addAll(containerPackedPos);
    }

    // TODO додати оновлення масок сусідніх труб
    public void addContainer(long packedPos) {
        this.containers.add(packedPos);
        this.updateNeighborConnectionsMask(packedPos, true);
    }

    private void updateNeighborConnectionsMask(long packedPos, boolean connected) {
        BlockPos.MutableBlockPos offsetPos = new BlockPos.MutableBlockPos();
        for (Direction direction : Direction.values()) {
            long packedNeighborPos = offsetPos.set(packedPos).move(direction).asLong();
            byte mask = this.pipes.getOrDefault(packedNeighborPos, (byte) -1);
            if (mask != -1) {
                mask = PipeManagerData.PipeConnectionMask.setCanConnect(mask, direction.getOpposite(), connected);
                this.pipes.put(packedNeighborPos, mask);
            }
        }
    }

    public UUID getNetworkId() {
        return this.networkId;
    }

    /// Об'єднує мережу в поточну й оновлює в усіх трубах networkID
    public void mergeAndUpdate(ServerLevel serverLevel, PipeNetwork network) {
        this.containers.addAll(network.containers);
        this.updateAll(serverLevel, network);
        this.pipes.putAll(network.pipes);
    }

    public void updateAllBlockEntity(ServerLevel serverLevel) {
        this.updateAll(serverLevel, this);
    }

    private void updateAll(ServerLevel serverLevel, PipeNetwork network) {
        // Оновлення networkID для усіх PipeBlockEntity старої мережі
        BlockPos.MutableBlockPos offsetPos = new BlockPos.MutableBlockPos();
        for (long packedPipePos : network.pipes.keySet()) {
            offsetPos.set(packedPipePos);
            if (serverLevel.hasChunkAt(offsetPos) && serverLevel.getBlockEntity(offsetPos) instanceof PipeBlockEntity pipeBlockEntity) {
                pipeBlockEntity.setNetworkId(this.networkId);
            }
        }
    }


    /// Перевірити чи з'єднані труби A і B
    public boolean canNavigate(long fromPacked, Direction dir) {
        byte mask = this.pipes.get(fromPacked);
        if (mask == 0) return false; // Труби немає або всі сторони закриті

        // Перевіряємо біт напрямку у вихідній трубі
        return (mask & (1 << dir.get3DDataValue())) != 0;
    }

    public boolean contains(long packedPos) {
        return this.pipes.containsKey(packedPos) || this.containers.contains(packedPos);
    }
}
