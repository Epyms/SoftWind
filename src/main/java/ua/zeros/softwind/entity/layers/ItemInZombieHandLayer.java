package ua.zeros.softwind.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import ua.zeros.softwind.Config;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashMap;
import java.util.Map;

// Модифікований клас рендера предметів, додатково рендерить двері як щит попереду зомбі
@SuppressWarnings("deprecation")
@ParametersAreNonnullByDefault
public class ItemInZombieHandLayer<T extends LivingEntity, M extends EntityModel<T> & ArmedModel> extends RenderLayer<T, M> {

    private static Map<Item, ModelResourceLocation[]> DOOR_MODELS = null;

    private void collectDoorModelResources() {
        DOOR_MODELS = new HashMap<>();
        BuiltInRegistries.ITEM.getTag(ItemTags.DOORS).ifPresent(tag -> tag.stream().forEach(itemHolder -> {
            Item item = itemHolder.value();
            ResourceLocation resourceLocation = BuiltInRegistries.ITEM.getKey(item);
            ModelResourceLocation[] modelResourceLocations = new ModelResourceLocation[2];
            modelResourceLocations[0] = new ModelResourceLocation(resourceLocation.getNamespace(), resourceLocation.getPath(), "facing=north,half=upper,hinge=right,open=false,powered=false,waterlogged=false");
            modelResourceLocations[1] = new ModelResourceLocation(resourceLocation.getNamespace(), resourceLocation.getPath(), "facing=north,half=lower,hinge=right,open=false,powered=false,waterlogged=false");
            DOOR_MODELS.put(item, modelResourceLocations);
        }));
    }

    private final ItemInHandRenderer itemInHandRenderer;
    private final BlockRenderDispatcher blockRenderer;

    public ItemInZombieHandLayer(RenderLayerParent<T, M> renderLayerParent, EntityRendererProvider.Context context) {
        super(renderLayerParent);
        this.itemInHandRenderer = context.getItemInHandRenderer();
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int p_117206_, T entity, float p_117208_, float p_117209_, float p_117210_, float p_117211_, float p_117212_, float p_117213_) {
        boolean flag = entity.getMainArm() == HumanoidArm.RIGHT;
        ItemStack itemstack = flag ? entity.getOffhandItem() : entity.getMainHandItem();
        ItemStack itemstack1 = flag ? entity.getMainHandItem() : entity.getOffhandItem();
        if (!itemstack.isEmpty() || !itemstack1.isEmpty()) {
            poseStack.pushPose();

            if (entity.getMainHandItem().is(ItemTags.DOORS)) {
                this.renderDoorShield(poseStack, multiBufferSource, p_117206_, entity.getMainHandItem().getItem());
            } else {
                this.renderItem(poseStack, multiBufferSource, p_117206_, entity, itemstack, itemstack1);
            }

            poseStack.popPose();
        }
    }

    private void renderItem(PoseStack poseStack, MultiBufferSource multiBufferSource, int p_117206_, T entity, ItemStack itemstack, ItemStack itemstack1) {
        if (this.getParentModel().young) {
            poseStack.translate(0.0F, 0.75F, 0.0F);
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }

        this.renderArmWithItem(entity, itemstack1, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, HumanoidArm.RIGHT, poseStack, multiBufferSource, p_117206_);
        this.renderArmWithItem(entity, itemstack, ItemDisplayContext.THIRD_PERSON_LEFT_HAND, HumanoidArm.LEFT, poseStack, multiBufferSource, p_117206_);
    }

    private void renderDoorShield(PoseStack poseStack, MultiBufferSource multiBufferSource, int p_117206_, Item item) {
        this.getParentModel().translateToHand(HumanoidArm.RIGHT, poseStack);

        if (DOOR_MODELS == null) this.collectDoorModelResources();
        if(DOOR_MODELS.isEmpty()) return;

        float s = 1.0F;
        float s2 = 1.0F;
        poseStack.translate(0.815F + Config.FLOAT_1.get().floatValue(), 1.47F +  Config.FLOAT_2.get().floatValue(), 0.1F);
        poseStack.scale(s, s, s2);

        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        ModelManager modelmanager = this.blockRenderer.getBlockModelShaper().getModelManager();
//            this.key.toString().startsWith("minecraft:oak_door#facing=north,half=upper,hinge=right,open=false") ключ для фільтрування масиву моделей в дебагері

        ModelResourceLocation[] modelResourceLocations = DOOR_MODELS.get(item);
        if (modelResourceLocations == null || modelResourceLocations.length == 0) return;

//        ModelResourceLocation modelresourcelocation = ModelResourceLocation.vanilla("oak_door", "facing=north,half=upper,hinge=right,open=false,powered=false,waterlogged=false");
//        this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), multiBufferSource.getBuffer(Sheets.cutoutBlockSheet()), null, modelmanager.getModel(modelresourcelocation), 1.0F, 1.0F, 1.0F, p_117206_, OverlayTexture.NO_OVERLAY);
        this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), multiBufferSource.getBuffer(Sheets.cutoutBlockSheet()), null, modelmanager.getModel(modelResourceLocations[0]), 1.0F, 1.0F, 1.0F, p_117206_, OverlayTexture.NO_OVERLAY);

        poseStack.translate(0.0F, -1.0F, 0.0F);

//        ModelResourceLocation modelresourcelocation2 = ModelResourceLocation.vanilla("oak_door", "facing=north,half=lower,hinge=right,open=false,powered=false,waterlogged=false");
//        this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), multiBufferSource.getBuffer(Sheets.cutoutBlockSheet()), null, modelmanager.getModel(modelresourcelocation2), 1.0F, 1.0F, 1.0F, p_117206_, OverlayTexture.NO_OVERLAY);
        this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), multiBufferSource.getBuffer(Sheets.cutoutBlockSheet()), null, modelmanager.getModel(modelResourceLocations[1]), 1.0F, 1.0F, 1.0F, p_117206_, OverlayTexture.NO_OVERLAY);
    }

    protected void renderArmWithItem(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, HumanoidArm humanoidArm, PoseStack poseStack, MultiBufferSource multiBufferSource, int p_117191_) {
        if (!itemStack.isEmpty()) {
            poseStack.pushPose();
            this.getParentModel().translateToHand(humanoidArm, poseStack);
            poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            boolean flag = humanoidArm == HumanoidArm.LEFT;
            poseStack.translate((float)(flag ? -1 : 1) / 16.0F, 0.125F, -0.625F);
            this.itemInHandRenderer.renderItem(livingEntity, itemStack, itemDisplayContext, flag, poseStack, multiBufferSource, p_117191_);
            poseStack.popPose();
        }
    }

}
