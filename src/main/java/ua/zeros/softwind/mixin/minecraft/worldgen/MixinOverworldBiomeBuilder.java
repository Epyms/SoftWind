package ua.zeros.softwind.mixin.minecraft.worldgen;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.changer.DisabledBiomes;
import ua.zeros.softwind.data.worldgen.biome.SwOverworldBiomesBuilder;

import java.util.function.Consumer;

// Прибирає вимкнуті біоми, додає необхідні біоми
@Mixin(OverworldBiomeBuilder.class)
public class MixinOverworldBiomeBuilder {

    @Inject(method = "addSurfaceBiome", at = @At("HEAD"), cancellable = true)
    private void addSurfaceBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer, Climate.Parameter temperature, Climate.Parameter humidity, Climate.Parameter continentalness, Climate.Parameter erosion, Climate.Parameter weirdness, float p_187187_, ResourceKey<Biome> biomeKey, CallbackInfo ci) {

//        if (biomeKey.equals(Biomes.ICE_SPIKES)) {
//            String s = String.format("this.addSurfaceBiome(pairConsumer, temperature(%sF, %sF), humidity(%sF, %sF), continentalness(%sF, %sF), erosion(%sF, %sF), weirdness(%sF, %sF), %sF, SwBiomes.SEASONAL_FOREST);",
//                    temperature.min() / 10000.0F, temperature.max() / 10000.0F,
//                    humidity.min() / 10000.0F, humidity.max() / 10000.0F,
//                    continentalness.min() / 10000.0F, continentalness.max() / 10000.0F,
//                    erosion.min() / 10000.0F, erosion.max() / 10000.0F,
//                    weirdness.min() / 10000.0F, weirdness.max() / 10000.0F,
//                    p_187187_
//            );
//            System.out.println(s);
//        }

        if (DisabledBiomes.isDisabled(biomeKey)) ci.cancel();
    }

    @Inject(method = "addUndergroundBiome", at = @At("HEAD"), cancellable = true)
    private void addUndergroundBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer, Climate.Parameter p_187202_, Climate.Parameter p_187203_, Climate.Parameter p_187204_, Climate.Parameter p_187205_, Climate.Parameter p_187206_, float p_187207_, ResourceKey<Biome> biomeKey, CallbackInfo ci) {
        if (DisabledBiomes.isDisabled(biomeKey)) ci.cancel();
    }

    @Inject(method = "addBottomBiome", at = @At("HEAD"), cancellable = true)
    private void addBottomBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer, Climate.Parameter p_220670_, Climate.Parameter p_220671_, Climate.Parameter p_220672_, Climate.Parameter p_220673_, Climate.Parameter p_220674_, float p_220675_, ResourceKey<Biome> biomeKey, CallbackInfo ci) {
        if (DisabledBiomes.isDisabled(biomeKey)) ci.cancel();
    }

    @Inject(method = "addBiomes", at = @At("HEAD"))
    protected void addBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer, CallbackInfo ci) {
        SwOverworldBiomesBuilder.create().addBiomes(pairConsumer);
    }
}
