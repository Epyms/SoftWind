package ua.zeros.softwind.mixin.minecraft.combat;

import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ToolAction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Вимикає удар по плющі для всіх мечей
@Mixin(Player.class)
public abstract class MixinPlayer extends LivingEntity {

    @Shadow
    public abstract void awardStat(Stat<?> p_36247_);

    protected MixinPlayer(EntityType<? extends LivingEntity> entityType, Level level) { super(entityType, level); }

    @Redirect(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;canPerformAction(Lnet/minecraftforge/common/ToolAction;)Z"))
    public boolean canPerformAction(ItemStack instance, ToolAction toolAction) {
        return false;
    }

    // Прибирає перевірку на шкоду > 3, щоб завжди наносилася шкода мечу чи щиту
    @Inject(method = "hurtCurrentlyUsedShield", at = @At("HEAD"), cancellable = true)
    protected void hurtCurrentlyUsedShield(float damage, CallbackInfo ci) {
        if (this.useItem.canPerformAction(net.minecraftforge.common.ToolActions.SHIELD_BLOCK)) {
            if (!this.level().isClientSide) {
                this.awardStat(Stats.ITEM_USED.get(this.useItem.getItem()));
            }

            if (damage > 0.0F) { // Змінено тільки цю умову
                int i = 1 + Mth.floor(damage);
                InteractionHand interactionhand = this.getUsedItemHand();
                // FORGE: cache this.useItem -- if this.stopUsingItem() is called, it will be set to ItemStack.EMPTY
                ItemStack currentItem = this.useItem;
                this.useItem.hurtAndBreak(i, this, (p_219739_) -> {
                    p_219739_.broadcastBreakEvent(interactionhand);
                    net.minecraftforge.event.ForgeEventFactory.onPlayerDestroyItem((Player) (Object)this, this.useItem, interactionhand);
                    if (this.useItem == currentItem) stopUsingItem(); // Forge: fix MC-168573
                });
                // FORGE: use cached item since this.useItem could be ItemStack.EMPTY
                if (currentItem.isEmpty()) {
                    if (interactionhand == InteractionHand.MAIN_HAND) {
                        this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                    } else {
                        this.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY);
                    }

                    this.useItem = ItemStack.EMPTY;
//                    this.playSound(SoundEvents.SHIELD_BREAK, 0.8F, 0.8F + this.level().random.nextFloat() * 0.4F);
                }
            }
        }

        ci.cancel();
    }
}
