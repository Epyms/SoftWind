package ua.zeros.softwind.changer.mobs.model.vanilla.zoglin;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zoglin;
import ua.zeros.softwind.changer.mobs.model.vanilla.hoglin.ModHoglinModel;

@SuppressWarnings("NullableProblems")
public class ModZoglinRenderer extends MobRenderer<Zoglin, ModHoglinModel<Zoglin>> {
    private static final ResourceLocation ZOGLIN_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/hoglin/zoglin.png");

    public ModZoglinRenderer(EntityRendererProvider.Context p_174454_) {
        super(p_174454_, new ModHoglinModel<>(p_174454_.bakeLayer(ModelLayers.ZOGLIN)), 0.7F);
    }

    public ResourceLocation getTextureLocation(Zoglin p_116544_) {
        return ZOGLIN_LOCATION;
    }
}
