package ua.zeros.softwind.data.worldgen.tree;

import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

public class FloweringOakTreeGrower extends AbstractTreeGrower {
    @Override
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(@NotNull RandomSource randomSource, boolean bee) {
        if (randomSource.nextInt(10) == 0) {
            return SwTreeFeatures.FANCY_FLOWERING_OAK;
        } else {
            return SwTreeFeatures.FLOWERING_OAK;
        }
    }
}