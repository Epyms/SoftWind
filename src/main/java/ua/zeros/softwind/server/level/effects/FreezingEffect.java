package ua.zeros.softwind.server.level.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class FreezingEffect extends MobEffect {
    public FreezingEffect(MobEffectCategory effectCategory, int color) {
        super(effectCategory, color);
    }

    @Override
    public void applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (!livingEntity.level().isClientSide() && livingEntity.canFreeze()) {
            livingEntity.setTicksFrozen(Math.min(400, livingEntity.getTicksFrozen() + 3 + amplifier));
        }
        super.applyEffectTick(livingEntity, amplifier);
    }

    // Визначає, чи повинен ефект спрацьовувати у поточному тіку.
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
