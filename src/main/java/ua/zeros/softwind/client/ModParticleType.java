package ua.zeros.softwind.client;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

public class ModParticleType {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, SoftWind.MODID);
    public static final RegistryObject<SimpleParticleType> SLIME_JUMP = PARTICLES.register("slime_jump", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NETHER_PORTAL = PARTICLES.register("nether_portal", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DANDELION_SEED = PARTICLES.register("dandelion_seed", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PALE_LEAVES = PARTICLES.register("pale_leaves", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> FAN_WIND = PARTICLES.register("fan_wind", () -> new SimpleParticleType(true));
}
