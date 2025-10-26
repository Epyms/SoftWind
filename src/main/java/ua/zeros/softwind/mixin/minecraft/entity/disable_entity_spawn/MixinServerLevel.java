package ua.zeros.softwind.mixin.minecraft.entity.disable_entity_spawn;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.DisabledEntity;

// Вимикає спавн entity зі списку
@Mixin(ServerLevel.class)
public class MixinServerLevel {
    @Inject(method = "addFreshEntity", at = @At("HEAD"), cancellable = true)
    public void addFreshEntity(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (DisabledEntity.isDisabled(entity)) cir.setReturnValue(false);
    }
}
