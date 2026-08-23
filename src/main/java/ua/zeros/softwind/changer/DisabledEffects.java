package ua.zeros.softwind.changer;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import ua.zeros.softwind.changer.data_config.DataLoader;

import java.util.HashSet;
import java.util.Set;

public class DisabledEffects {
    private static final Set<MobEffect> DISABLED_EFFECTS = new HashSet<>();

    private static void addAll() {
        Set<MobEffect> disabledEffects = Set.of(
                MobEffects.HUNGER
        );

        DISABLED_EFFECTS.addAll(disabledEffects);
        DataLoader.addAllDisabledEffects(DISABLED_EFFECTS);
    }

    static {
        addAll();
    }

    public static boolean isDisabled(MobEffectInstance mobEffectInstance) {
        return DISABLED_EFFECTS.contains(mobEffectInstance.getEffect());
    }

}
