package ua.zeros.softwind.mixin.minecraft.compas;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.tags.SwTags;

// Зберігає компас відновлення в інвентарі після смерті, якщо інвентар не був збережений до цього
@Mixin(ServerPlayer.class)
public abstract class MixinServerPlayer extends Player {
    @SuppressWarnings("DataFlowIssue") public MixinServerPlayer() { super(null, null, 0F, null); }

    @Inject(method = "restoreFrom", at = @At("TAIL"))
    public void restoreFrom(ServerPlayer serverPlayer, boolean fullRestore, CallbackInfo ci) {
        if (!fullRestore || !(this.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY) || serverPlayer.isSpectator())) {
            Inventory oldInventory = serverPlayer.getInventory();
            Inventory inventory = this.getInventory();

            for (int i = 0; i < oldInventory.getContainerSize(); ++i) {
                ItemStack itemStack = oldInventory.getItem(i);
                if (itemStack.is(SwTags.KEEP_AFTER_DEATH) && inventory.getItem(i).isEmpty()) {
                    inventory.setItem(i, itemStack);
                }
            }
        }
    }
}
