package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.layers.BackpackLayer;
import ua.zeros.softwind.entity.layers.HatLayer;

@Mixin(PlayerRenderer.class)
public abstract class MixinPlayerRenderer  extends LivingEntityRenderer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    @SuppressWarnings("DataFlowIssue") public MixinPlayerRenderer() { super(null, null, 0); }

    @Inject(method = "<init>", at = @At("RETURN"))
    protected void AbstractZombieRenderer(EntityRendererProvider.Context context, boolean p_174558_, CallbackInfo ci) {
        this.addLayer(new BackpackLayer(this, context));
        this.addLayer(new HatLayer<>(this, context.getModelSet()));
    }
}
