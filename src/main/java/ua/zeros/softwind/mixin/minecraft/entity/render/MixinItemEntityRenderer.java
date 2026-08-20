package ua.zeros.softwind.mixin.minecraft.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.client.FlatModelUtil;

// Прибирає обертання предметів на землі, блоки просто без обертання, а інші предмети завжди обернені до камери
// Також робить предмети на землі пласкими білбордами
@Mixin(ItemEntityRenderer.class)
public class MixinItemEntityRenderer {

    // скасовує ванільне обертання предметів на землі
    @Redirect(method = "render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionf;)V"))
    public void render(PoseStack poseStack, Quaternionf angle, ItemEntity itemEntity) {}

    // обертати до камери тільки пласкі моделі предметів, усі інші не обертаються взагалі
    @Inject(method = "render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionf;)V"), locals = LocalCapture.CAPTURE_FAILSOFT)
    public void render2(ItemEntity itemEntity, float p_115037_, float p_115038_, PoseStack poseStack, MultiBufferSource p_115040_, int p_115041_, CallbackInfo ci, ItemStack itemstack, int i, BakedModel bakedmodel, boolean flag, int j, float f, float f1, float f2, float f3) {
        FlatModelUtil.makeBillboardIfNeed(itemEntity, poseStack, bakedmodel);
    }

    // Підміняє модель предмета на пласку якщо це не блок
    @Redirect(method = "render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getModel(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;I)Lnet/minecraft/client/resources/model/BakedModel;"))
    private BakedModel replaceModelToFlat(ItemRenderer instance, ItemStack itemStack, Level level, LivingEntity livingEntity, int modelId) {
        return FlatModelUtil.replaceModel(instance, itemStack, level, livingEntity, modelId);
    }
}

