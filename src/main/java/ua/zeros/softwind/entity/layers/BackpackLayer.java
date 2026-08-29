package ua.zeros.softwind.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.item.BackpackItem;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class BackpackLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private final ItemRenderer itemRenderer;

    public BackpackLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.itemRenderer = context.getItemRenderer();
    }

    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int light, AbstractClientPlayer abstractClientPlayer, float p_116619_, float p_116620_, float p_116621_, float p_116622_, float p_116623_, float p_116624_) {
        ItemStack backpack = SoftwindPlugin.IS_AETHER_LOADED && SoftwindPlugin.AETHER_INTEGRATION ? AetherCommon.getBackpackFromCape(abstractClientPlayer) : abstractClientPlayer.getItemBySlot(EquipmentSlot.CHEST);
        if (!(backpack.getItem() instanceof BackpackItem)) return;

        poseStack.pushPose();
        this.getParentModel().body.translateAndRotate(poseStack);
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        poseStack.translate(0.0F, -0.26F, -0.25F);
        poseStack.scale(0.8F, 0.8F, 0.8F);

        this.itemRenderer.renderStatic(backpack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY, poseStack, multiBufferSource, abstractClientPlayer.level(), 0);
        poseStack.popPose();
    }
}
