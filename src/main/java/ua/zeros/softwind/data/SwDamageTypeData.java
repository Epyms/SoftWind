package ua.zeros.softwind.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.SwDamageTypes;

import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class SwDamageTypeData extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.DAMAGE_TYPE, SwDamageTypeData::bootstrap);

    public SwDamageTypeData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton(SoftWind.MODID));
    }

    @Override @NotNull
    public String getName() {
        return "SW Damage Types";
    }

    static void bootstrap(BootstapContext<DamageType> context) {
        context.register(SwDamageTypes.MAGICAL_DEPLETION,
                new DamageType(
                        "magical_depletion_death",        // message_id для повідомлення про смерть
                        DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, // scaling
                        0.0F,                      // exhaustion (втома/голод)
                        DamageEffects.HURT         // ефект/звук при отриманні
                )
        );
    }
}
