package ua.zeros.softwind.changer.mobs.model.vanilla.pig;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.SaddleLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Pig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@SuppressWarnings("NullableProblems")
@OnlyIn(Dist.CLIENT)
public class ModPigRenderer extends MobRenderer<Pig, ModPigModel<Pig>> {
    private static final ResourceLocation PIG_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/pig/pig.png");

    public ModPigRenderer(EntityRendererProvider.Context p_174340_) {
        super(p_174340_, new ModPigModel<>(p_174340_.bakeLayer(ModelLayers.PIG)), 0.7F);
        this.addLayer(new SaddleLayer<>(this, new ModPigModel<>(p_174340_.bakeLayer(ModelLayers.PIG_SADDLE)), ResourceLocation.withDefaultNamespace("textures/entity/pig/pig_saddle.png")));
    }

    public ResourceLocation getTextureLocation(Pig p_115697_) {
        return PIG_LOCATION;
    }
}