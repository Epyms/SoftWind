package ua.zeros.softwind.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.level.Level;
import ua.zeros.softwind.interfaces.IEnderMan;
import ua.zeros.softwind.server.sync.CarriedEntity;

public class EndermanLeaveLivingEntityGoal extends Goal {
    private final EnderMan enderman;

    public EndermanLeaveLivingEntityGoal(EnderMan enderMan) {
        this.enderman = enderMan;
    }

    public boolean canUse() {
        if (this.enderman instanceof IEnderMan iEnderMan && iEnderMan.softwind$getCarriedEntity().isEmpty()) {
            return false;
        } else if (!net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.enderman.level(), this.enderman)) {
            return false;
        } else {
            return this.enderman.getRandom().nextInt(reducedTickDelay(2000)) == 0;
        }
    }

    public void tick() {
        if (this.enderman instanceof IEnderMan iEnderMan && iEnderMan.softwind$getCarriedEntity().isPresent()) {
            RandomSource randomsource = this.enderman.getRandom();
            Level level = this.enderman.level();
            int i = Mth.floor(this.enderman.getX() - 1.0D + randomsource.nextDouble() * 2.0D);
            int j = Mth.floor(this.enderman.getY() + randomsource.nextDouble() * 2.0D);
            int k = Mth.floor(this.enderman.getZ() - 1.0D + randomsource.nextDouble() * 2.0D);

            CarriedEntity carriedEntity = iEnderMan.softwind$getCarriedEntity().get();
            Entity entity = carriedEntity.entityType().create((ServerLevel) level, carriedEntity.entityNbt(),(entity1) -> {
                entity1.deserializeNBT(carriedEntity.entityNbt());
                entity1.moveTo(i + 0.5F, j + 0.5F, k + 0.5F); // повторне встановлення позиції, тому що десереалізація встановлює позицію де підбирався моб
                entity1.setYRot(360 * randomsource.nextFloat());
            }, new BlockPos(i, j, k), MobSpawnType.TRIGGERED, true, true);
            if (entity != null) {
                level.addFreshEntity(entity);
                iEnderMan.softwind$setCarriedEntity(null);
            }
        }
    }
}
