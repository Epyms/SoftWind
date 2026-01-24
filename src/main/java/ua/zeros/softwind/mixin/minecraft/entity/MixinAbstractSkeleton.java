package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.interfaces.SWBloodMoon;

// Зменшує точність скелетів, також збільшує точність під час Кривавого Місяця
@Mixin(AbstractSkeleton.class)
public abstract class MixinAbstractSkeleton extends Monster {
    protected MixinAbstractSkeleton(EntityType<? extends Monster> entityType, Level level) {super(entityType, level);}

    @Redirect(method = "performRangedAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/AbstractArrow;shoot(DDDFF)V"))
    public void performRangedAttack(AbstractArrow instance, double x, double y, double z, float p_36778_, float random) {
        random = (random + 9.666F) * softwind$getBloodMoonMultiplier();
        instance.shoot(x, y, z, p_36778_, random);
    }

    @Unique
    private float softwind$getBloodMoonMultiplier() {
        return this.level() instanceof SWBloodMoon iBloodMoon && iBloodMoon.softwind$isBloodMoon() ? 0 : 1;
    }
}
