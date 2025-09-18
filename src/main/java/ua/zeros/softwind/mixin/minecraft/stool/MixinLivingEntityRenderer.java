package ua.zeros.softwind.mixin.minecraft.stool;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ua.zeros.softwind.interfaces.ISitting;

// Додає додаткову перевірку чи сидить гравець на пуфіку, для відображення сидячої пози
@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer<T extends LivingEntity> extends EntityRenderer<T> {

    protected MixinLivingEntityRenderer(EntityRendererProvider.Context context) { super(context); }

    @ModifyVariable(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At("STORE"))
    public boolean modifySitting(boolean value, T entity) {
        return entity instanceof ISitting iSitting ? iSitting.softwind$isSitting() || value : value;
    }
}
