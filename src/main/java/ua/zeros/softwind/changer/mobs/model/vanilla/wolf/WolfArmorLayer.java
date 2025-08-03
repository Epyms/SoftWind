package ua.zeros.softwind.changer.mobs.model.vanilla.wolf;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.item.DyeableWolfArmorItem;
import ua.zeros.softwind.item.WolfArmorItem;

public class WolfArmorLayer extends RenderLayer<Wolf, WolfModel<Wolf>> {
    public WolfArmorLayer(RenderLayerParent<Wolf, WolfModel<Wolf>> renderLayerParent) {
        super(renderLayerParent);
    }

    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource multiBufferSource, int p_117722_, Wolf wolf, float p_117724_, float p_117725_, float p_117726_, float p_117727_, float p_117728_, float p_117729_) {
        if (wolf.isTame() && !wolf.isInvisible()) {
            float colorR;
            float colorG;
            float colorB;

            ItemStack itemstack = wolf.getItemBySlot(EquipmentSlot.CHEST);
            if (itemstack.getItem() instanceof WolfArmorItem wolfArmorItem) {
                if (wolfArmorItem instanceof DyeableWolfArmorItem dyeableWolfArmorItem) {
                    int i = dyeableWolfArmorItem.getColor(itemstack);
                    colorR = (float)(i >> 16 & 255) / 255.0F;
                    colorG = (float)(i >> 8 & 255) / 255.0F;
                    colorB = (float)(i & 255) / 255.0F;
                } else {
                    colorR = 1.0F;
                    colorG = 1.0F;
                    colorB = 1.0F;
                }

                renderColoredCutoutModel(this.getParentModel(), wolfArmorItem.getTexture(), poseStack, multiBufferSource, p_117722_, wolf, colorR, colorG, colorB);
            }
        }
    }
}
