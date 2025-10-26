package ua.zeros.softwind.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.NotNull;

public class SlimeJumpParticle extends TextureSheetParticle {
    private final float uo;
    private final float vo;

    public SlimeJumpParticle(ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd, SpriteSet spriteSet) {
        super(clientLevel, x, y, z, 0, 0, 0);

        this.xd *= 0.1F;
        this.yd *= 0.1F;
        this.zd *= 0.1F;
        this.xd += xd;
        this.yd += yd;
        this.zd += zd;
        this.setSpriteFromAge(spriteSet);

        this.gravity = 1.0F;
        this.quadSize /= 2.0F;
        this.uo = this.random.nextFloat() * 3.0F;
        this.vo = this.random.nextFloat() * 3.0F;
    }

    protected float getU0() { return this.sprite.getU((this.uo + 1.0F) / 4.0F * 16.0F); }
    protected float getU1() { return this.sprite.getU(this.uo / 4.0F * 16.0F); }
    protected float getV0() { return this.sprite.getV(this.vo / 4.0F * 16.0F); }
    protected float getV1() { return this.sprite.getV((this.vo + 1.0F) / 4.0F * 16.0F); }

    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) {
            this.sprites = spriteSet;
        }

        public Particle createParticle(@NotNull SimpleParticleType simpleParticleType, @NotNull ClientLevel clientLevel, double p_105849_, double p_105850_, double p_105851_, double p_105852_, double p_105853_, double p_105854_) {
            return new SlimeJumpParticle(clientLevel, p_105849_, p_105850_, p_105851_, p_105852_, p_105853_, p_105854_, this.sprites);
        }
    }

}
