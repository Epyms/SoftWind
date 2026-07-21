package ua.zeros.softwind.mixin.minecraft.spyglass;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpyglassItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.ISpyglassZoomPlayer;

/// Задає початковий зум для локального гравця
@Mixin(SpyglassItem.class)
public class MixinSpyglassItem {
    @Inject(method = "use", at = @At("TAIL"))
    public void use(Level level, Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        if (level.isClientSide() && player instanceof ISpyglassZoomPlayer spyglassZoomPlayer) {
            ItemStack itemstack = player.getItemInHand(interactionHand);
            if (itemstack.is(Items.SPYGLASS)) {
                CompoundTag tag = itemstack.getOrCreateTag();
                spyglassZoomPlayer.sw$setZoom(tag.contains("spyglass_zoom") ? tag.getFloat("spyglass_zoom") : 0.1F);
            }
        }
    }
}
