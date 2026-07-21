package ua.zeros.softwind.client.particle.geyser;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.ExtraCodecs;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("deprecation")
public record GeyserBaseParticleOptions(ParticleType<GeyserBaseParticleOptions> type, int waterBlocks, float burstImpulseBase) implements ParticleOptions {
    public static Codec<GeyserBaseParticleOptions> codec(ParticleType<GeyserBaseParticleOptions> type) {
        return RecordCodecBuilder.create(
                i -> i.group(
                                ExtraCodecs.POSITIVE_INT.fieldOf("water_blocks").forGetter(o -> o.waterBlocks),
                                Codec.FLOAT.fieldOf("burst_impulse_base").forGetter(o -> o.burstImpulseBase)
                        )
                        .apply(i, (waterBlocks, burstImpulseBase) -> new GeyserBaseParticleOptions(type, waterBlocks, burstImpulseBase))
        );
    }

    public static final ParticleOptions.Deserializer<GeyserBaseParticleOptions> DESERIALIZER = new ParticleOptions.Deserializer<>() {
        public @NotNull GeyserBaseParticleOptions fromCommand(@NotNull ParticleType<GeyserBaseParticleOptions> particleType, StringReader stringReader) throws CommandSyntaxException {
            stringReader.expect(' ');
            int waterBlocks = stringReader.readInt();
            stringReader.expect(' ');
            float burstImpulseBase = stringReader.readFloat();
            return new GeyserBaseParticleOptions(particleType, waterBlocks, burstImpulseBase);
        }

        public @NotNull GeyserBaseParticleOptions fromNetwork(@NotNull ParticleType<GeyserBaseParticleOptions> particleType, FriendlyByteBuf byteBuf) {
            return new GeyserBaseParticleOptions(particleType, byteBuf.readInt(), byteBuf.readFloat());
        }
    };


    @Override
    public @NotNull ParticleType<GeyserBaseParticleOptions> getType() {
        return this.type;
    }

    @Override
    public void writeToNetwork(FriendlyByteBuf byteBuf) {
        byteBuf.writeInt(this.waterBlocks);
        byteBuf.writeFloat(this.burstImpulseBase);
    }

    @Override
    public @NotNull String writeToString() {
        return BuiltInRegistries.PARTICLE_TYPE.getKey(this.getType()) + " " + this.waterBlocks + "  " + this.burstImpulseBase;
    }
}
