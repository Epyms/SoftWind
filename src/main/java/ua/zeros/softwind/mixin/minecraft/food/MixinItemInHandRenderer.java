package ua.zeros.softwind.mixin.minecraft.food;

import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/// Вимикає анімацію поїдання їжі
@Mixin(ItemInHandRenderer.class)
public class MixinItemInHandRenderer {
    @Redirect(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getUseAnimation()Lnet/minecraft/world/item/UseAnim;"))
    private UseAnim renderArmWithItem(ItemStack instance) {
        UseAnim useAnim = instance.getUseAnimation();
        return useAnim == UseAnim.EAT ? UseAnim.NONE : useAnim;
    }
}
