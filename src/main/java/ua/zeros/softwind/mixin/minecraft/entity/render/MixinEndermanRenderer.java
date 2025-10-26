package ua.zeros.softwind.mixin.minecraft.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EndermanModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EndermanRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.entity.layers.CarriedEntityLayer;
import ua.zeros.softwind.interfaces.IEnderMan;

@Mixin(EndermanRenderer.class)
public abstract class MixinEndermanRenderer extends MobRenderer<EnderMan, EndermanModel<EnderMan>> {
    public MixinEndermanRenderer(EntityRendererProvider.Context context, EndermanModel<EnderMan> enderManEndermanModel, float p_174306_) {
        super(context, enderManEndermanModel, p_174306_);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    public void EndermanRenderer(EntityRendererProvider.Context context, CallbackInfo ci) {
        this.addLayer(new CarriedEntityLayer(this, context.getEntityRenderDispatcher()));
    }

    @Inject(method = "render(Lnet/minecraft/world/entity/monster/EnderMan;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/EnderMan;isCreepy()Z"), locals = LocalCapture.CAPTURE_FAILSOFT)
    public void render(EnderMan enderMan, float p_114340_, float p_114341_, PoseStack poseStack, MultiBufferSource multiBufferSource, int p_114344_, CallbackInfo ci, BlockState blockstate, EndermanModel<EnderMan> endermanmodel) {
        if (enderMan instanceof IEnderMan iEnderMan && iEnderMan.softwind$getCarriedEntity().isPresent()) {
            endermanmodel.carrying = true;
        }
    }
}
