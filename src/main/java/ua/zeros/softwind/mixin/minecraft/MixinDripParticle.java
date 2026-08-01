package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.client.particle.DripParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/// Змінює колір частинок, що падають з плачущого обсидіану
@Mixin(DripParticle.class)
public class MixinDripParticle {
    @Redirect(method = "createObsidianTearHangParticle", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/DripParticle$DripHangParticle;setColor(FFF)V"))
    private static void createObsidianTearHangParticle(DripParticle.DripHangParticle instance, float r, float g, float b) {
        instance.setColor(0.03529F, 0.08627F, 0.4941F);
    }

    @Redirect(method = "createObsidianTearFallParticle", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/DripParticle;setColor(FFF)V"))
    private static void createObsidianTearFallParticle(DripParticle instance, float r, float g, float b) {
        instance.setColor(0.03529F, 0.08627F, 0.4941F);
    }

    @Redirect(method = "createObsidianTearLandParticle", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/DripParticle;setColor(FFF)V"))
    private static void createObsidianTearLandParticle(DripParticle instance, float r, float g, float b) {
        instance.setColor(0.03529F, 0.08627F, 0.4941F);
    }
}
