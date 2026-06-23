package ua.zeros.softwind.changer;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import java.util.Set;

public class DisabledEffects {
    private static final Set<MobEffect> DISABLED_EFFECTS = Set.of(
            MobEffects.HUNGER
    );

    public static boolean isDisabled(MobEffectInstance mobEffectInstance) {
        return DISABLED_EFFECTS.contains(mobEffectInstance.getEffect());
    }

}
