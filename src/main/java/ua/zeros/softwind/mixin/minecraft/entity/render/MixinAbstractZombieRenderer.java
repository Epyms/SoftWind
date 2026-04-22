package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.layers.HatLayer;
import ua.zeros.softwind.entity.layers.ItemInZombieHandLayer;

// Додає шар ItemInZombieHandLayer рендеру дверей як щита перед зомбі
@Mixin(AbstractZombieRenderer.class)
public abstract class MixinAbstractZombieRenderer<T extends Mob, M extends HumanoidModel<T>> extends MobRenderer<T, M> {
    public MixinAbstractZombieRenderer(EntityRendererProvider.Context context, M p_174305_, float p_174306_) { super(context, p_174305_, p_174306_); }

    @Inject(method = "<init>", at = @At("RETURN"))
    protected void AbstractZombieRenderer(EntityRendererProvider.Context context, ZombieModel<?> p_173911_, ZombieModel<?> p_173912_, ZombieModel<?> p_173913_, CallbackInfo ci) {
        this.addLayer(new ItemInZombieHandLayer<>(this, context)); // рендер дверей як щита
        this.addLayer(new HatLayer<>(this, context.getModelSet())); // рендер шапочки селян
        // Видаляє стандартний рендер предметів у руках
        this.layers.removeIf((renderLayer) -> renderLayer instanceof ItemInHandLayer<T,M>);
    }
}
