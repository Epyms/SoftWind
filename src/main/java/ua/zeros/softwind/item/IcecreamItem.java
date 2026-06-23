package ua.zeros.softwind.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.server.ModMobEffects;

public class IcecreamItem extends Item {

    public IcecreamItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack itemStack, Level level, @NotNull LivingEntity livingEntity) {
        if (!level.isClientSide()) {
            if (livingEntity.isOnFire()) {
                livingEntity.extinguishFire();
            }

            MobEffectInstance mobEffect = livingEntity.getEffect(ModMobEffects.FREEZING.get());
            int duration = mobEffect != null ? mobEffect.getDuration() + 80 : 120;
            livingEntity.addEffect( new MobEffectInstance(ModMobEffects.FREEZING.get(), Math.min(1100, duration), duration > 250 ? duration / 120 : 0, false, false, true));
        }
        return super.finishUsingItem(itemStack, level, livingEntity);
    }
}
