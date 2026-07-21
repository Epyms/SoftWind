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
public record GeyserParticleOptions(ParticleType<GeyserParticleOptions> type, int waterBlocks) implements ParticleOptions {
    public static Codec<GeyserParticleOptions> codec(ParticleType<GeyserParticleOptions> type) {
        return RecordCodecBuilder.create(
                i -> i.group(ExtraCodecs.POSITIVE_INT.fieldOf("water_blocks").forGetter(o -> o.waterBlocks))
                        .apply(i, waterBlocks -> new GeyserParticleOptions(type, waterBlocks))
        );
    }

    public static final ParticleOptions.Deserializer<GeyserParticleOptions> DESERIALIZER = new ParticleOptions.Deserializer<>() {
        public @NotNull GeyserParticleOptions fromCommand(@NotNull ParticleType<GeyserParticleOptions> particleType, StringReader stringReader) throws CommandSyntaxException {
            stringReader.expect(' ');
            return new GeyserParticleOptions(particleType, stringReader.readInt());
        }

        public @NotNull GeyserParticleOptions fromNetwork(@NotNull ParticleType<GeyserParticleOptions> particleType, FriendlyByteBuf byteBuf) {
            return new GeyserParticleOptions(particleType, byteBuf.readInt());
        }
    };

    @Override
    public @NotNull ParticleType<GeyserParticleOptions> getType() {
        return this.type;
    }

    @Override
    public void writeToNetwork(FriendlyByteBuf byteBuf) {
        byteBuf.writeInt(this.waterBlocks);
    }

    @Override
    public @NotNull String writeToString() {
        return BuiltInRegistries.PARTICLE_TYPE.getKey(this.getType()) + " " + this.waterBlocks;
    }
}
