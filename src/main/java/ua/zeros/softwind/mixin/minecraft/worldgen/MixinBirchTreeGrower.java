package ua.zeros.softwind.mixin.minecraft.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.grower.BirchTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.data.worldgen.biome.SwBiomes;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(BirchTreeGrower.class)
public abstract class MixinBirchTreeGrower extends AbstractTreeGrower {

    @Override @ParametersAreNonnullByDefault
    public boolean growTree(ServerLevel serverLevel, ChunkGenerator chunkGenerator, BlockPos blockPos, BlockState blockState, RandomSource randomSource) {

        // підміна берези на жовту якщо в осінньому лісі
        ResourceKey<ConfiguredFeature<?, ?>> resourcekey;
        if (serverLevel.getBiome(blockPos).is(SwBiomes.SEASONAL_FOREST)) {
            resourcekey = randomSource.nextInt(10) == 0 ? SwTreeFeatures.FANCY_YELLOW_BIRCH : SwTreeFeatures.YELLOW_BIRCH;
        } else {
            resourcekey = this.getConfiguredFeature(randomSource, this.sw$hasFlowers(serverLevel, blockPos));
        }

        ///  оригінальний код  /////////////////////////////////////////////////////////////////////////////////////////
        if (resourcekey == null) {
            return false;
        } else {
            Holder<ConfiguredFeature<?, ?>> holder = serverLevel.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolder(resourcekey).orElse(null);
            var event = net.minecraftforge.event.ForgeEventFactory.blockGrowFeature(serverLevel, randomSource, blockPos, holder);
            holder = event.getFeature();
            if (event.getResult() == net.minecraftforge.eventbus.api.Event.Result.DENY) return false;
            if (holder == null) {
                return false;
            } else {
                ConfiguredFeature<?, ?> configuredfeature = holder.value();
                BlockState blockstate = serverLevel.getFluidState(blockPos).createLegacyBlock();
                serverLevel.setBlock(blockPos, blockstate, 4);
                if (configuredfeature.place(serverLevel, chunkGenerator, randomSource, blockPos)) {
                    if (serverLevel.getBlockState(blockPos) == blockstate) {
                        serverLevel.sendBlockUpdated(blockPos, blockState, blockstate, 2);
                    }

                    return true;
                } else {
                    serverLevel.setBlock(blockPos, blockState, 4);
                    return false;
                }
            }
        }
    }

    // копія з AbstractTreeGrower
    @Unique
    private boolean sw$hasFlowers(LevelAccessor levelAccessor, BlockPos blockPos) {
        for(BlockPos blockpos : BlockPos.MutableBlockPos.betweenClosed(blockPos.below().north(2).west(2), blockPos.above().south(2).east(2))) {
            if (levelAccessor.getBlockState(blockpos).is(BlockTags.FLOWERS)) {
                return true;
            }
        }
        return false;
    }
}
