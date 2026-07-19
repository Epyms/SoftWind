package ua.zeros.softwind.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.CherryParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class LeavesParticle extends CherryParticle {
    protected LeavesParticle(ClientLevel clientLevel, double x, double y, double z, SpriteSet spriteSet) {
        super(clientLevel, x, y, z, spriteSet);
        this.setColor(1.0F, 1.0F, 1.0F);
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) {
            this.sprites = spriteSet;
        }

        public LeavesParticle createParticle(@NotNull SimpleParticleType simpleParticleType, @NotNull ClientLevel clientLevel, double x, double y, double z, double xd, double yd, double zd) {
            LeavesParticle seedParticle = new LeavesParticle(clientLevel, x, y, z, this.sprites);
            seedParticle.setAlpha(0.9F);
            seedParticle.pickSprite(this.sprites);

            // фарбування у колір листя біому
            BlockPos pos = BlockPos.containing(x, y, z);
            Holder<Biome> biomeHolder = clientLevel.getBiome(pos);
            int colorRGB = biomeHolder.value().getFoliageColor();

            float r = (float)(colorRGB >> 16 & 255) / 255.0F;
            float g = (float)(colorRGB >> 8 & 255) / 255.0F;
            float b = (float)(colorRGB & 255) / 255.0F;
            seedParticle.setColor(r, g, b);

            return seedParticle;
        }
    }
}
