package ua.zeros.softwind.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import ua.zeros.softwind.entity.renderer.model.FlatItemModel;
import ua.zeros.softwind.interfaces.IModelManager;

import javax.annotation.Nullable;


public class FlatModelUtil {

    /// Повертає завжди до камери при потребі тільки по вісі Y
    public static void makeBillboardIfNeed(@Nullable ItemEntity itemEntity, PoseStack poseStack, BakedModel bakedmodel) {
        makeBillboardIfNeed(itemEntity, poseStack, bakedmodel, false);
    }

    /// Повертає завжди до камери при потребі по усіх напрямах
    public static void makeBillboardIfNeed(@Nullable ItemEntity itemEntity, PoseStack poseStack, BakedModel bakedmodel, boolean vertical) {
        boolean isFlatItemModel = bakedmodel instanceof FlatItemModel;
        float itemEntityYRot = itemEntity != null ? itemEntity.getYRot() : 0.0f;
        float yRot = isFlatItemModel ? -Minecraft.getInstance().gameRenderer.getMainCamera().getYRot() + 180 : itemEntityYRot;
        poseStack.mulPose(Axis.YP.rotationDegrees(yRot));
        if (isFlatItemModel) {
            PoseStack.Pose pose = poseStack.last();
            pose.normal().m20(1.0F);
            pose.normal().m21(1.0F);
        }

        if (vertical) {
            float itemEntityXRot = itemEntity != null ? itemEntity.getXRot() : 0.0f;
            float xRot = isFlatItemModel ? -Minecraft.getInstance().gameRenderer.getMainCamera().getXRot() : itemEntityXRot;
            poseStack.mulPose(Axis.XP.rotationDegrees(xRot));
        }
    }


    /// Замінює моделі предметів на пласкі
    public static BakedModel replaceModel(ItemRenderer instance, ItemStack itemStack, Level level, LivingEntity livingEntity, int modelId) {
        BakedModel itemModel = null;
        if (Minecraft.getInstance().getModelManager() instanceof IModelManager iModelManager) {
            itemModel = iModelManager.sw$getFlatItemModel(itemStack.getItem());
            if (itemModel != null) itemModel = itemModel.getOverrides().resolve(itemModel, itemStack, level instanceof ClientLevel ? (ClientLevel) level : null, livingEntity, modelId);
        }
        if (itemModel == null) {
            itemModel = instance.getModel(itemStack, level, livingEntity, modelId);
        }

        return itemModel;
    }

    public static boolean isFlatModel(ItemStack itemStack) {
        return !(itemStack.getItem() instanceof BlockItem);
    }
}
