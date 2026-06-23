package ua.zeros.softwind.entity.monster;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.entity.animal.Duck;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class NightmareDuck extends Duck {

    public NightmareDuck(EntityType<? extends NightmareDuck> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public @NotNull SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevel, DifficultyInstance p_146747_, MobSpawnType p_146748_, @Nullable SpawnGroupData p_146749_, @Nullable CompoundTag p_146750_) {
        SpawnGroupData result = super.finalizeSpawn(serverLevel, p_146747_, p_146748_, p_146749_, p_146750_);

        // пізній спавн зомбі вершники, щоб качка змогла попередньо нормально додатися у світ
        MinecraftServer minecraftServer = serverLevel.getServer();
        if (minecraftServer != null) {
            minecraftServer.tell(
                new TickTask(minecraftServer.getTickCount(), () -> {
                    ZombieVillager zombie = EntityType.ZOMBIE_VILLAGER.create((Level) serverLevel);
                    if (zombie != null) {
                        zombie.setBaby(true);
                        zombie.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                        zombie.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(this.blockPosition()), MobSpawnType.JOCKEY, null, null);
                        zombie.setItemInHand(InteractionHand.MAIN_HAND, Items.TRIDENT.getDefaultInstance());
                        serverLevel.addFreshEntity(zombie);

                        zombie.startRiding(this, true);
                        this.setDuckJockey(true);

                        System.out.println(this.position());
                    }
                })
            );
        }

        return result;
    }
}
