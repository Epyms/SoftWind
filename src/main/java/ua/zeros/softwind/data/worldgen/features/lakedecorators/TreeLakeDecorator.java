package ua.zeros.softwind.data.worldgen.features.lakedecorators;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import ua.zeros.softwind.registries.LakeDecoratorType;


public class TreeLakeDecorator extends LakeDecorator {
    public static final Codec<TreeLakeDecorator> CODEC = RecordCodecBuilder.create((decorator) ->
            decorator.group(
                    PlacedFeature.CODEC.fieldOf("tree").forGetter((instance) -> instance.treeHolder),
                    Codec.intRange(0, 16).fieldOf("tree_radius").forGetter((instance) -> instance.radius),
                    Codec.intRange(0, 16).fieldOf("count").forGetter((instance) -> instance.count))
            .apply(decorator, TreeLakeDecorator::new));


    public final Holder<PlacedFeature> treeHolder;
    public final int radius; // мінімальна відстань між деревами
    public final int count; // максимальна кількість дерев

    public TreeLakeDecorator(Holder<PlacedFeature> treeHolder, int radius, int count) {
        this.treeHolder = treeHolder;
        this.radius = radius;
        this.count = count;
    }

    @Override
    protected LakeDecoratorType<?> type() {
        return LakeDecoratorType.TREES_ON_LAKE.get();
    }

    @Override
    public void place(LakeDecorator.Context context) {
        ObjectArrayList<BlockPos> ground = context.ground().clone();
        if (ground.isEmpty()) return;

        for (int x = 0; x < this.count && !ground.isEmpty(); x++) {
            BlockPos treePos = ground.get(context.random().nextInt(ground.size()));
            // видалення позицій навколо дерева зі списку, щоб наступні дерева не могли вирости ближче радіусу дерева
            ground.removeIf(pos -> pos.closerThan(treePos, this.radius));

            if (ensureCanWrite((WorldGenRegion)context.level(), treePos, this.radius)) {
                this.treeHolder.get().place(context.level(), ((ServerChunkCache)context.level().getChunkSource()).getGenerator(), context.random(), treePos);
            } else {
                System.out.printf("[lake tree gen] this position is not loaded: pos %s %s %s radius %s \n", treePos.getX(), treePos.getY(), treePos.getZ(), this.radius);
            }
        }
    }

    // перевіряє чи завантажені чанки у заданому радіусі
    public static boolean ensureCanWrite(WorldGenRegion level, BlockPos origin, int radius) {
        int x1 = SectionPos.blockToSectionCoord(origin.getX() + radius);
        int z1 = SectionPos.blockToSectionCoord(origin.getZ() + radius);
        int x2 = SectionPos.blockToSectionCoord(origin.getX() - radius);
        int z2 = SectionPos.blockToSectionCoord(origin.getZ() - radius);

        ChunkPos chunkpos = level.getCenter();
        int h = Math.abs(chunkpos.x - x1);
        int j = Math.abs(chunkpos.z - z1);
        int k = Math.abs(chunkpos.x - x2);
        int l = Math.abs(chunkpos.z - z2);

        return h <= 1 && j <= 1 && k <= 1 && l <= 1;
    }
}
