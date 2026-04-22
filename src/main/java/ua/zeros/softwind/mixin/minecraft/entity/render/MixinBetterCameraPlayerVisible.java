package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import ua.zeros.softwind.interfaces.IBetterCamera;

@Mixin(LivingEntityRenderer.class)
public class MixinBetterCameraPlayerVisible<T extends LivingEntity>  {
    // Робить гравця прозорим коли камера занадто близько або над/під гравцем
    @ModifyVariable(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
    at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;shouldEntityAppearGlowing(Lnet/minecraft/world/entity/Entity;)Z"), ordinal = 2)
    private boolean isTransparent(boolean value, T entity) {
        if (!value && Minecraft.getInstance().gameRenderer.getMainCamera() instanceof IBetterCamera betterCamera) {
            if (betterCamera.sw$isPlayerTransparent(entity)) return true;
        }
        return value;
    }
}
