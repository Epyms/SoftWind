package ua.zeros.softwind.server.levelgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.LakeDecorator;

import java.util.List;

public record BetterLakeConfiguration(List<LakeDecorator> decorators, BlockStateProvider fluid, BlockStateProvider barrier, BlockStateProvider surface, double barrierRadius, int depth, boolean freezeSurface) implements FeatureConfiguration {
    public static final Codec<BetterLakeConfiguration> CODEC = RecordCodecBuilder.create((configurationInstance) ->
            configurationInstance.group(
                    LakeDecorator.CODEC.get().listOf().fieldOf("decorators").forGetter(BetterLakeConfiguration::decorators),
                    BlockStateProvider.CODEC.fieldOf("fluid").forGetter(BetterLakeConfiguration::fluid),
                    BlockStateProvider.CODEC.fieldOf("barrier").forGetter(BetterLakeConfiguration::barrier),
                    BlockStateProvider.CODEC.fieldOf("surface").forGetter(BetterLakeConfiguration::surface),
                    Codec.doubleRange(0, 10).fieldOf("barrier_radius").forGetter(BetterLakeConfiguration::barrierRadius),
                    Codec.intRange(0, 8).fieldOf("min_depth").forGetter(BetterLakeConfiguration::depth),
                    Codec.BOOL.fieldOf("freeze_surface").forGetter(BetterLakeConfiguration::freezeSurface)
                    ).apply(configurationInstance, BetterLakeConfiguration::new));
}
