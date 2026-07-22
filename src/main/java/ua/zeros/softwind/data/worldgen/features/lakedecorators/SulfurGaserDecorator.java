package ua.zeros.softwind.data.worldgen.features.lakedecorators;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.block.PotentSulfurBlock;
import ua.zeros.softwind.enums.PotentSulfurState;
import ua.zeros.softwind.registries.LakeDecoratorType;

public class SulfurGaserDecorator extends LakeDecorator {
    public static final Codec<SulfurGaserDecorator> CODEC = RecordCodecBuilder.create((decorator) ->
            decorator.group(
                            Codec.intRange(0, 16).fieldOf("gaser_count").forGetter((instance) -> instance.gaserCount),
                            Codec.intRange(0, 50).fieldOf("tries").forGetter((instance) -> instance.tries)
                    ).apply(decorator, SulfurGaserDecorator::new));

    public final int gaserCount; // максимальна кількість гейзерів
    public final int tries; // максимальна кількість спроб

    public SulfurGaserDecorator(int gaserCount, int tries) {
        this.gaserCount = gaserCount;
        this.tries = tries;
    }

    @Override
    public void place(Context context) {
        if (context.waterSurface().isEmpty()) return;

        int placedGases = 0;
        for (int i = 0; i < this.tries && placedGases < this.gaserCount; i++) {
            BlockPos waterPos = context.waterSurface().get(context.random().nextInt(context.waterSurface().size()));

            for (int y = 0; y < 4; y++) {
                BlockPos iterationPos = waterPos.below(y);
                if (!context.level().getFluidState(iterationPos.below()).is(Fluids.WATER)) {
                    if (context.level().getFluidState(iterationPos).is(Fluids.WATER)) {
                        // TODO додати перевірку на максимальну глибину світу
                        BlockPos placePos = iterationPos.below();
                        context.setBlock(placePos, ModBlocks.POTENT_SULFUR.get().defaultBlockState().setValue(PotentSulfurBlock.STATE, PotentSulfurState.DORMANT));
                        context.setBlock(placePos.below(), Blocks.MAGMA_BLOCK.defaultBlockState());
                        placedGases++;
                        break;
                    }
                }
            }
        }
    }

    @Override
    protected LakeDecoratorType<?> type() {
        return LakeDecoratorType.SULFUR_GASER_LAKE.get();
    }
}
