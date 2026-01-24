package ua.zeros.softwind.mixin.minecraft.bed;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.interfaces.SWBloodMoon;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {

    @Shadow protected abstract boolean checkBedExists();

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;checkBedExists()Z"))
    public boolean checkIfBloodMoon(LivingEntity instance) {
        if (instance instanceof ServerPlayer serverPlayer && serverPlayer.level() instanceof SWBloodMoon iBloodMoon && iBloodMoon.softwind$isBloodMoon()) return false;
        return this.checkBedExists();
    }
}
