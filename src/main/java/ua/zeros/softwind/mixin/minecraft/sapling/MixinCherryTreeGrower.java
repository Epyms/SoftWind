package ua.zeros.softwind.mixin.minecraft.sapling;

import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.grower.CherryTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

/// З саджанця виростають бета дуби, з ймовірністю 10% виросте ванільне дерево вишні
@Mixin(CherryTreeGrower.class)
public class MixinCherryTreeGrower extends AbstractTreeGrower {
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean bee) {
        boolean f = randomSource.nextInt(100) % 10 == 0;
        return bee ? (f ? TreeFeatures.CHERRY_BEES_005 : SwTreeFeatures.FANCY_CHERRY_BEES_005) : (f ? TreeFeatures.CHERRY : SwTreeFeatures.FANCY_CHERRY);
    }
}
