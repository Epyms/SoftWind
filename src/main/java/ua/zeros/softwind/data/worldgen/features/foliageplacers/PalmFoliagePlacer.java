package ua.zeros.softwind.data.worldgen.features.foliageplacers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.data.worldgen.features.SwFoliagePlacerType;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("CodeBlock2Expr")
@ParametersAreNonnullByDefault
public class PalmFoliagePlacer  extends FoliagePlacer {
    public static final Codec<PalmFoliagePlacer> CODEC = RecordCodecBuilder.create((instance) -> {
        return foliagePlacerParts(instance).and(
                IntProvider.codec(4, 16).fieldOf("height").forGetter((palmFoliagePlacer) -> palmFoliagePlacer.height)
        ).apply(instance, PalmFoliagePlacer::new);
    });
    private final IntProvider height;

    public PalmFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height) {
        super(radius, offset);
        this.height = height;
    }

    protected @NotNull FoliagePlacerType<?> type() {
        return SwFoliagePlacerType.PALM_FOLIAGE_PLACER.get();
    }

    protected void createFoliage(LevelSimulatedReader levelReader, FoliagePlacer.FoliageSetter foliageSetter, RandomSource randomSource, TreeConfiguration treeConfiguration, int p_272975_, FoliagePlacer.FoliageAttachment foliageAttachment, int height, int radius, int offset) {
        BlockPos blockpos = foliageAttachment.pos().above(offset);
        int i = radius + foliageAttachment.radiusOffset() - 1;

        placeTESTLeavesRow(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos, i - 2, height - 4);
        placeTopLeavesRow(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos, i - 1, height - 5);
        placeMidLeavesRow(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos, i - 1, height - 6);
    }

    protected void placeTESTLeavesRow(LevelSimulatedReader levelReader, FoliagePlacer.FoliageSetter foliageSetter, RandomSource randomSource, TreeConfiguration treeConfiguration, BlockPos blockPos, int radius, int height) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        for (int x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius; ++z) {
                blockpos$mutableblockpos.setWithOffset(blockPos, x, height, z);
                // пропуск центральних ліній: (z != 0 || (x == 0)) && (x != 0 || (z == 0)) та кутових блоків: (x != -radius || z != -radius) && (x != -radius || z != radius) && (x != radius || z != -radius) && (x != radius || z != radius)
                if (!(x == 0 || (x != 0 && z == 0))) {
                    tryPlaceLeaf(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos$mutableblockpos);
                }
            }
        }
    }

    protected void placeTopLeavesRow(LevelSimulatedReader levelReader, FoliagePlacer.FoliageSetter foliageSetter, RandomSource randomSource, TreeConfiguration treeConfiguration, BlockPos blockPos, int radius, int height) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        for (int x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius; ++z) {
                blockpos$mutableblockpos.setWithOffset(blockPos, x, height, z);
                // пропуск центральних ліній: (z != 0 || (x == 0)) && (x != 0 || (z == 0)) та кутових блоків: (x != -radius || z != -radius) && (x != -radius || z != radius) && (x != radius || z != -radius) && (x != radius || z != radius)
                if ((z != 0 || (x == 0)) && (x != 0 || (z == 0)) && (x != -radius || z != -radius) && (x != -radius || z != radius) && (x != radius || z != -radius) && (x != radius || z != radius)) {
                    tryPlaceLeaf(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos$mutableblockpos);
                }
            }
        }
    }

    protected void placeMidLeavesRow(LevelSimulatedReader levelReader, FoliagePlacer.FoliageSetter foliageSetter, RandomSource randomSource, TreeConfiguration treeConfiguration, BlockPos blockPos, int radius, int height) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        for (int x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius; ++z) {
                blockpos$mutableblockpos.setWithOffset(blockPos, x, height, z);
                boolean flag1 = z == 0 && (x == -radius || x == radius);
                boolean flag2 = x == 0 && (z == -radius || z == radius);

                if (!flag1 && !flag2) {
                    tryPlaceLeaf(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos$mutableblockpos);
                    // звисаюче листя по кутах
                    if ((x == -radius && z == -radius) || (x == -radius && z == radius) || (x == radius && z == -radius) || (x == radius && z == radius)) {
                        blockpos$mutableblockpos.move(Direction.DOWN);
                        tryPlaceLeaf(levelReader, foliageSetter, randomSource, treeConfiguration, blockpos$mutableblockpos);
                    }
                }
            }
        }
    }

    public int foliageHeight(RandomSource randomSource, int p_273336_, TreeConfiguration treeConfiguration) {
        return this.height.sample(randomSource);
    }

    protected boolean shouldSkipLocation(RandomSource randomSource, int p_273380_, int p_272865_, int p_272853_, int p_272631_, boolean p_273432_) {
        return false;
    }
}
