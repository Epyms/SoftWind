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
    private void addSurfaceBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pairConsumer, Climate.Parameter p_187182_, Climate.Parameter p_187183_, Climate.Parameter p_187184_, Climate.Parameter p_187185_, Climate.Parameter p_187186_, float p_187187_, ResourceKey<Biome> biomeKey, CallbackInfo ci) {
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
