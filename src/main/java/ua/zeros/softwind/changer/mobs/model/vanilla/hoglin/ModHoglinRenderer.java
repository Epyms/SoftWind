package ua.zeros.softwind.changer.mobs.model.vanilla.hoglin;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.hoglin.Hoglin;

@SuppressWarnings("NullableProblems")
public class ModHoglinRenderer extends MobRenderer<Hoglin, ModHoglinModel<Hoglin>>  {

    private static final ResourceLocation HOGLIN_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/hoglin/hoglin.png");

    public ModHoglinRenderer(EntityRendererProvider.Context p_174165_) {
        super(p_174165_, new ModHoglinModel<>(p_174165_.bakeLayer(ModelLayers.HOGLIN)), 0.7F);
    }

    public ResourceLocation getTextureLocation(Hoglin p_114862_) {
        return HOGLIN_LOCATION;
    }

    protected boolean isShaking(Hoglin p_114864_) {
        return super.isShaking(p_114864_) || p_114864_.isConverting();
    }
}
