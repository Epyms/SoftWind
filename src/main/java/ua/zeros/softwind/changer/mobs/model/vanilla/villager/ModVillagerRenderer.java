package ua.zeros.softwind.changer.mobs.model.vanilla.villager;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.Villager;
import ua.zeros.softwind.interfaces.VillagerVariant;

@SuppressWarnings("NullableProblems")
public class ModVillagerRenderer extends MobRenderer<Villager, ModVillagerModel<Villager>> {
    private static final ResourceLocation VILLAGER_BASE_SKIN_1 = ResourceLocation.withDefaultNamespace("textures/entity/villager/villager.png");
    private static final ResourceLocation VILLAGER_BASE_SKIN_2 = ResourceLocation.withDefaultNamespace("textures/entity/villager/villager2.png");
    private static final ResourceLocation VILLAGER_BASE_SKIN_3 = ResourceLocation.withDefaultNamespace("textures/entity/villager/villager3.png");

    public ModVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new ModVillagerModel<>(context.bakeLayer(ModelLayers.VILLAGER)), 0.5F);
        this.addLayer(new CustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
        this.addLayer(new ModVillagerProfessionLayer<>(this, context.getResourceManager(), "villager"));
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    public ResourceLocation getTextureLocation(Villager villager) {
        if (villager instanceof VillagerVariant villagerWoolVariant) {
            return switch (villagerWoolVariant.softwind$getVillagerWoolVariant()) {
                case WHITE -> VILLAGER_BASE_SKIN_1;
                case BROWN -> VILLAGER_BASE_SKIN_2;
                case GRAY -> VILLAGER_BASE_SKIN_3;
            };
        }

        return VILLAGER_BASE_SKIN_1;
    }

    protected void scale(Villager villager, PoseStack poseStack, float p_116316_) {
        float f = 0.9375F;
        if (villager.isBaby()) {
            f *= 0.5F;
            this.shadowRadius = 0.25F;
        } else {
            this.shadowRadius = 0.5F;
        }

        poseStack.scale(f, f, f);
    }
}
