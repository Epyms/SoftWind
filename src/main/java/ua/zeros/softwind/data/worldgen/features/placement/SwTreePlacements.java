package ua.zeros.softwind.data.worldgen.features.placement;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.data.worldgen.features.configured.SwTreeFeatures;

// ця генерація data використовується тільки для вирощування дерев з саджанців
public class SwTreePlacements {
    public static final ResourceKey<PlacedFeature> FANCY_FLOWERING_OAK = create("fancy_flowering_oak");
    public static final ResourceKey<PlacedFeature> FLOWERING_OAK = create("flowering_oak");
    public static final ResourceKey<PlacedFeature> FANCY_JACARANDA = create("fancy_jacaranda");
    public static final ResourceKey<PlacedFeature> JACARANDA = create("jacaranda");
    public static final ResourceKey<PlacedFeature> WILLOW = create("willow");
    public static final ResourceKey<PlacedFeature> FANCY_MAPLE = create("fancy_maple");
    public static final ResourceKey<PlacedFeature> MAPLE = create("maple");
    public static final ResourceKey<PlacedFeature> PALM = create("palm");

    public static final ResourceKey<PlacedFeature> FANCY_ALPHA_OAK = create("fancy_alpha_oak");
    public static final ResourceKey<PlacedFeature> FANCY_ALPHA_OAK_BEES_002 = create("fancy_alpha_oak_bees_002");
    public static final ResourceKey<PlacedFeature> ALPHA_OAK = create("alpha_oak");

    public static final ResourceKey<PlacedFeature> FANCY_BIRCH = create("fancy_birch");
    public static final ResourceKey<PlacedFeature> FANCY_BIRCH_BEES_005 = create("fancy_birch_bees_005");
    public static final ResourceKey<PlacedFeature> FANCY_BIRCH_BEES_0002 = create("fancy_birch_bees_0002");

    public static final ResourceKey<PlacedFeature> MEGA_JUNGLE = create("mega_jungle");
    public static final ResourceKey<PlacedFeature> YELLOW_BIRCH = create("yellow_birch");
    public static final ResourceKey<PlacedFeature> FANCY_YELLOW_BIRCH = create("fancy_yellow_birch");
    public static final ResourceKey<PlacedFeature> TALL_SPRUCE_PODZOL = create("tall_spruce_podzol"); // TODO видалити, так як не використовується
    public static final ResourceKey<PlacedFeature> TALL_SPRUCE = create("tall_spruce");

    public static final ResourceKey<PlacedFeature> SEASONAL_OAK_LEAF_LITTER = create("seasonal_oak_leaf_litter");
    public static final ResourceKey<PlacedFeature> FANCY_SEASONAL_OAK_LEAF_LITTER = create("fancy_seasonal_oak_leaf_litter");
    public static final ResourceKey<PlacedFeature> FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_002 = create("fancy_seasonal_oak_leaf_litter_bees_002");
    public static final ResourceKey<PlacedFeature> FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_0002 = create("fancy_seasonal_oak_leaf_litter_bees_0002");

    public static final ResourceKey<PlacedFeature> FANCY_CHERRY = create("fancy_cherry");
    public static final ResourceKey<PlacedFeature> FANCY_CHERRY_BEES_005 = create("fancy_cherry_bees_005");

    public static final ResourceKey<PlacedFeature> BETA_BIG_OAK = create("beta_big_oak");
    public static final ResourceKey<PlacedFeature> BETA_BIG_OAK_BEES_0002 = create("beta_big_oak_bees_0002");
    public static final ResourceKey<PlacedFeature> BETA_BIG_OAK_BEES_002 = create("beta_big_oak_bees_002");
    public static final ResourceKey<PlacedFeature> BETA_BIG_OAK_BEES_005 = create("beta_big_oak_bees_005");
    public static final ResourceKey<PlacedFeature> BETA_BIG_OAK_BEES = create("beta_big_oak_bees");

    private static ResourceKey<PlacedFeature> create(String id) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> holdergetter = context.lookup(Registries.CONFIGURED_FEATURE);

        ///  Holders  //////////////////////////////////////////////////////////////////////////////////////////////////
        Holder<ConfiguredFeature<?, ?>> fancyFloweringOak = holdergetter.getOrThrow(SwTreeFeatures.FANCY_FLOWERING_OAK);
        Holder<ConfiguredFeature<?, ?>> floweringOak = holdergetter.getOrThrow(SwTreeFeatures.FLOWERING_OAK);
        Holder<ConfiguredFeature<?, ?>> fancyJacaranda = holdergetter.getOrThrow(SwTreeFeatures.FANCY_JACARANDA);
        Holder<ConfiguredFeature<?, ?>> jacaranda = holdergetter.getOrThrow(SwTreeFeatures.JACARANDA);
        Holder<ConfiguredFeature<?, ?>> willow = holdergetter.getOrThrow(SwTreeFeatures.WILLOW);
        Holder<ConfiguredFeature<?, ?>> fancyMaple = holdergetter.getOrThrow(SwTreeFeatures.FANCY_MAPLE);
        Holder<ConfiguredFeature<?, ?>> maple = holdergetter.getOrThrow(SwTreeFeatures.MAPLE);
        Holder<ConfiguredFeature<?, ?>> palm = holdergetter.getOrThrow(SwTreeFeatures.PALM);

        Holder<ConfiguredFeature<?, ?>> fancy_alpha_oak = holdergetter.getOrThrow(SwTreeFeatures.FANCY_ALPHA_OAK);
        Holder<ConfiguredFeature<?, ?>> fancy_alpha_oak_bees_002 = holdergetter.getOrThrow(SwTreeFeatures.FANCY_ALPHA_OAK_BEES_002);
        Holder<ConfiguredFeature<?, ?>> alpha_oak = holdergetter.getOrThrow(SwTreeFeatures.ALPHA_OAK);

        Holder<ConfiguredFeature<?, ?>> fancy_birch = holdergetter.getOrThrow(SwTreeFeatures.FANCY_BIRCH);
        Holder<ConfiguredFeature<?, ?>> fancy_birch_bees_005 = holdergetter.getOrThrow(SwTreeFeatures.FANCY_BIRCH_BEES_005);
        Holder<ConfiguredFeature<?, ?>> fancy_birch_bees_0002 = holdergetter.getOrThrow(SwTreeFeatures.FANCY_ALPHA_OAK_BEES_002);

        Holder<ConfiguredFeature<?, ?>> megaJungle = holdergetter.getOrThrow(SwTreeFeatures.MEGA_JUNGLE);
        Holder<ConfiguredFeature<?, ?>> yellowBirch = holdergetter.getOrThrow(SwTreeFeatures.YELLOW_BIRCH);
        Holder<ConfiguredFeature<?, ?>> fancyYellowBirch = holdergetter.getOrThrow(SwTreeFeatures.FANCY_YELLOW_BIRCH);
        Holder<ConfiguredFeature<?, ?>> tallSprucePodzol = holdergetter.getOrThrow(SwTreeFeatures.TALL_SPRUCE_PODZOL);
        Holder<ConfiguredFeature<?, ?>> tallSpruce = holdergetter.getOrThrow(SwTreeFeatures.TALL_SPRUCE);

        Holder<ConfiguredFeature<?, ?>> fancyCherry = holdergetter.getOrThrow(SwTreeFeatures.FANCY_CHERRY);
        Holder<ConfiguredFeature<?, ?>> fancyCherryBees005 = holdergetter.getOrThrow(SwTreeFeatures.FANCY_CHERRY_BEES_005);

        Holder<ConfiguredFeature<?, ?>> betaBigOak = holdergetter.getOrThrow(SwTreeFeatures.BETA_BIG_OAK);
        Holder<ConfiguredFeature<?, ?>> betaBigOakBees0002 = holdergetter.getOrThrow(SwTreeFeatures.BETA_BIG_OAK_BEES_0002);
        Holder<ConfiguredFeature<?, ?>> betaBigOakBees002 = holdergetter.getOrThrow(SwTreeFeatures.BETA_BIG_OAK_BEES_002);
        Holder<ConfiguredFeature<?, ?>> betaBigOakBees005 = holdergetter.getOrThrow(SwTreeFeatures.BETA_BIG_OAK_BEES_005);
        Holder<ConfiguredFeature<?, ?>> betaBigOakBees = holdergetter.getOrThrow(SwTreeFeatures.BETA_BIG_OAK_BEES);

        Holder<ConfiguredFeature<?, ?>> seasonalOak = holdergetter.getOrThrow(SwTreeFeatures.SEASONAL_OAK);
        Holder<ConfiguredFeature<?, ?>> fancySeasonalOak = holdergetter.getOrThrow(SwTreeFeatures.FANCY_SEASONAL_OAK);
        Holder<ConfiguredFeature<?, ?>> fancySeasonalOakBees002 = holdergetter.getOrThrow(SwTreeFeatures.FANCY_SEASONAL_OAK_BEES_002);
        Holder<ConfiguredFeature<?, ?>> fancySeasonalOakBees0002 = holdergetter.getOrThrow(SwTreeFeatures.FANCY_SEASONAL_OAK_BEES_0002);

        ///  Placements  ///////////////////////////////////////////////////////////////////////////////////////////////
        PlacementUtils.register(context, MEGA_JUNGLE, megaJungle, PlacementUtils.filteredByBlockSurvival(Blocks.JUNGLE_SAPLING));

        PlacementUtils.register(context, FANCY_CHERRY, fancyCherry, PlacementUtils.filteredByBlockSurvival(Blocks.CHERRY_SAPLING));
        PlacementUtils.register(context, FANCY_CHERRY_BEES_005, fancyCherryBees005, PlacementUtils.filteredByBlockSurvival(Blocks.CHERRY_SAPLING));

        PlacementUtils.register(context, BETA_BIG_OAK, betaBigOak, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, BETA_BIG_OAK_BEES_0002, betaBigOakBees0002, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, BETA_BIG_OAK_BEES_002, betaBigOakBees002, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, BETA_BIG_OAK_BEES_005, betaBigOakBees005, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, BETA_BIG_OAK_BEES, betaBigOakBees, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));

        PlacementUtils.register(context, TALL_SPRUCE_PODZOL, tallSprucePodzol, PlacementUtils.filteredByBlockSurvival(Blocks.SPRUCE_SAPLING));
        PlacementUtils.register(context, TALL_SPRUCE, tallSpruce, PlacementUtils.filteredByBlockSurvival(Blocks.SPRUCE_SAPLING));
        PlacementUtils.register(context, MEGA_JUNGLE, megaJungle, PlacementUtils.filteredByBlockSurvival(Blocks.JUNGLE_SAPLING));
        PlacementUtils.register(context, FANCY_FLOWERING_OAK, fancyFloweringOak, PlacementUtils.filteredByBlockSurvival(SwBlocks.FLOWERING_OAK_SAPLING.get()));
        PlacementUtils.register(context, FLOWERING_OAK, floweringOak, PlacementUtils.filteredByBlockSurvival(SwBlocks.FLOWERING_OAK_SAPLING.get()));
        PlacementUtils.register(context, FANCY_YELLOW_BIRCH, fancyYellowBirch, PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING));
        PlacementUtils.register(context, YELLOW_BIRCH, yellowBirch, PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING));
        PlacementUtils.register(context, FANCY_JACARANDA, fancyJacaranda, PlacementUtils.filteredByBlockSurvival(SwBlocks.JACARANDA_SAPLING.get()));
        PlacementUtils.register(context, JACARANDA, jacaranda, PlacementUtils.filteredByBlockSurvival(SwBlocks.JACARANDA_SAPLING.get()));
        PlacementUtils.register(context, WILLOW, willow, PlacementUtils.filteredByBlockSurvival(SwBlocks.WILLOW_SAPLING.get()));
        PlacementUtils.register(context, FANCY_MAPLE, fancyMaple, PlacementUtils.filteredByBlockSurvival(SwBlocks.MAPLE_SAPLING.get()));
        PlacementUtils.register(context, MAPLE, maple, PlacementUtils.filteredByBlockSurvival(SwBlocks.MAPLE_SAPLING.get()));
        PlacementUtils.register(context, PALM, palm, PlacementUtils.filteredByBlockSurvival(SwBlocks.PALM_SAPLING.get()));

        PlacementUtils.register(context, SEASONAL_OAK_LEAF_LITTER, seasonalOak, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, FANCY_SEASONAL_OAK_LEAF_LITTER, fancySeasonalOak, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_002, fancySeasonalOakBees002, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));
        PlacementUtils.register(context, FANCY_SEASONAL_OAK_LEAF_LITTER_BEES_0002, fancySeasonalOakBees0002, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));

        PlacementUtils.register(context, FANCY_BIRCH, fancy_birch, PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING));
        PlacementUtils.register(context, FANCY_BIRCH_BEES_005, fancy_birch_bees_005, PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING));
        PlacementUtils.register(context, FANCY_BIRCH_BEES_0002, fancy_birch_bees_0002, PlacementUtils.filteredByBlockSurvival(Blocks.BIRCH_SAPLING));

        PlacementUtils.register(context, FANCY_ALPHA_OAK, fancy_alpha_oak, PlacementUtils.filteredByBlockSurvival(SwBlocks.ALPHA_SAPLING.get()));
        PlacementUtils.register(context, FANCY_ALPHA_OAK_BEES_002, fancy_alpha_oak_bees_002, PlacementUtils.filteredByBlockSurvival(SwBlocks.ALPHA_SAPLING.get()));
        PlacementUtils.register(context, ALPHA_OAK, alpha_oak, PlacementUtils.filteredByBlockSurvival(SwBlocks.ALPHA_SAPLING.get()));
    }
}
