package ua.zeros.softwind.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.client.SwSoundEvents;

public class SoapBubbleParticle extends TextureSheetParticle {
    private static final int TOTAL_FRAMES = 6; // Загальна кількість кадрів, де 0 це бульбашка, а наступні це анімація лопання
    private static final int POP_FRAMES = 5; // Кількість кадрів анімації лопання бульбашки
    private final SpriteSet spriteSet;

    private SoapBubbleParticle(ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd, SpriteSet sprite) {
        super(clientLevel, x, y, z);
        this.spriteSet = sprite;
        this.setSprite(this.spriteSet.get(0, TOTAL_FRAMES));

        this.setSize(0.02F, 0.02F);
        this.quadSize *= this.random.nextFloat() * 0.6F + 0.2F;
        double spread = 0.07D; // розкид бульбашок
        this.xd = xd * 0.2D + (Math.random() * 2.0D - 1.0D) * spread;
        this.yd = yd * 0.2D + (Math.random() * 2.0D - 1.0D) * spread;
        this.zd = zd * 0.2D + (Math.random() * 2.0D - 1.0D) * spread;
        this.lifetime = (int) (30.0D / (Math.random() * 0.8D + 0.2D));
    }

    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.lifetime-- <= 0) {
            float pitch = 1.0F + this.random.nextFloat() / 10;
            this.level.playLocalSound(this.x, this.y, this.z, SwSoundEvents.SOAP_BUBBLE.get(), SoundSource.PLAYERS, 1.0F, pitch, false);
            this.remove();
        } else {
            if (!this.level.getFluidState(BlockPos.containing(this.x, this.y, this.z)).isEmpty() && this.lifetime > POP_FRAMES) {
                this.lifetime = POP_FRAMES - 1;
            }

            // Анімація лопання у кінці
            if (this.lifetime < POP_FRAMES) {
                this.setSprite(this.spriteSet.get(POP_FRAMES - this.lifetime, TOTAL_FRAMES));
            }

            this.yd += 0.002D; // піднімає бульбашку до гори з часом
            this.move(this.xd, this.yd, this.zd);
            this.xd *= 0.85F;
            this.yd *= 0.85F;
            this.zd *= 0.85F;
        }
    }

    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprite;

        public Provider(SpriteSet spriteSet) {
            this.sprite = spriteSet;
        }

        public Particle createParticle(@NotNull SimpleParticleType simpleParticleType, @NotNull ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd) {
            return new SoapBubbleParticle(clientLevel, x, y, z, xd, yd, zd, this.sprite);
        }
    }
}
