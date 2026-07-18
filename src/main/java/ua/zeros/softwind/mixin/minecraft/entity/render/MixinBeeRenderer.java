package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.model.BeeModel;
import net.minecraft.client.renderer.entity.BeeRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.world.entity.animal.Bee;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.layers.BeePrideLayer;

@Mixin(BeeRenderer.class)
public abstract class MixinBeeRenderer extends MobRenderer<Bee, BeeModel<Bee>> {
    public MixinBeeRenderer(EntityRendererProvider.Context context, BeeModel<Bee> beeModel, float p_174306_) {
        super(context, beeModel, p_174306_);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(EntityRendererProvider.Context p_173931_, CallbackInfo ci) {
        this.addLayer(new BeePrideLayer(this));
    }
}
