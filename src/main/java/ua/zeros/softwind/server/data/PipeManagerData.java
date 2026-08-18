package ua.zeros.softwind.server.data;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.block.PipeBlockEntity;
import ua.zeros.softwind.interfaces.SWLevelData;
import ua.zeros.softwind.server.pipe.FastPipePathfinder;
import ua.zeros.softwind.server.pipe.PipeNetwork;

import java.util.*;

public class PipeManagerData extends SavedData {
    public static PipeManagerData DEBUG_OVERWORLD_INSTANCE;

    public final Map<UUID, PipeNetwork> networks = new HashMap<>();
    private final ServerLevel level;

    private final Set<UUID> neighborsPipeNetworks = new HashSet<>(6);
    private final LongOpenHashSet containers = new LongOpenHashSet(6);
    private final LongOpenHashSet neighborsPipes = new LongOpenHashSet(6);

    public PipeManagerData(ServerLevel serverLevel) {
        this.level = serverLevel;
    }

    public void tick() {
        if (this.level.dimension().equals(Level.OVERWORLD)) {
            DEBUG_OVERWORLD_INSTANCE = this; // TODO видалити, використовується тільки для рендера
        }

        this.networks.forEach((uuid, network) -> network.tick());
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Встановлення труби, додавання її у нову мережу, або створення нової
    public void addPipe(PipeBlockEntity pipeBlockEntity, BlockPos pipePos) {
        byte connectionMask = this.collectNetworksAndGetMask(pipePos);

        // Створити нову мережу
        if (this.neighborsPipeNetworks.isEmpty()) {
            // створити нову мережу
            UUID uuid = UUID.randomUUID();
            // Додати збереження UUID у трубі, тоді відтворення мереж буде на основі нього
            // також, можливо буде створювати мережі з меншими перевірками, тільки звіряючи їхні UUID
            PipeNetwork pipeNetwork = new PipeNetwork(uuid);
            this.networks.put(uuid, pipeNetwork);
            pipeBlockEntity.setNetworkId(uuid);
            pipeNetwork.addPipe(pipePos.asLong(), connectionMask);
            pipeNetwork.addContainers(this.containers);
        } else if (this.neighborsPipeNetworks.size() == 1) {
            // просто додати до мережі
            // Отримання першої мережі
            PipeNetwork pipeNetwork = this.networks.get(this.neighborsPipeNetworks.iterator().next());
            pipeBlockEntity.setNetworkId(pipeNetwork.getNetworkId());
            pipeNetwork.addPipe(pipePos.asLong(), connectionMask);
            pipeNetwork.addContainers(this.containers);
        } else {
            // Отримання першої мережі
            PipeNetwork minePipeNetwork = null;
            for (UUID neighborsPipeNetwork : this.neighborsPipeNetworks) {
                PipeNetwork network = this.networks.get(neighborsPipeNetwork);
                if (minePipeNetwork == null) {
                    minePipeNetwork = network; // Отримати першу мережу в яку будуть об'єднані усі інші
                } else {
                    minePipeNetwork.mergeAndUpdate(this.level, network);
                    this.networks.remove(network.getNetworkId());
                }
            }
            pipeBlockEntity.setNetworkId(minePipeNetwork.getNetworkId());
            minePipeNetwork.addPipe(pipePos.asLong(), connectionMask);
        }
    }

    // TODO додати перевірку, чи під'єднано контейнери біля труби до мережі, на випадок якщо тільки ця труба з'єднувала контейнер/контейнери
    // Ламання труби, прибирає її з мережі
    public void removePipe(PipeBlockEntity pipeBlockEntity, BlockPos pipePos) {
        if (!this.networks.containsKey(pipeBlockEntity.getNetworkId())) return;


        this.collectNetworksAndGetMask(pipePos);
        // Якщо сусідів немає, то просто видалити мережу
        if (this.neighborsPipeNetworks.isEmpty()) {
            this.networks.remove(pipeBlockEntity.getNetworkId());
        } else {
            PipeNetwork pipeNetwork = this.networks.get(pipeBlockEntity.getNetworkId());
            pipeNetwork.removePipe(pipePos.asLong());

            // 1. Якщо сусідів 1 або 0, мережа фізично не могла розпастися на декілька
            if (this.neighborsPipes.size() <= 1) {
                return; // Завершуємо перевірку, розколу немає
            }

            // 2. Створюємо список для зберігання нових шматків мережі
            List<LongOpenHashSet> subNetworks = new ArrayList<>();

            // Клон сусідів для відстеження тих, яких ми ще не перевірили
            LongOpenHashSet unvisitedNeighbors = new LongOpenHashSet();
            this.neighborsPipes.forEach(unvisitedNeighbors::add);

            // 3. Запускаємо Flood Fill (BFS)
            while (!unvisitedNeighbors.isEmpty()) {
                // Беремо будь-якого невідвіданого сусіда як стартову точку
                long startNode = unvisitedNeighbors.iterator().nextLong();

                LongOpenHashSet connectedComponent = new LongOpenHashSet();
                LongArrayFIFOQueue queue = new LongArrayFIFOQueue();

                queue.enqueue(startNode);
                connectedComponent.add(startNode);
                unvisitedNeighbors.remove(startNode);

                while (!queue.isEmpty()) {
                    long current = queue.dequeueLong();
                    for (Direction dir : Direction.values()) {
                        if (!pipeNetwork.canNavigate(current, dir)) continue;
                        // Знайдіть позицію сусіда (використовуйте свій метод або з FastPipePathfinder)
                        long neighborPos = FastPipePathfinder.offsetByDirection(current, dir);
                        if (!pipeNetwork.canNavigate(neighborPos, dir.getOpposite())) continue;
                        if (!pipeNetwork.contains(neighborPos)) continue;
                        // Якщо ми успішно додали трубу (її ще не було в списку)
                        if (connectedComponent.add(neighborPos)) {
                            queue.enqueue(neighborPos);
                            // Якщо ця труба є одним із сусідів зламаної труби, видаляємо з невідвіданих
                            unvisitedNeighbors.remove(neighborPos);
                        }
                    }
                }

                // Зберігаємо знайдений цілісний шматок мережі
                subNetworks.add(connectedComponent);
            }

            // 4. Аналізуємо результати
            if (subNetworks.size() > 1) {
                System.out.println("Мережа розпалася на " + subNetworks.size() + " частин!");

                // Логіка розщеплення:
                // 1-й шматок (subNetworks.get(0)) залишаємо в поточній pipeNetwork
                // Усі інші шматки видаляємо з поточної pipeNetwork і створюємо для них нові мережі.

                for (int i = 1; i < subNetworks.size(); i++) {
                    LongOpenHashSet separatedPipes = subNetworks.get(i);

                    // створити нову мережу
                    UUID uuid = UUID.randomUUID();
                    PipeNetwork newPipeNetwork = new PipeNetwork(uuid);
                    this.networks.put(uuid, newPipeNetwork);
                    pipeBlockEntity.setNetworkId(uuid);

                    for (long pipe : separatedPipes) {
                         byte mask = pipeNetwork.getPipes().get(pipe);
                         newPipeNetwork.addPipe(pipe, mask);
                         pipeNetwork.getPipes().remove(pipe);
                    }

                    // Оновлення networkID для всіх труб
                    newPipeNetwork.updateAllBlockEntity(this.level);
                    this.networks.put(uuid, newPipeNetwork);
                }
            } else {
                System.out.println("Мережа не розпалася (залишилася цілою).");
            }

        }
    }

    private byte collectNetworksAndGetMask(BlockPos pipePos) {
        BlockPos.MutableBlockPos offsetPos = new BlockPos.MutableBlockPos();
        this.neighborsPipeNetworks.clear();
        this.neighborsPipes.clear();
        this.containers.clear();
        byte connectionMask = 0;

        // Збір усіх uuid мереж навколо
        for (Direction direction : Direction.values()) {
            offsetPos.set(pipePos).move(direction);
            if (!this.level.hasChunkAt(offsetPos)) continue; // Пропуск труби, якщо чанк не завантажений

            BlockEntity blockEntity = this.level.getBlockEntity(offsetPos);
            if (blockEntity instanceof PipeBlockEntity neighbourPipeEntity) {
                if (neighbourPipeEntity.getNetworkId() != null) {
                    connectionMask = PipeConnectionMask.setCanConnect(connectionMask, direction, true);
                    this.neighborsPipeNetworks.add(neighbourPipeEntity.getNetworkId());
                }
                this.neighborsPipes.add(offsetPos.asLong());
            } else if (isContainer(blockEntity, direction.getOpposite())) {
                connectionMask = PipeConnectionMask.setCanConnect(connectionMask, direction, true);
                this.containers.add(offsetPos.asLong());
            }
        }

        return connectionMask;
    }

    public static boolean isContainer(BlockGetter blockGetter, BlockPos blockPos, Direction direction) {
        BlockEntity blockEntity = blockGetter.getBlockEntity(blockPos);
        // Перевірка, чи сусідній блок має Capability предмета з нашого боку
        return isContainer(blockEntity, direction);
    }

    public static boolean isContainer(BlockEntity blockEntity, Direction direction) {
        return blockEntity != null && blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, direction).isPresent();
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static PipeManagerData get(ServerLevel serverLevel) {
        return serverLevel instanceof SWLevelData swLevelData ?  swLevelData.sw$getPipeManagerData() : null;
    }

    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag) {
        return compoundTag;
    }

    public static PipeManagerData load(ServerLevel serverLevel, CompoundTag compoundTag) {
        return new PipeManagerData(serverLevel);
    }

    public static String getFileId(Holder<DimensionType> dimensionTypeHolder) {
        return "pipe_manager";
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Індекси напрямків (Direction.get3DDataValue()):
    // 0: DOWN  (00000001 = 1)
    // 1: UP    (00000010 = 2)
    // 2: NORTH (00000100 = 4)
    // 3: SOUTH (00001000 = 8)
    // 4: WEST  (00010000 = 16)
    // 5: EAST  (00100000 = 32)

    public static class PipeConnectionMask {
        // Встановити прапорець для напрямку
        public static byte setCanConnect(byte mask, Direction direction, boolean connect) {
            int bit = 1 << direction.get3DDataValue();
            return (byte) (connect ? (mask | bit) : (mask & ~bit));
        }

        // Перевірити, чи є з'єднання
        public static boolean canConnect(byte mask, Direction direction) {
            return (mask & (1 << direction.get3DDataValue())) != 0;
        }
    }
}
