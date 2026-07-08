package ua.zeros.softwind.server;

import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;

public class SwDamageSources {
    private static SwDamageSources instance;

    private final Registry<DamageType> damageTypes;

    private final DamageSource magicalDepletion;

    private SwDamageSources(RegistryAccess registryAccess) {
        this.damageTypes = registryAccess.registryOrThrow(Registries.DAMAGE_TYPE);
        this.magicalDepletion = this.source(SwDamageTypes.MAGICAL_DEPLETION);
    }

    private DamageSource source(ResourceKey<DamageType> key) {
        return new DamageSource(this.damageTypes.getHolderOrThrow(key));
    }

    public DamageSource magicalDepletion() {
        return this.magicalDepletion;
    }

    public static SwDamageSources getInstance(Level level) {
        if (instance == null) instance = new SwDamageSources(level.registryAccess());
        return instance;
    }
}
