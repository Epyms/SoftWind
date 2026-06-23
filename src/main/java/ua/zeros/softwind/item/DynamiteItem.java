package ua.zeros.softwind.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.projectile.CollisionThrowableItemProjectile;
import ua.zeros.softwind.entity.projectile.ThrownDynamite;

public class DynamiteItem extends Item {

    public DynamiteItem(Properties properties) {
        super(properties);
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EGG_THROW, SoundSource.PLAYERS, 0.2F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        if (!level.isClientSide) {
            CollisionThrowableItemProjectile thrownDynamite = this.getProjectile(level, player);
            thrownDynamite.setItem(itemstack);
            thrownDynamite.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 0.75F, 10.0F);
            level.addFreshEntity(thrownDynamite);
            level.playSound(null, thrownDynamite, SoundEvents.TNT_PRIMED, SoundSource.PLAYERS, 1.0F, 1.0F);
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild) {
            itemstack.shrink(1);
        }

        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    public CollisionThrowableItemProjectile getProjectile(Level level, Player player) {
        return new ThrownDynamite(level, player);
    }
}
