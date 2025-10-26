package ua.zeros.softwind.entity.renderer.animal;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PolarBearModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.PolarBear;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;

public class GrizzlyBearRenderer extends MobRenderer<PolarBear, PolarBearModel<PolarBear>> {
    private static final ResourceLocation BEAR_LOCATION = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/bears/grizzly_bear.png");

    public GrizzlyBearRenderer(EntityRendererProvider.Context context) {
        super(context, new PolarBearModel<>(context.bakeLayer(ModelLayers.POLAR_BEAR)), 0.9F);
    }

    public @NotNull ResourceLocation getTextureLocation(@NotNull PolarBear polarBear) {
        return BEAR_LOCATION;
    }

    protected void scale(@NotNull PolarBear polarBear, PoseStack poseStack, float p_115736_) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
        super.scale(polarBear, poseStack, p_115736_);
    }
}
