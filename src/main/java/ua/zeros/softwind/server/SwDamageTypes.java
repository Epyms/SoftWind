package ua.zeros.softwind.server;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import ua.zeros.softwind.SoftWind;

public class SwDamageTypes {
    public static final ResourceKey<DamageType> MAGICAL_DEPLETION = ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "magical_depletion"));
}
