package ua.zeros.softwind.client;

import com.mojang.serialization.Codec;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.client.particle.geyser.GeyserBaseParticleOptions;
import ua.zeros.softwind.client.particle.geyser.GeyserParticleOptions;

import java.util.function.Function;

@SuppressWarnings("deprecation")
public class SwParticleType {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, SoftWind.MODID);
    public static final RegistryObject<SimpleParticleType> SLIME_JUMP = PARTICLES.register("slime_jump", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> NETHER_PORTAL = PARTICLES.register("nether_portal", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DANDELION_SEED = PARTICLES.register("dandelion_seed", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PALE_LEAVES = PARTICLES.register("pale_leaves", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> FAN_WIND = PARTICLES.register("fan_wind", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SOAP_BUBBLE = PARTICLES.register("soap_bubble", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> SULFUR_BUBBLES = PARTICLES.register("sulfur_bubbles", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> NOXIOUS_GAS = PARTICLES.register("noxious_gas", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> NOXIOUS_GAS_CLOUD = PARTICLES.register("noxious_gas_cloud", () -> new SimpleParticleType(false));
    public static final RegistryObject<ParticleType<GeyserParticleOptions>> GEYSER = register("geyser", true, GeyserParticleOptions.DESERIALIZER, GeyserParticleOptions::codec);
    public static final RegistryObject<ParticleType<GeyserBaseParticleOptions>> GEYSER_BASE = register("geyser_base", true, GeyserBaseParticleOptions.DESERIALIZER, GeyserBaseParticleOptions::codec);
    public static final RegistryObject<ParticleType<GeyserBaseParticleOptions>> GEYSER_POOF = register("geyser_poof", true, GeyserBaseParticleOptions.DESERIALIZER, GeyserBaseParticleOptions::codec);
    public static final RegistryObject<ParticleType<GeyserParticleOptions>> GEYSER_PLUME = register("geyser_plume", true, GeyserParticleOptions.DESERIALIZER, GeyserParticleOptions::codec);

    private static <T extends ParticleOptions> RegistryObject<ParticleType<T>> register(String id, boolean overrideLimiter, ParticleOptions.Deserializer<T> deserializer, final Function<ParticleType<T>, Codec<T>> codecFunction) {
        return PARTICLES.register(id, () -> new ParticleType<>(overrideLimiter, deserializer) {
            @Override public @NotNull Codec<T> codec() {
                return codecFunction.apply(this);
            }
        });
    }
}
