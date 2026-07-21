package ua.zeros.softwind.client.particle.geyser;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BaseAshSmokeParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.util.RandomSource;

public class GeyserBaseParticle extends BaseAshSmokeParticle {
    public GeyserBaseParticle(ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, int waterBlocks, float burstImpulseBase, SpriteSet sprites) {
        super(level, x, y, z,
                burstImpulseBase + 0.25F * waterBlocks, // burstImpulse
                burstImpulseBase + 0.25F * waterBlocks, // burstImpulse
                burstImpulseBase + 0.25F * waterBlocks, // burstImpulse
                xAux, yAux, zAux,
                3.0F + 0.125F * waterBlocks, // size
                sprites, 0.0F, 0, 0.0F, true);

        this.friction = 0.725F;
        this.rCol = 1.0F;
        this.gCol = 1.0F;
        this.bCol = 1.0F;
        this.yd = Math.abs(this.yd);
        float lifetimeFactor = 0.8F + 0.2F * level.getRandom().nextFloat();
        this.lifetime = (int)(25.0F * lifetimeFactor);
    }

    public static class Provider implements ParticleProvider<GeyserBaseParticleOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(GeyserBaseParticleOptions options, ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux) {
            RandomSource random = level.getRandom();
            double randomX = x + (random.nextFloat() - 0.5F) * 0.5F;
            double randomY = y + (random.nextFloat() - 0.5F) * 0.5F + 0.2F;
            double randomZ = z + (random.nextFloat() - 0.5F) * 0.5F;
            return new GeyserBaseParticle(level, randomX, randomY, randomZ, xAux, yAux, zAux, options.waterBlocks(), options.burstImpulseBase(), this.sprites);
        }
    }
}
