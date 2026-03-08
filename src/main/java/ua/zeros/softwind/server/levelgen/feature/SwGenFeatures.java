package ua.zeros.softwind.server.levelgen.feature;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

public class SwGenFeatures {
    public static final DeferredRegister<Feature<?>> GEN_FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, SoftWind.MODID);

    public static final RegistryObject<Feature<BetaBigTreeConfiguration>> BETA_BIG_OAK_TREE = GEN_FEATURES.register("beta_big_oak_tree", () -> new BetaBigOakTree(BetaBigTreeConfiguration.CODEC));
}
