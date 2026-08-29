package ua.zeros.softwind.mixin.aether;

import com.aetherteam.aether.client.renderer.accessory.GlovesRenderer;
import com.aetherteam.aether.client.renderer.accessory.model.GlovesModel;
import com.aetherteam.aether.item.accessories.gloves.GlovesItem;
import com.aetherteam.aether.mixin.mixins.client.accessor.PlayerModelAccessor;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;
import ua.zeros.softwind.Config;

/// Фарбує броню у червоний колір коли моб отримує шкоду
@Mixin(value = GlovesRenderer.class, remap = false)
public class MixinGlovesRenderer {
    @Shadow @Final private TextureAtlas armorTrimAtlas;
    @Shadow @Final private GlovesModel glovesModel;
    @Shadow @Final private GlovesModel glovesTrimModel;
    @Shadow @Final private GlovesModel glovesModelSlim;
    @Shadow @Final private GlovesModel glovesTrimModelSlim;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public <T extends LivingEntity, M extends EntityModel<T>> void render(ItemStack stack, SlotContext slotContext, PoseStack poseStack, RenderLayerParent<T, M> renderLayerParent, MultiBufferSource buffer, int packedLight, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (Config.PAINT_ARMOR_RED_WHEN_ENTITY_HURT.get()) {
            LivingEntity livingEntity = slotContext.entity();
            GlovesItem glovesItem = (GlovesItem) stack.getItem();
            GlovesModel model = this.glovesModel;
            GlovesModel trimModel = this.glovesTrimModel;
            ResourceLocation texture = glovesItem.getGlovesTexture();

            if (renderLayerParent.getModel() instanceof PlayerModel<?> playerModel) {
                PlayerModelAccessor playerModelAccessor = (PlayerModelAccessor) playerModel;
                model = playerModelAccessor.aether$getSlim() ? this.glovesModelSlim : this.glovesModel;
                trimModel = playerModelAccessor.aether$getSlim() ? this.glovesTrimModelSlim : this.glovesTrimModel;
            }

            ICurioRenderer.followBodyRotations(slotContext.entity(), model);
            ICurioRenderer.followBodyRotations(slotContext.entity(), trimModel);

            float red = glovesItem.getColors(stack).getLeft();
            float green = glovesItem.getColors(stack).getMiddle();
            float blue = glovesItem.getColors(stack).getRight();

            ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.armorCutoutNoCull(texture));
            VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(texture));
            // Отримання оверлея для червоного кольору згідно часу який минув від отримання шкоди
            int overlay = OverlayTexture.pack(OverlayTexture.u(0.0F), OverlayTexture.v(livingEntity.hurtTime > 0 || livingEntity.deathTime > 0));
            model.renderToBuffer(poseStack, vertexConsumer, packedLight, overlay, red, green, blue, 1.0F);
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

            GlovesModel finalTrimModel = trimModel;
            ArmorTrim.getTrim(livingEntity.level().registryAccess(), stack).ifPresent((trim) -> {
                TextureAtlasSprite textureAtlasSprite = this.armorTrimAtlas.getSprite(trim.outerTexture(glovesItem.getMaterial()));
                VertexConsumer trimConsumer = textureAtlasSprite.wrap(buffer.getBuffer(Sheets.armorTrimsSheet()));
                finalTrimModel.renderToBuffer(poseStack, trimConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            });
            if (stack.hasFoil()) {
                RenderType glint = RenderType.armorEntityGlint();
//            if (ModList.get().isLoaded("quark")) {
//                ColorRunesModule.setTargetStack(stack);
//                glint = ColorRunesModule.Client.getArmorEntityGlint();
//            }
                model.renderToBuffer(poseStack, buffer.getBuffer(glint), packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
            ci.cancel();
        }
    }
}
