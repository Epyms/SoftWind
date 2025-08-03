package ua.zeros.softwind.changer.mobs.model.vanilla.illager;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Pillager;

@SuppressWarnings("NullableProblems")
public class ModPillagerRenderer extends ModIllagerRenderer<Pillager> {
    private static final ResourceLocation PILLAGER = ResourceLocation.withDefaultNamespace("textures/entity/illager/pillager.png");

    public ModPillagerRenderer(EntityRendererProvider.Context p_174354_) {
        super(p_174354_, new ModIllagerModel<>(p_174354_.bakeLayer(ModelLayers.PILLAGER)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, p_174354_.getItemInHandRenderer()));
    }

    public ResourceLocation getTextureLocation(Pillager p_115720_) {
        return PILLAGER;
    }
}
