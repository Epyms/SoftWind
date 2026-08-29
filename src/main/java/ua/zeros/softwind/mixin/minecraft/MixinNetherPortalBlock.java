package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.NetherPortalBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.client.ModParticleType;

// Змінює тип частинки яка спавниться біля порталу, для зміни кольору частинки під колір порталу
@Mixin(NetherPortalBlock.class)
public class MixinNetherPortalBlock {
    @Redirect(method = "animateTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    public void animateTick(Level instance, ParticleOptions p_46631_, double p_46632_, double p_46633_, double p_46634_, double p_46635_, double p_46636_, double p_46637_) {
        instance.addParticle(Config.CUSTOM_NETHER_PORTAL_PARTICLE.get() ? ModParticleType.NETHER_PORTAL.get() : ParticleTypes.PORTAL, p_46632_, p_46633_, p_46634_, p_46635_, p_46636_, p_46637_);
    }
}
