package ua.zeros.softwind.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import ua.zeros.softwind.entity.ModModelLayers;
import ua.zeros.softwind.item.HatItem;

import javax.annotation.ParametersAreNonnullByDefault;

public class HatLayer<T extends LivingEntity, M extends HumanoidModel<T>, A extends HumanoidModel<T>> extends RenderLayer<T, M> {
    private final ModelPart model;

    public HatLayer(RenderLayerParent<T, M> layerParent, EntityModelSet entityModelSet) {
        super(layerParent);
        this.model = entityModelSet.bakeLayer(ModModelLayers.FARMER_HAT);
    }

    @Override @ParametersAreNonnullByDefault
    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float headYaw, float headPitch) {
        ItemStack hatStack = entity.getItemBySlot(EquipmentSlot.HEAD);
        if (!(hatStack.getItem() instanceof HatItem)) return;

        this.getParentModel().head.translateAndRotate(poseStack);
        ResourceLocation texture = HatItem.getHatTexture(hatStack);
        VertexConsumer vertexConsumer = multiBufferSource.getBuffer(RenderType.entityCutoutNoCull(texture));

        this.model.render(poseStack, vertexConsumer, packedLight,  OverlayTexture.NO_OVERLAY);
    }
}
