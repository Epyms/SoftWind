package ua.zeros.softwind.mixin.minecraft.sapling;

import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.grower.OakTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

@Mixin(OakTreeGrower.class)
public abstract class MixinOakTreeGrower extends AbstractTreeGrower {
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean bee) {
        if (randomSource.nextInt(10) == 0) {
            return bee ? SwTreeFeatures.BETA_BIG_OAK_BEES_005 : SwTreeFeatures.BETA_BIG_OAK;
        } else {
            return bee ? TreeFeatures.OAK_BEES_005 : TreeFeatures.OAK;
        }
    }
}
