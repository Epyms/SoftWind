package ua.zeros.softwind.server.levelgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import ua.zeros.softwind.data.worldgen.features.BigBetaOakTree;

public class BetaBigOakTree extends Feature<BetaBigTreeConfiguration> {
    public BetaBigOakTree(Codec<BetaBigTreeConfiguration> codec) { super(codec); }

    @Override
    public boolean place(FeaturePlaceContext<BetaBigTreeConfiguration> placeContext) {
        final WorldGenLevel worldgenlevel = placeContext.level();
        RandomSource randomsource = placeContext.random();
        BlockPos treePos = placeContext.origin();
        BetaBigTreeConfiguration configuration = placeContext.config();

        BigBetaOakTree fancyBetaOakTree = new BigBetaOakTree(worldgenlevel, randomsource, treePos, configuration);
        return fancyBetaOakTree.generate();
    }
}
