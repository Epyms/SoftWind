package ua.zeros.softwind.item;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import ua.zeros.softwind.entity.projectile.CollisionThrowableItemProjectile;
import ua.zeros.softwind.entity.projectile.ThrownRemoteDynamite;

public class RemoteDynamiteItem extends DynamiteItem {

    public RemoteDynamiteItem(Properties properties) {
        super(properties);
    }

    @Override
    public CollisionThrowableItemProjectile getProjectile(Level level, Player player) {
        return new ThrownRemoteDynamite(level, player);
    }
}
