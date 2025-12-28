package ua.zeros.softwind.entity.ai;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.EnderMan;
import ua.zeros.softwind.interfaces.IEnderMan;
import ua.zeros.softwind.server.ModTags;

import java.util.List;

public class EndermanTakeLivingEntityGoal extends Goal {
    private final EnderMan enderman;

    public EndermanTakeLivingEntityGoal(EnderMan enderMan) {
        this.enderman = enderMan;
    }

    public boolean canUse() {
        if (this.enderman.getCarriedBlock() != null || (this.enderman instanceof IEnderMan iEnderMan && iEnderMan.softwind$getCarriedEntity().isPresent())) {
            return false;
        } else if (!net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.enderman.level(), this.enderman)) {
            return false;
        } else {
            return this.enderman.getRandom().nextInt(reducedTickDelay(200)) == 0;
        }
    }

    public void tick() {
        List<LivingEntity> list = this.enderman.level().getEntitiesOfClass(LivingEntity.class, this.enderman.getBoundingBox().inflate(1),
                (livingEntity) -> !this.enderman.equals(livingEntity) && !livingEntity.hasCustomName() && livingEntity.getType().is(ModTags.ENDERMAN_CAN_TAKE));

        if (!list.isEmpty() && this.enderman instanceof IEnderMan iEnderMan) {
            LivingEntity livingEntity = list.get(list.size() == 1 ? 0 : this.enderman.getRandom().nextInt(0, list.size()));
            iEnderMan.softwind$setCarriedEntity(livingEntity);
            livingEntity.remove(Entity.RemovalReason.DISCARDED);
        }
    }
}
