package ua.zeros.softwind.entity.renderer.animal;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.entity.animal.Duck;
import ua.zeros.softwind.entity.renderer.animal.model.DuckModel;

public class DuckRenderer extends MobRenderer<Duck, DuckModel<Duck>> {
    private static final ResourceLocation DUCK_LOCATION = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/duck/duck.png");

    public DuckRenderer(EntityRendererProvider.Context context) {
        super(context, new DuckModel<>(context.bakeLayer(ModelLayers.CHICKEN)), 0.3F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull Duck duck) {
        return DUCK_LOCATION;
    }

    protected float getBob(Duck duck, float time) {
        float f = Mth.lerp(time, duck.oFlap, duck.flap);
        float f1 = Mth.lerp(time, duck.oFlapSpeed, duck.flapSpeed);
        return (Mth.sin(f) + 1.0F) * f1;
    }

    @Override
    public void render(@NotNull Duck duck, float p_115456_, float p_115457_, @NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int p_115460_) {
        this.getModel().setSittingPose(duck.isSitting());
        super.render(duck, p_115456_, p_115457_, poseStack, multiBufferSource, p_115460_);
    }

    //    @Override
//    protected boolean shouldShowName(Duck p_115506_) {
//        return true;
//    }
}
