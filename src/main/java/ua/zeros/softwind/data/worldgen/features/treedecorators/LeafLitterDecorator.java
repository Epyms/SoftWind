package ua.zeros.softwind.data.worldgen.features.treedecorators;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.data.worldgen.features.SwTreeDecoratorType;

import java.util.List;

public class LeafLitterDecorator extends TreeDecorator {
    public static final Codec<LeafLitterDecorator> CODEC = RecordCodecBuilder.create((instance) ->
            instance.group(
                    BlockStateProvider.CODEC.fieldOf("provider").forGetter((litterDecorator) -> litterDecorator.provider),
                    ProbabilityFeatureConfiguration.CODEC.fieldOf("probability").forGetter((i) -> i.probability)
            ).apply(instance, LeafLitterDecorator::new));

    private final ProbabilityFeatureConfiguration probability;
    private final BlockStateProvider provider;

    public LeafLitterDecorator(BlockStateProvider provider, ProbabilityFeatureConfiguration probability) {
        this.probability = probability;
        this.provider = provider;
    }


    @Override
    protected @NotNull TreeDecoratorType<?> type() {
        return SwTreeDecoratorType.LEAF_LITTER_DECORATOR.get();
    }

    public void place(TreeDecorator.Context context) {
        List<BlockPos> posList = Lists.newArrayList();
        List<BlockPos> roots = context.roots();
        List<BlockPos> logs = context.logs();
        if (roots.isEmpty()) {
            posList.addAll(logs);
        } else if (!logs.isEmpty() && roots.get(0).getY() == logs.get(0).getY()) {
            posList.addAll(logs);
            posList.addAll(roots);
        } else {
            posList.addAll(roots);
        }

        if (!posList.isEmpty()) {
            int i = posList.get(0).getY();
            posList.stream().filter((blockPos) -> blockPos.getY() == i)
                .forEach((blockPos) -> {
                    this.placeCircle(context, blockPos.west().north());
                    this.placeCircle(context, blockPos.east(2).north());
                    this.placeCircle(context, blockPos.west().south(2));
                    this.placeCircle(context, blockPos.east(2).south(2));

                    for(int j = 0; j < 5; ++j) {
                        int k = context.random().nextInt(64);
                        int x = k % 8;
                        int z = k / 8;
                        if (x == 0 || x == 7 || z == 0 || z == 7) {
                            this.placeCircle(context, blockPos.offset(-3 + x, 0, -3 + z));
                        }
                    }
                });
        }
    }

    private void placeCircle(TreeDecorator.Context context, BlockPos blockPos) {
        for(int i = -2; i <= 2; ++i) {
            for(int j = -2; j <= 2; ++j) {
                if (Math.abs(i) != 2 || Math.abs(j) != 2) {
                    if (context.random().nextFloat() <= this.probability.probability) {
                        this.placeBlockAt(context, blockPos.offset(i, 0, j));
                    }
                }
            }
        }

    }

    private void placeBlockAt(TreeDecorator.Context context, BlockPos placePos) {
        LevelSimulatedReader level = context.level();

        for(int i = 2; i >= -3; --i) {
            BlockPos blockpos = placePos.above(i);
            if (level.isStateAtPosition(blockpos, BlockBehaviour.BlockStateBase::isAir) && level.isStateAtPosition(blockpos.below(), this::canPlace)) {
                context.setBlock(blockpos, ForgeEventFactory.alterGround(context.level(), context.random(), blockpos, this.provider.getState(context.random(), placePos)));
                break;
            }

            if (!context.isAir(blockpos) && i < 0) {
                break;
            }
        }

    }

    public boolean canPlace(BlockState blockState) {
        //            ((WorldGenRegion)level).getBlockState()
//        return blockState.isFaceSturdy(this.provider, Direction.UP);
        return blockState.isSolid();
    }
}
