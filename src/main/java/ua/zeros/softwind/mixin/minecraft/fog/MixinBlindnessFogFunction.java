package ua.zeros.softwind.mixin.minecraft.fog;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;

// Змінює відстань початку туману, для плавного переходу на нормальний туман з ефекту
@Mixin(targets = "net/minecraft/client/renderer/FogRenderer$BlindnessFogFunction")
public class MixinBlindnessFogFunction {
    // Використовується анотація @Coerce для автоматичного приведення типу тому, що FogRenderer.FogData приватний клас, отримується доступ до нього за допомогою FogDataAccessor
    @Inject(method = "setupFog", at = @At("HEAD"), cancellable = true)
    public void setupFog(@Coerce Object fogData, LivingEntity livingEntity, MobEffectInstance mobEffectInstance, float renderDistance, float p_234185_, CallbackInfo ci) {
        if (fogData instanceof FogDataAccessor fogDataAccessor) {
            float f = mobEffectInstance.isInfiniteDuration() ? 5.0F : Mth.lerp(Math.min(1.0F, (float)mobEffectInstance.getDuration() / 20.0F), renderDistance + Config.FOG_END.get().floatValue(), 5.0F);
            fogDataAccessor.setStart(0 + Config.FOG_START.get().floatValue());
            fogDataAccessor.setEnd(f);
            ci.cancel();
        }
    }
}
