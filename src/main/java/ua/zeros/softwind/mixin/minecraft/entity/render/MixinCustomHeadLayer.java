package ua.zeros.softwind.mixin.minecraft.entity.render;


import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.item.HatItem;

// Вимикає рендер предмета на голові, якщо це селянська шапочка
@Mixin(CustomHeadLayer.class)
public class MixinCustomHeadLayer {
    @Redirect(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"))
    public boolean render(ItemStack itemStack) {
        return itemStack.isEmpty() || itemStack.getItem() instanceof HatItem;
    }
}
