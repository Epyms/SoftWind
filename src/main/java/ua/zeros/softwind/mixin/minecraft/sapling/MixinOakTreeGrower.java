package ua.zeros.softwind.mixin.minecraft.sapling;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.grower.OakTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.data.worldgen.biome.SwBiomes;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

@SuppressWarnings("NullableProblems")
@Mixin(OakTreeGrower.class)
public abstract class MixinOakTreeGrower extends AbstractTreeGrower {
    @Unique private Holder<Biome> sw$grownBiome;

    @Override
    public boolean growTree(ServerLevel serverLevel, ChunkGenerator chunkGenerator, BlockPos blockPos, BlockState blockState, RandomSource randomSource) {
        this.sw$grownBiome = serverLevel.getBiome(blockPos);
        return super.growTree(serverLevel, chunkGenerator, blockPos, blockState, randomSource);
    }

    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean bee) {
        boolean isSeasonalForest = this.sw$grownBiome != null && this.sw$grownBiome.is(SwBiomes.SEASONAL_FOREST);

        if (randomSource.nextInt(10) == 0) {
            if (isSeasonalForest) {
                return bee ? SwTreeFeatures.FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_005 : SwTreeFeatures.FANCY_SEASONAL_OAK_LEAF_LITTER;
            } else {
                return bee ? SwTreeFeatures.BETA_BIG_OAK_BEES_005 : SwTreeFeatures.BETA_BIG_OAK;
            }
        } else {
            if (isSeasonalForest) {
                return bee ? SwTreeFeatures.SEASONAL_OAK_LEAF_LITTER_BEES_005 : SwTreeFeatures.SEASONAL_OAK_LEAF_LITTER;
            } else {
                return bee ? TreeFeatures.OAK_BEES_005 : TreeFeatures.OAK;
            }
        }
    }
}
