package ua.zeros.softwind.changer.mobs.model.vanilla.wolf;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.ModModelLayers;
import ua.zeros.softwind.item.WolfArmorItem;

public class WolfArmorCollarLayer extends RenderLayer<Wolf, WolfModel<Wolf>> {
    private static final ResourceLocation WOLF_COLLAR_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/wolf/wolf_collar.png");
    private final WolfModel<Wolf> model;

    public WolfArmorCollarLayer(RenderLayerParent<Wolf, WolfModel<Wolf>> renderLayerParent, EntityModelSet entityModelSet) {
        super(renderLayerParent);
        this.model = new WolfModel<>(entityModelSet.bakeLayer(ModModelLayers.WOLF_ARMOR));
    }

    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int p_117722_, Wolf wolf, float p_117724_, float p_117725_, float p_117726_, float p_117727_, float p_117728_, float p_117729_) {
        if (wolf.isTame() && !wolf.isInvisible()) {
            float[] afloat = wolf.getCollarColor().getTextureDiffuseColors();

            ItemStack itemstack = wolf.getItemBySlot(EquipmentSlot.CHEST);
            if (itemstack.getItem() instanceof WolfArmorItem) {
                // Рендер ошийника на броні
                this.getParentModel().copyPropertiesTo(this.model);
                this.model.prepareMobModel(wolf, p_117724_, p_117725_, p_117726_);
                this.model.setupAnim(wolf, p_117724_, p_117725_, p_117727_, p_117728_, p_117729_);
                VertexConsumer vertexconsumer = multiBufferSource.getBuffer(RenderType.entityCutoutNoCull(WOLF_COLLAR_LOCATION));
                this.model.renderToBuffer(poseStack, vertexconsumer, p_117722_, OverlayTexture.NO_OVERLAY, afloat[0], afloat[1], afloat[2], 1.0F);
            } else {
                // Рендер звичайного ошийника
                renderColoredCutoutModel(this.getParentModel(), WOLF_COLLAR_LOCATION, poseStack, multiBufferSource, p_117722_, wolf, afloat[0], afloat[1], afloat[2]);
            }
        }
    }
}
