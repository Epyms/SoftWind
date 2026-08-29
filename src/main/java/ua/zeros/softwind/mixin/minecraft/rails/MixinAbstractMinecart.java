package ua.zeros.softwind.mixin.minecraft.rails;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.extensions.IForgeAbstractMinecart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.Config;

/// Збільшує максимальну швидкість вагонетки на рейках
@Mixin(AbstractMinecart.class)
public abstract class MixinAbstractMinecart extends Entity implements IForgeAbstractMinecart {
    public MixinAbstractMinecart(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "getMaxSpeed", at = @At("HEAD"), cancellable = true)
    protected void getMaxSpeed(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue((this.isInWater() ? 4.0D : Config.MINECART_MAX_SPEED.get()) / 20.0D);
    }
}
