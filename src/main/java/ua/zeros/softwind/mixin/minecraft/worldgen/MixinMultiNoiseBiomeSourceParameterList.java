package ua.zeros.softwind.mixin.minecraft.worldgen;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.function.Function;

// зберігає кліматичні параметри усіх біомів до файлу biomeParamerts.txt
@Mixin(MultiNoiseBiomeSourceParameterList.Preset.class)
public class MixinMultiNoiseBiomeSourceParameterList {

    @Inject(method = "generateOverworldBiomes", at = @At("RETURN"), cancellable = true, locals = LocalCapture.CAPTURE_FAILSOFT)
    private static <T> void generateOverworldBiomes(Function<ResourceKey<Biome>, T> p_277826_, CallbackInfoReturnable<Climate.ParameterList<T>> cir, ImmutableList.Builder<Pair<Climate.ParameterPoint, T>> builder) {
        ImmutableList<Pair<Climate.ParameterPoint, T>> b = builder.build();
        StringBuilder stringBuilder = new StringBuilder();

        b.forEach(parameterPointTPair -> {
            Climate.ParameterPoint point = parameterPointTPair.getFirst();
            Holder.Reference<Biome> biome = (Holder.Reference<Biome>) parameterPointTPair.getSecond();
            if (biome.is(Biomes.DARK_FOREST) && point.depth().min() == 0) {
//                stringBuilder.append(String.format("temperature: %s, humidity: %s, continentalness: %s, erosion: %s, depth: %s, weirdness: %s, offset: %s, biome: %s \n", sw$getClimate(point.temperature()), sw$getClimate(point.humidity()), sw$getClimate(point.continentalness()), sw$getClimate(point.erosion()), sw$getClimate(point.depth()), sw$getClimate(point.weirdness()), point.offset(), biome.key().location()));
                stringBuilder.append(String.format("this.addSurfaceBiome(pairConsumer, temperature(%s), humidity(%s), continentalness(%s), erosion(%s), weirdness(%s), 0.0F, Biomes.SNOWY_TAIGA); \n", sw$getClimate(point.temperature()), sw$getClimate(point.humidity()), sw$getClimate(point.continentalness()), sw$getClimate(point.erosion()), sw$getClimate(point.weirdness())));
            }
//            stringBuilder.append(String.format("temperature: %s, humidity: %s, continentalness: %s, erosion: %s, depth: %s, weirdness: %s, offset: %s, biome: %s \n", sw$getClimate(point.temperature()), sw$getClimate(point.humidity()), sw$getClimate(point.continentalness()), sw$getClimate(point.erosion()), sw$getClimate(point.depth()), sw$getClimate(point.weirdness()), point.offset(), biome.key().location()));
        });

        sw$writeClimateParameters(stringBuilder);
        cir.setReturnValue(new Climate.ParameterList<>(b));
    }

    @Unique
    private static String sw$getClimate(Climate.Parameter parameter) {
        DecimalFormat df = new DecimalFormat("0.######", DecimalFormatSymbols.getInstance(Locale.ROOT));
        if (parameter.min() == parameter.max()) {
            return df.format(Climate.unquantizeCoord(parameter.min()));
        } else {
            String min = df.format(Climate.unquantizeCoord(parameter.min()));
            String max = df.format(Climate.unquantizeCoord(parameter.max()));
//            return String.format(Locale.ROOT, "[%s-%s]", min, max);
            return String.format(Locale.ROOT, "%sF, %sF", min, max);
        }}

    @Unique
    private static void sw$writeClimateParameters(StringBuilder parameters) {
        try {
            FileWriter myWriter = new FileWriter("biomeParamerts.txt");
            myWriter.write(parameters.toString());
            myWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
