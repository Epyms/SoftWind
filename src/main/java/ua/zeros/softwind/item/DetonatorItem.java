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
import ua.zeros.softwind.entity.projectile.ThrownRemoteDynamite;

public class DetonatorItem extends Item {

    public DetonatorItem(Properties properties) {
        super(properties);
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);

        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_BUTTON_CLICK_ON, SoundSource.PLAYERS, 0.2F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        if (!level.isClientSide) {
            level.getEntitiesOfClass(ThrownRemoteDynamite.class, player.getBoundingBox().inflate(20.0D)).forEach((entity) -> {
                if  (entity.getOwner() == player) entity.explode();
            });
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }
}
