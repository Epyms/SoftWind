package ua.zeros.softwind.data.worldgen.features.trunkplacers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import ua.zeros.softwind.data.worldgen.features.SwTrunkPlacerType;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

@SuppressWarnings("CodeBlock2Expr")
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class PalmTrunkPlacer extends TrunkPlacer {
    public static final Codec<PalmTrunkPlacer> CODEC = RecordCodecBuilder.create((instance) -> {
        return trunkPlacerParts(instance).and(instance.group(
            IntProvider.codec(0, 32).fieldOf("branch_start_offset").forGetter((trunkPlacer) -> {
                return trunkPlacer.branchStartOffset;
            }),
            IntProvider.codec(0, 16).fieldOf("branch_direction_offset").forGetter((trunkPlacer) -> {
                return trunkPlacer.branchDirectionOffset;
            })
        )).apply(instance, PalmTrunkPlacer::new);
    });

    private final IntProvider branchStartOffset;
    private final IntProvider branchDirectionOffset;

    public PalmTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, IntProvider branchStartOffset, IntProvider branchDirectionOffset) {
        super(baseHeight, heightRandA, heightRandB);
        this.branchStartOffset = branchStartOffset;
        this.branchDirectionOffset = branchDirectionOffset;
    }

    protected TrunkPlacerType<?> type() {
        return SwTrunkPlacerType.PALM_TRUNK_PLACER.get();
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader levelReader, BiConsumer<BlockPos, BlockState> p_272650_, RandomSource randomSource, int height, BlockPos blockPos, TreeConfiguration treeConfiguration) {
        // заміна блока під деревом на землю тільки якщо це не пісок
        if (!(((LevelReader)levelReader).getBlockState(blockPos.below()).is(Blocks.SAND) && !treeConfiguration.forceDirt)) setDirtAt(levelReader, p_272650_, randomSource, blockPos.below(), treeConfiguration);

        int branchDirectOffset = this.branchDirectionOffset.sample(randomSource);
        int branchStartOffset = this.branchStartOffset.sample(randomSource);

        boolean haveDirectionOffset = branchDirectOffset > 0;
        int heightWithOffset = haveDirectionOffset ? branchStartOffset : height;
        for (int i1 = 0; i1 < heightWithOffset; ++i1) {
            this.placeLog(levelReader, p_272650_, randomSource, blockPos.above(i1), treeConfiguration);
        }

        List<FoliagePlacer.FoliageAttachment> list = new ArrayList<>();
        if (!haveDirectionOffset) {
            list.add(new FoliagePlacer.FoliageAttachment(blockPos.above(height), 0, false));
        } else {
            list.add(this.generateBranch(levelReader, p_272650_, randomSource, height, heightWithOffset, branchDirectOffset, blockPos, treeConfiguration));
        }

        return list;
    }

    private FoliagePlacer.FoliageAttachment generateBranch(LevelSimulatedReader levelReader, BiConsumer<BlockPos, BlockState> p_273092_, RandomSource randomSource, int height, int heightWithOffset, int branchDirectOffset, BlockPos treeBlockPos, TreeConfiguration configuration) {
        Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(randomSource);
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        mutableBlockPos.set(treeBlockPos).move(Direction.UP, heightWithOffset - 1);
        BlockPos endBlockPos = treeBlockPos.relative(direction, branchDirectOffset).above(height);
        Direction directionUp = endBlockPos.getY() > mutableBlockPos.getY() ? Direction.UP : Direction.DOWN;

        float error = 0.0f;
        while (true) {
            int i1 = mutableBlockPos.distManhattan(endBlockPos);
            if (i1 == 0) {
                return new FoliagePlacer.FoliageAttachment(endBlockPos.above(), 0, false);
            }

            float f = (float) Math.abs(endBlockPos.getY() - mutableBlockPos.getY()) / (float) i1;
            error += f;
            boolean upMove = error >= 0.5f;

            // пропуск встановлення блока вбік, щоб не було плавного переходу
            if (upMove) {
                mutableBlockPos.move(directionUp);
                error -= 1.0f;
            } else {
                mutableBlockPos.move(direction);
                if (mutableBlockPos.getY() != endBlockPos.getY()) continue;
            }

            this.placeLog(levelReader, p_273092_, randomSource, mutableBlockPos, configuration, Function.identity()); // Function.identity() можна використовувати замість неї функцію для повороту колоди, або для заміни BlockState
        }
    }
}