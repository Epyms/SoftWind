package ua.zeros.softwind.changer.mobs.model.vanilla.illager;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.world.entity.monster.AbstractIllager;

@SuppressWarnings("NullableProblems")
public abstract class ModIllagerRenderer <T extends AbstractIllager> extends MobRenderer<T, ModIllagerModel<T>> {
    protected ModIllagerRenderer(EntityRendererProvider.Context p_174182_, ModIllagerModel<T> p_174183_, float p_174184_) {
        super(p_174182_, p_174183_, p_174184_);
        this.addLayer(new CustomHeadLayer<>(this, p_174182_.getModelSet(), p_174182_.getItemInHandRenderer()));
    }

    protected void scale(T p_114919_, PoseStack p_114920_, float p_114921_) {
        p_114920_.scale(0.9375F, 0.9375F, 0.9375F);
    }
}
