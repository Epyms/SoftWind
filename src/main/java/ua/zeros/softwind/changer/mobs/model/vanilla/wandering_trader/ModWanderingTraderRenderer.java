package ua.zeros.softwind.changer.mobs.model.vanilla.wandering_trader;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.WanderingTrader;

@SuppressWarnings("NullableProblems")
public class ModWanderingTraderRenderer extends MobRenderer<WanderingTrader, ModWanderingTraderModel<WanderingTrader>> {
    private static final ResourceLocation VILLAGER_BASE_SKIN = ResourceLocation.withDefaultNamespace("textures/entity/wandering_trader.png");

    public ModWanderingTraderRenderer(EntityRendererProvider.Context context) {
        super(context, new ModWanderingTraderModel<>(context.bakeLayer(ModelLayers.WANDERING_TRADER)), 0.5F);
        this.addLayer(new CustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
//        this.addLayer(new CrossedArmsItemLayer<>(this, p_174441_.getItemInHandRenderer()));
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
        this.addLayer(new WanderingTraderEyeLayer(this));
    }

    public ResourceLocation getTextureLocation(WanderingTrader wanderingTrader) {
        return VILLAGER_BASE_SKIN;
    }

    protected void scale(WanderingTrader wanderingTrader, PoseStack poseStack, float v) {
        poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }
}
