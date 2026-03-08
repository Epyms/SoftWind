package ua.zeros.softwind.mixin.minecraft.changer.disable_entity_spawn;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.DisabledEntity;

// Вимикає спавн entity, у тому числі й при генерації світу
@Mixin(PersistentEntitySectionManager.class)
public class MixinPersistentEntitySectionManager<T extends EntityAccess> {
    @Inject(method = "addEntityWithoutEvent", at = @At("HEAD"), cancellable = true, remap = false)
    private void addEntityWithoutEvent(T entity, boolean p_157540_, CallbackInfoReturnable<Boolean> cir) {
        if ( entity instanceof Giant) System.out.println("GIANT");
        if (DisabledEntity.isDisabled((Entity) entity)) cir.setReturnValue(false);
    }
}
