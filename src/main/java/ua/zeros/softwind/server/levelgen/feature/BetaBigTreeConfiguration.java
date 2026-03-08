package ua.zeros.softwind.server.levelgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;

import java.util.List;

public class BetaBigTreeConfiguration  implements FeatureConfiguration {
    public static final Codec<BetaBigTreeConfiguration> CODEC = RecordCodecBuilder.create((configurationInstance) ->
            configurationInstance.group(
                    Codec.INT.fieldOf("height").forGetter((instance) -> instance.height),
                    Codec.DOUBLE.fieldOf("width").forGetter((instance) -> instance.width),
                    Codec.DOUBLE.fieldOf("foliageDensity").forGetter((instance) -> instance.foliageDensity),
                    BlockStateProvider.CODEC.fieldOf("trunk_provider").forGetter((instance) -> instance.trunkProvider),
                    BlockStateProvider.CODEC.fieldOf("foliage_provider").forGetter((instance) -> instance.foliageProvider),
                    BlockStateProvider.CODEC.fieldOf("dirt_provider").forGetter((instance) -> instance.dirtProvider),
                    TreeDecorator.CODEC.listOf().fieldOf("decorators").forGetter((instance) -> instance.decorators),
                    Codec.BOOL.fieldOf("force_dirt").orElse(false).forGetter((instance) -> instance.forceDirt))
                    .apply(configurationInstance, BetaBigTreeConfiguration::new));

    public final BlockStateProvider foliageProvider;
    public final BlockStateProvider trunkProvider;
    public final BlockStateProvider dirtProvider;
    public final List<TreeDecorator> decorators;
    public final double foliageDensity;
    public final boolean forceDirt;
    public final double width;
    public final int height;

    public BetaBigTreeConfiguration(int height, double width, double foliageDensity, BlockStateProvider trunkProvider, BlockStateProvider foliageProvider, BlockStateProvider dirtProvider, List<TreeDecorator> decorators, boolean forceDirt) {
        this.foliageProvider = foliageProvider;
        this.foliageDensity = foliageDensity;
        this.trunkProvider = trunkProvider;
        this.dirtProvider = dirtProvider;
        this.forceDirt = forceDirt;
        this.height = height;
        this.width = width;

        this.decorators = decorators;
    }

    public BetaBigTreeConfiguration(int height, double width, double foliageDensity, BlockStateProvider trunkProvider, BlockStateProvider foliageProvider, List<TreeDecorator> decorators) {
        this(height, width, foliageDensity, trunkProvider, foliageProvider, BlockStateProvider.simple(Blocks.DIRT), decorators, false);
    }


}
