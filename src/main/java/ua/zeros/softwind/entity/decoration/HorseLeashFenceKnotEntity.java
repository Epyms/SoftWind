package ua.zeros.softwind.entity.decoration;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.ModEntityType;

import java.util.List;

public class HorseLeashFenceKnotEntity extends LeashFenceKnotEntity {

    public HorseLeashFenceKnotEntity(EntityType<? extends HorseLeashFenceKnotEntity> entityType, Level level) {
        super(entityType, level);
    }

    public HorseLeashFenceKnotEntity(Level level, BlockPos pos) {
        this(ModEntityType.HORSE_LEASH_FENCE_KNOT.get(), level);
        this.setPos(pos.getX(), pos.getY(), pos.getZ());
    }

//    public HorseLeashFenceKnotEntity(Level level, BlockPos blockPos) {
//        super(level, blockPos);
//    }

    @Override
    public @NotNull InteractionResult interact(@NotNull Player player, @NotNull InteractionHand interactionHand) {
        if (this.level().isClientSide) {
            return InteractionResult.SUCCESS;
        } else {
            boolean flag = false;
            List<Mob> list = this.level().getEntitiesOfClass(Mob.class, new AABB(this.getX() - 7.0D, this.getY() - 7.0D, this.getZ() - 7.0D, this.getX() + 7.0D, this.getY() + 7.0D, this.getZ() + 7.0D));

            for(Mob mob : list) {
                if (mob.getLeashHolder() == player) {
                    mob.setLeashedTo(this, true);
                    flag = true;
                }
            }

            if (flag) {
                this.gameEvent(GameEvent.BLOCK_ATTACH, player);
            } else {
                this.discard();
            }

            return InteractionResult.CONSUME;
        }
    }

    public static @NotNull HorseLeashFenceKnotEntity getOrCreateKnot(Level level, BlockPos blockPos) {
        int x = blockPos.getX();
        int y = blockPos.getY();
        int z = blockPos.getZ();

        for(HorseLeashFenceKnotEntity leashFenceEntity : level.getEntitiesOfClass(HorseLeashFenceKnotEntity.class, new AABB((double)x - 1.0D, (double)y - 1.0D, (double)z - 1.0D, (double)x + 1.0D, (double)y + 1.0D, (double)z + 1.0D))) {
            if (leashFenceEntity.getPos().equals(blockPos)) {
                return leashFenceEntity;
            }
        }

        HorseLeashFenceKnotEntity leashFenceEntity = new HorseLeashFenceKnotEntity(level, blockPos);
        level.addFreshEntity(leashFenceEntity);
        return leashFenceEntity;
    }

    public static InteractionResult bindPlayerMobs(Player player, Level level, BlockPos blockPos) {
        HorseLeashFenceKnotEntity leashFenceEntity = null;
        boolean flag = false;
        int x = blockPos.getX();
        int y = blockPos.getY();
        int z = blockPos.getZ();

        for(Mob mob : level.getEntitiesOfClass(Mob.class, new AABB((double)x - 7.0D, (double)y - 7.0D, (double)z - 7.0D, (double)x + 7.0D, (double)y + 7.0D, (double)z + 7.0D))) {
            if (mob.getLeashHolder() == player) {
                if (leashFenceEntity == null) {
                    leashFenceEntity = HorseLeashFenceKnotEntity.getOrCreateKnot(level, blockPos);
                    leashFenceEntity.playPlacementSound();
                }

                mob.setLeashedTo(leashFenceEntity, true);
                flag = true;
            }
        }

        if (flag) {
            level.gameEvent(GameEvent.BLOCK_ATTACH, blockPos, GameEvent.Context.of(player));
        }

        return flag ? InteractionResult.SUCCESS : InteractionResult.PASS;
    }
}
