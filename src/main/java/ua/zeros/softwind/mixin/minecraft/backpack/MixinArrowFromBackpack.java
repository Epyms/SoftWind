package ua.zeros.softwind.mixin.minecraft.backpack;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;
import ua.zeros.softwind.server.container.BackpackContainer;

import java.util.function.Predicate;

@Mixin(Player.class)
public abstract class MixinArrowFromBackpack extends LivingEntity {
    protected MixinArrowFromBackpack(EntityType<? extends LivingEntity> p_20966_, Level p_20967_) {
        super(p_20966_, p_20967_);
    }

    @Inject(method = "getProjectile", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ProjectileWeaponItem;getAllSupportedProjectiles()Ljava/util/function/Predicate;"), locals = LocalCapture.CAPTURE_FAILSOFT, cancellable = true)
    public void getProjectile(ItemStack itemStack, CallbackInfoReturnable<ItemStack> cir, Predicate<ItemStack> predicate, ItemStack itemstack) {
        Player player = (Player)(Object)this;
        if (player instanceof IPlayerBackpackInventory iPlayerBackpackInventory) {
            BackpackContainer backpackContainer = iPlayerBackpackInventory.sw$getBackpackContainer();
            if (backpackContainer != null) {
                for(int i = 0; i < backpackContainer.getContainerSize(); ++i) {
                    ItemStack stack = backpackContainer.getItem(i);
                    if (predicate.test(stack)) {
                        cir.setReturnValue(ForgeHooks.getProjectile(player, itemStack, stack));
                        return;
                    }
                }
            }
        }
    }
}
