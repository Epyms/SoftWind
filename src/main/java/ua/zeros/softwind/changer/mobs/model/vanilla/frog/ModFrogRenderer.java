package ua.zeros.softwind.changer.mobs.model.vanilla.frog;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.frog.Frog;

@SuppressWarnings("NullableProblems")
public class ModFrogRenderer extends MobRenderer<Frog, ModFrogModel<Frog>> {

    public ModFrogRenderer(EntityRendererProvider.Context context) {
        super(context, new ModFrogModel<>(context.bakeLayer(ModelLayers.FROG)), 0.3F);
    }

    public ResourceLocation getTextureLocation(Frog frog) {
        return frog.getVariant().texture();
    }
}
