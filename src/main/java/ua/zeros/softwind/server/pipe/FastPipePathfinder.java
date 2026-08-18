package ua.zeros.softwind.server.pipe;

import it.unimi.dsi.fastutil.longs.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class FastPipePathfinder {

    /**
     * Повертає список координат у вигляді long (від старту до цілі).
     * Якщо шлях не знайдено, повертає порожній список.
     */
    public static LongArrayList findPath(PipeNetwork network, long start, long target) {
        // gScore: вартість від старту до конкретної труби (1 крок = 1)
        Long2IntOpenHashMap gScore = new Long2IntOpenHashMap();
        gScore.defaultReturnValue(Integer.MAX_VALUE);
        gScore.put(start, 0);

        // fScore: gScore + орієнтовна відстань до цілі (евристика)
        Long2IntOpenHashMap fScore = new Long2IntOpenHashMap();
        fScore.defaultReturnValue(Integer.MAX_VALUE);
        fScore.put(start, heuristic(start, target));

        // Черга з пріоритетом. Сортує координати за найменшим fScore
        LongHeapPriorityQueue openSet = new LongHeapPriorityQueue((a, b) -> {
            return Integer.compare(fScore.get(a), fScore.get(b));
        });
        openSet.enqueue(start);

        // Зберігає звідки ми прийшли у конкретний блок, щоб потім відтворити маршрут.
        // Long.MAX_VALUE використовується як маркер "немає попередника"
        Long2LongOpenHashMap cameFrom = new Long2LongOpenHashMap();
        cameFrom.defaultReturnValue(Long.MAX_VALUE);

        while (!openSet.isEmpty()) {
            long current = openSet.dequeue();

            // Якщо дійшли до цілі - будуємо і повертаємо шлях
            if (current == target) {
                return reconstructPath(cameFrom, current);
            }

            int currentG = gScore.get(current);

            for (Direction dir : Direction.values()) {
                // Перевіряємо бітову маску: чи взагалі можна вийти з труби в цей бік
                if (!network.canNavigate(current, dir)) {
                    continue;
                }

                long neighbor = offsetByDirection(current, dir);

                // Якщо це не труба і не наша фінальна скриня - ігноруємо
                if (!network.contains(neighbor) && neighbor != target) {
                    continue;
                }

                int tentativeG = currentG + 1; // Вартість переходу (1 блок)

                if (tentativeG < gScore.get(neighbor)) {
                    // Знайшли коротший шлях до сусіда! Записуємо його.
                    cameFrom.put(neighbor, current);
                    gScore.put(neighbor, tentativeG);
                    fScore.put(neighbor, tentativeG + heuristic(neighbor, target));

                    openSet.enqueue(neighbor);
                }
            }
        }

        return new LongArrayList(); // Шлях не знайдено
    }

    // --- Допоміжні методи без виділення пам'яті (Zero-Allocation) ---
    // Мангеттенська відстань без створення об'єктів BlockPos
    private static int heuristic(long a, long b) {
        int ax = BlockPos.getX(a);
        int ay = BlockPos.getY(a);
        int az = BlockPos.getZ(a);

        int bx = BlockPos.getX(b);
        int by = BlockPos.getY(b);
        int bz = BlockPos.getZ(b);

        return Math.abs(ax - bx) + Math.abs(ay - by) + Math.abs(az - bz);
    }

    // Зсув координати long у певному напрямку
    public static long offsetByDirection(long pos, Direction dir) {
        int x = BlockPos.getX(pos) + dir.getStepX();
        int y = BlockPos.getY(pos) + dir.getStepY();
        int z = BlockPos.getZ(pos) + dir.getStepZ();
        return BlockPos.asLong(x, y, z);
    }

    // Відтворення маршруту від кінця до початку
    private static LongArrayList reconstructPath(Long2LongOpenHashMap cameFrom, long current) {
        LongArrayList path = new LongArrayList();
        path.add(current);

        long parent = cameFrom.get(current);
        while (parent != Long.MAX_VALUE) {
            current = parent;
            path.add(current);
            parent = cameFrom.get(current);
        }

        // Шлях зібрався з кінця до початку (від скрині до старту).
        // Перевертаємо примітивний масив всередині списку (це робиться за мілісекунди)
        LongArrays.reverse(path.elements(), 0, path.size());

        return path;
    }

}
