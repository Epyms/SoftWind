package ua.zeros.softwind.changer.mobs.model.vanilla.piglin;

import com.google.common.collect.ImmutableMap;
import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;

import java.util.Map;

@SuppressWarnings({"NullableProblems", "unused"})
public class ModPiglinRenderer extends HumanoidMobRenderer<Mob, ModPiglinModel<Mob>> {
    private static final Map<EntityType<?>, ResourceLocation> TEXTURES = ImmutableMap.of(EntityType.PIGLIN, ResourceLocation.withDefaultNamespace("textures/entity/piglin/piglin.png"), EntityType.ZOMBIFIED_PIGLIN, ResourceLocation.withDefaultNamespace("textures/entity/piglin/zombified_piglin.png"), EntityType.PIGLIN_BRUTE, ResourceLocation.withDefaultNamespace("textures/entity/piglin/piglin_brute.png"));
    private static final float PIGLIN_CUSTOM_HEAD_SCALE = 1.0019531F;

    public ModPiglinRenderer(EntityRendererProvider.Context p_174344_, ModelLayerLocation p_174345_, ModelLayerLocation p_174346_, ModelLayerLocation p_174347_, boolean p_174348_) {
        super(p_174344_, createModel(p_174344_.getModelSet(), p_174345_, p_174348_), 0.5F, 1.0019531F, 1.0F, 1.0019531F);
        this.addLayer(new HumanoidArmorLayer<>(this, new HumanoidArmorModel<>(p_174344_.bakeLayer(p_174346_)), new HumanoidArmorModel<>(p_174344_.bakeLayer(p_174347_)), p_174344_.getModelManager()));
    }

    private static ModPiglinModel<Mob> createModel(EntityModelSet p_174350_, ModelLayerLocation p_174351_, boolean p_174352_) {
        ModPiglinModel<Mob> piglinmodel = new ModPiglinModel<>(p_174350_.bakeLayer(p_174351_));
        if (p_174352_) {
            piglinmodel.rightEar.visible = false;
        }

        return piglinmodel;
    }

    public ResourceLocation getTextureLocation(Mob p_115708_) {
        ResourceLocation resourcelocation = TEXTURES.get(p_115708_.getType());
        if (resourcelocation == null) {
            throw new IllegalArgumentException("I don't know what texture to use for " + p_115708_.getType());
        } else {
            return resourcelocation;
        }
    }

    protected boolean isShaking(Mob p_115712_) {
        return super.isShaking(p_115712_) || p_115712_ instanceof AbstractPiglin && ((AbstractPiglin)p_115712_).isConverting();
    }
}
