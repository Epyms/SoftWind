package ua.zeros.softwind.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class DandelionSeedParticle extends TextureSheetParticle  {
    private final float swayXPhase;
    private final float swayZPhase;

    protected DandelionSeedParticle(ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd, SpriteSet spriteSet) {
        super(clientLevel, x, y, z, xd, yd, zd);

        float speedMultiplier = this.random.nextFloat() * 0.5F;
        this.xd = xd * speedMultiplier;
        this.yd = yd * speedMultiplier;
        this.zd = zd * speedMultiplier;

        this.gravity = 0.05F;
        this.friction = 0.78F; // Тертя

        // Час життя частинки
        this.lifetime = 100 + this.random.nextInt(60);

        this.setSpriteFromAge(spriteSet);
        this.quadSize /= 2.0F;

        // Генеруємо випадкову початкову фазу (від 0 до 2*PI) для унікального руху
        this.swayXPhase = this.random.nextFloat() * ((float)Math.PI * 2F);
        this.swayZPhase = this.random.nextFloat() * ((float)Math.PI * 2F);
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.removed) {
            // Час життя, що переведений у радіани для синуса.
            // Множник 0.15F регулює швидкість гойдання (менше = повільніше, більше = швидше)
            float angle = (float)this.age * 0.15F;

            // Рахуємо силу погойдування.
            // 0.01F — це амплітуда (наскільки сильно її кидає вбік).
            float swayX = Mth.sin(angle + this.swayXPhase) * 0.01F;
            float swayZ = Mth.cos(angle + this.swayZPhase) * 0.01F;

            // Додаємо погойдування до поточної швидкості
            this.xd += swayX;
            this.zd += swayZ;
        }
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) {
            this.sprites = spriteSet;
        }

        public Particle createParticle(@NotNull SimpleParticleType simpleParticleType, @NotNull ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd) {
            DandelionSeedParticle seedParticle = new DandelionSeedParticle(clientLevel, x, y, z, xd, yd, zd, this.sprites);
            seedParticle.setAlpha(0.9F);
            seedParticle.pickSprite(this.sprites);
            return seedParticle;
        }
    }
}
