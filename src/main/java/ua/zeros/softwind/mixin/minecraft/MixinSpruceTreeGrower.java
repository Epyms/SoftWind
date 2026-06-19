package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractMegaTreeGrower;
import net.minecraft.world.level.block.grower.SpruceTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@Mixin(SpruceTreeGrower.class)
public abstract class MixinSpruceTreeGrower extends AbstractMegaTreeGrower {
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean p_255764_) {
        return randomSource.nextInt(3) == 0 ? SwTreeFeatures.TALL_SPRUCE : TreeFeatures.SPRUCE;
    }
}
