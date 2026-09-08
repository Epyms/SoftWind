package ua.zeros.softwind.mixin.minecraft.boats;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Змінює рендер скрині з вбудованої у модель човна на звичайну модель блока скрині
@Mixin(BoatRenderer.class)
public class MixinBoatRenderer {
    @Unique private BlockRenderDispatcher sw$blockRenderer;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(EntityRendererProvider.Context context, boolean isChest, CallbackInfo ci) {
        this.sw$blockRenderer = context.getBlockRenderDispatcher(); 
    }

    /// Замінює на прості моделі човнів без скринь
    @Inject(method = "createBoatModel", at = @At("HEAD"), cancellable = true)
    private void createBoatModel(EntityRendererProvider.Context context, Boat.Type type, boolean isChest, CallbackInfoReturnable<ListModel<Boat>> cir) {
        ModelLayerLocation modellayerlocation = isChest ? ModelLayers.createChestBoatModelName(type) : ModelLayers.createBoatModelName(type);
        ModelPart modelpart = context.bakeLayer(modellayerlocation);
        cir.setReturnValue(type == Boat.Type.BAMBOO ? new RaftModel(modelpart) : new BoatModel(modelpart));
    }

    /// Додає рендер блока скрині
    @SuppressWarnings("deprecation")
    @Inject(method = "render(Lnet/minecraft/world/entity/vehicle/Boat;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"))
    public void render(Boat boat, float p_113930_, float p_113931_, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, CallbackInfo ci, @Local ListModel<Boat> listmodel) {
        if (boat instanceof ChestBoat) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.ZP.rotationDegrees(180));
            poseStack.mulPose(Axis.YP.rotationDegrees(90));
            poseStack.scale(0.8F, 0.8F, 0.8F);
            poseStack.translate(-0.5F, listmodel instanceof RaftModel ? 0.157F : -0.23F, 0.096F);
            BlockState chestState = Blocks.CHEST.defaultBlockState();
            this.sw$blockRenderer.renderSingleBlock(chestState, poseStack, multiBufferSource, packedLight, OverlayTexture.NO_OVERLAY);
            poseStack.popPose();
        }
    }
}
