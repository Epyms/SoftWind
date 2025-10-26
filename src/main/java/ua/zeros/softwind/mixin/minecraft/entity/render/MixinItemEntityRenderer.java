package ua.zeros.softwind.mixin.minecraft.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.entity.renderer.model.FlatItemModel;

// Прибирає обертання предметів на землі, блоки просто без обертання, а інші предмети завжди обернені до камери
// Також робить предмети на землі пласкими білбордами
@Mixin(ItemEntityRenderer.class)
public class MixinItemEntityRenderer {
    @Redirect(method = "render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionf;)V"))
    public void render(PoseStack poseStack, Quaternionf angle, ItemEntity itemEntity) {
        float yRot = this.softwind$isBlockItem(itemEntity.getItem()) ? itemEntity.getYRot() : -Minecraft.getInstance().gameRenderer.getMainCamera().getYRot() + 180;
        poseStack.mulPose(Axis.YP.rotationDegrees(yRot));
        // Змінює нормалі, щоб предмет не затінявся при повороті на певні кути
        if (!this.softwind$isBlockItem(itemEntity.getItem())) {
            PoseStack.Pose pose = poseStack.last();
            pose.normal().m20(1.0F);
            pose.normal().m21(1.0F);
        }
    }

    // Підміняє модель предмета на пласку якщо це не блок
    @Redirect(method = "render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getModel(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;I)Lnet/minecraft/client/resources/model/BakedModel;"))
    private BakedModel replaceModel(ItemRenderer instance, ItemStack itemStack, Level level, LivingEntity livingEntity, int p_174266_) {
        BakedModel itemModel = instance.getModel(itemStack, level, livingEntity, p_174266_);
        if (this.softwind$isBlockItem(itemStack)) {
            return itemModel;
        } else {
            return new FlatItemModel(itemModel); // TODO зробити кешування моделей й оновлення кешу після оновлення ресурс паків
        }
    }

    @Unique // перевірка на клас тому, що перевірка на інстанс враховує наслідування, через що всі предмети наслідувані від BlockItem не оберталися
    private boolean softwind$isBlockItem(ItemStack itemStack) {
        return itemStack.getItem().getClass().equals(BlockItem.class);
    }
}

