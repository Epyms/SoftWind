package ua.zeros.softwind.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EndermanModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import ua.zeros.softwind.interfaces.IEnderMan;
import ua.zeros.softwind.server.sync.CarriedEntity;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@ParametersAreNonnullByDefault
public class CarriedEntityLayer extends RenderLayer<EnderMan, EndermanModel<EnderMan>> {
    private final Map<UUID, LivingEntity> entityCash = new HashMap<>(); // TODO додати очистку кеша
    private final EntityRenderDispatcher entityRenderer;

    public CarriedEntityLayer(RenderLayerParent<EnderMan, EndermanModel<EnderMan>> layerParent, EntityRenderDispatcher renderDispatcher) {
        super(layerParent);
        this.entityRenderer = renderDispatcher;
    }

    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int light, EnderMan enderMan, float p_116643_, float p_116644_, float p_116645_, float p_116646_, float p_116647_, float p_116648_) {
        if (!(enderMan instanceof IEnderMan iEnderMan && iEnderMan.softwind$getCarriedEntity().isPresent())) return;

        CarriedEntity carriedEntity = iEnderMan.softwind$getCarriedEntity().get();
        EntityType<? extends Entity> entityType = carriedEntity.entityType();
        if (entityType != null && carriedEntity.entityUUID() != null ) {

            Entity entityToRender;
            if (entityCash.containsKey(carriedEntity.entityUUID())) {
                entityToRender = entityCash.get(carriedEntity.entityUUID());
            } else {
                entityToRender = entityType.create(enderMan.level());
                if (entityToRender != null) {
                    entityToRender.deserializeNBT(carriedEntity.entityNbt());
                    entityCash.put(carriedEntity.entityUUID(), (LivingEntity) entityToRender);
                }
            }

            if (entityToRender != null) {
                poseStack.pushPose();
                poseStack.translate(0.0F, 1.2F, -0.78F);
                poseStack.mulPose(Axis.XP.rotationDegrees(180));

                this.entityRenderer.render(entityToRender, 0.0, 0.0, 0.0, 0.0F, 0.0F, poseStack, multiBufferSource, light);
                poseStack.popPose();
            }
        }
    }
}
