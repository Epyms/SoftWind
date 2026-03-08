package ua.zeros.softwind.data.worldgen.features;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.trunkplacers.PalmTrunkPlacer;

public class SwTrunkPlacerType {
    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACER_TYPE = DeferredRegister.create(BuiltInRegistries.TRUNK_PLACER_TYPE.key(), SoftWind.MODID);

    public static final RegistryObject<TrunkPlacerType<?>> PALM_TRUNK_PLACER = TRUNK_PLACER_TYPE.register("palm_trunk_placer", () -> new TrunkPlacerType<>(PalmTrunkPlacer.CODEC));
}
