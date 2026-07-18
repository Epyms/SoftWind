package ua.zeros.softwind.mixin.minecraft.star_render;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.IStarRender;

// Змінює розмір зірок на основі сіду світу, щоб вони були унікальні для цього світу
@Mixin(LevelRenderer.class)
public abstract class MixinStarRender implements IStarRender {

    @Unique
    private long sw$StarSeed = 10842L;

    @Shadow protected abstract void createStars();


    @Inject(method = "drawStars", at = @At("HEAD"), cancellable = true)
    private void drawStars(BufferBuilder bufferBuilder, CallbackInfoReturnable<BufferBuilder.RenderedBuffer> cir) {
        RandomSource randomsource = RandomSource.create(this.sw$StarSeed);
        bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION);

        for(int i = 0; i < 1500; ++i) {
            double x = randomsource.nextFloat() * 2.0F - 1.0F;
            double y = randomsource.nextFloat() * 2.0F - 1.0F;
            double z = randomsource.nextFloat() * 2.0F - 1.0F;
            double starSize = 0.35F + randomsource.nextFloat() * 0.1F; // випадковий розмір для зірки
            // збільшення розміру для випадкової зірки
            if (randomsource.nextInt(100) == 0) {
                starSize *= randomsource.nextInt(1, 4);
            }
            double d4 = x * x + y * y + z * z;
            if (d4 < 1.0D && d4 > 0.01D) {
                d4 = 1.0D / Math.sqrt(d4);
                x *= d4;
                y *= d4;
                z *= d4;
                double x2 = x * 100.0D;
                double y2 = y * 100.0D;
                double z2 = z * 100.0D;
                double d8 = Math.atan2(x, z);
                double d9 = Math.sin(d8);
                double d10 = Math.cos(d8);
                double d11 = Math.atan2(Math.sqrt(x * x + z * z), y);
                double d12 = Math.sin(d11);
                double d13 = Math.cos(d11);
                double d14 = randomsource.nextDouble() * Math.PI * 2.0D;
                double d15 = Math.sin(d14);
                double d16 = Math.cos(d14);

                for(int j = 0; j < 4; ++j) {
                    double d18 = (double)((j & 2) - 1) * starSize;
                    double d19 = (double)((j + 1 & 2) - 1) * starSize;
                    double d21 = d18 * d16 - d19 * d15;
                    double d22 = d19 * d16 + d18 * d15;
                    double d23 = d21 * d12 + 0.0D * d13;
                    double d24 = 0.0D * d12 - d21 * d13;
                    double d25 = d24 * d9 - d22 * d10;
                    double d26 = d22 * d9 + d24 * d10;
                    bufferBuilder.vertex(x2 + d25, y2 + d23, z2 + d26).endVertex();
                }
            }
        }

        cir.setReturnValue(bufferBuilder.end());
    }

    @Override
    public void sw$setStarSeed(long seed) {
        this.sw$StarSeed = seed;
        this.createStars();
    }

    @Inject(method = "buildClouds", at = @At("HEAD"))
    private void buildClouds(BufferBuilder p_234262_, double x, double y, double z, Vec3 pos, CallbackInfoReturnable<BufferBuilder.RenderedBuffer> cir) {
        System.out.println("buildClouds: " + x + " " + y + " " + z + " | " + pos);
    }
}
