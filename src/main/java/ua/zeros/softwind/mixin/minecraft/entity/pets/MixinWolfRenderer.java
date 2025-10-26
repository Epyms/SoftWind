package ua.zeros.softwind.mixin.minecraft.entity.pets;

import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.mobs.model.vanilla.wolf.WolfArmorCollarLayer;
import ua.zeros.softwind.enums.WolfVariant;
import ua.zeros.softwind.interfaces.IWolf;
import ua.zeros.softwind.changer.mobs.model.vanilla.wolf.WolfArmorLayer;

@Mixin(WolfRenderer.class)
public abstract class MixinWolfRenderer extends MobRenderer<Wolf, WolfModel<Wolf>> {
    public MixinWolfRenderer(EntityRendererProvider.Context context, WolfModel<Wolf> wolfWolfModel, float p_174306_) { super(context, wolfWolfModel, p_174306_); }

    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/WolfRenderer;addLayer(Lnet/minecraft/client/renderer/entity/layers/RenderLayer;)Z"))
    private boolean init(WolfRenderer instance, RenderLayer<Wolf, WolfModel<Wolf>> renderLayer, EntityRendererProvider.Context context) {
        this.addLayer(new WolfArmorLayer(this, context.getModelSet()));
        this.addLayer(new WolfArmorCollarLayer(this, context.getModelSet()));
        return false;
    }

    @Inject(method = "getTextureLocation(Lnet/minecraft/world/entity/animal/Wolf;)Lnet/minecraft/resources/ResourceLocation;", at = @At("HEAD"), cancellable = true)
    public void getTextureLocation(Wolf wolf, CallbackInfoReturnable<ResourceLocation> cir) {
        WolfVariant wolfVariant = ((IWolf) wolf).softwind$getSkinVariant();
        if (wolf.isTame()) {
            cir.setReturnValue(wolfVariant.getTextureLocationTame());
        } else {
            cir.setReturnValue(wolf.isAngry() ? wolfVariant.getTextureLocationAngry() : wolfVariant.getTextureLocation());
        }
    }
}
