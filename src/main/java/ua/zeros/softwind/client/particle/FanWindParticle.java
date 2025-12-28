package ua.zeros.softwind.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.Config;

public class FanWindParticle extends TextureSheetParticle {
    FanWindParticle(ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd) {
        super(clientLevel, x, y, z);

        this.quadSize = 0.075F * (this.random.nextFloat() * 0.2F + 0.5F);
        this.lifetime = (int)(Math.random() * 10.0D) + 19 + Config.INT_1.get();

        this.gravity = 3.0E-6F;
        this.xd = xd;
        this.yd = yd;
        this.zd = zd;

        this.rCol = 0.67F;
        this.gCol = 0.71F;
        this.bCol = 0.74F;
    }

    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ < this.lifetime && !(this.alpha <= 0.0F)) {
            this.xd += this.random.nextFloat() / 5000.0F * (float)(this.random.nextBoolean() ? 1 : -1);
            this.zd += this.random.nextFloat() / 5000.0F * (float)(this.random.nextBoolean() ? 1 : -1);
            this.yd -= this.gravity;
            this.move(this.xd, this.yd, this.zd);
            if (this.age >= this.lifetime - 60 && this.alpha > 0.01F) {
                this.alpha -= 0.015F;
            }

        } else {
            this.remove();
        }
    }

    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) {
            this.sprites = spriteSet;
        }

        public Particle createParticle(@NotNull SimpleParticleType simpleParticleType, @NotNull ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd) {
            FanWindParticle fanWindParticle = new FanWindParticle(clientLevel, x, y, z, xd, yd, zd);
            fanWindParticle.setAlpha(0.9F);
            fanWindParticle.pickSprite(this.sprites);
            return fanWindParticle;
        }
    }
}
