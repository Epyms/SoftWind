package ua.zeros.softwind.changer.mobs.model.vanilla.villager;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CrossedArmsItemLayer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.Villager;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.interfaces.VillagerVariant;

@SuppressWarnings("NullableProblems")
public class ModVillagerRenderer extends MobRenderer<Villager, ModVillagerModel<Villager>> {
    private static final ResourceLocation VILLAGER_BASE_SKIN_1 = ResourceLocation.withDefaultNamespace("textures/entity/villager/villager.png");
    private static final ResourceLocation VILLAGER_BASE_SKIN_2 = ResourceLocation.withDefaultNamespace("textures/entity/villager/villager2.png");
    private static final ResourceLocation VILLAGER_BASE_SKIN_3 = ResourceLocation.withDefaultNamespace("textures/entity/villager/villager3.png");

    public ModVillagerRenderer(EntityRendererProvider.Context p_174437_) {
        super(p_174437_, new ModVillagerModel<>(p_174437_.bakeLayer(ModelLayers.VILLAGER)), 0.5F);
        this.addLayer(new CustomHeadLayer<>(this, p_174437_.getModelSet(), p_174437_.getItemInHandRenderer()));
        this.addLayer(new ModVillagerProfessionLayer<>(this, p_174437_.getResourceManager(), "villager"));
        this.addLayer(new CrossedArmsItemLayer<>(this, p_174437_.getItemInHandRenderer()));
    }

    public ResourceLocation getTextureLocation(Villager villager) {
        if (villager instanceof VillagerVariant villagerWoolVariant) {
            if (villagerWoolVariant.softwind$getVillagerWoolVariant() == VillagerSkinColorVariant.WHITE) {
                return VILLAGER_BASE_SKIN_1;
            }
            if (villagerWoolVariant.softwind$getVillagerWoolVariant() == VillagerSkinColorVariant.BROWN) {
                return VILLAGER_BASE_SKIN_2;
            }
            if (villagerWoolVariant.softwind$getVillagerWoolVariant() == VillagerSkinColorVariant.GRAY) {
                return VILLAGER_BASE_SKIN_3;
            }
        }

        return VILLAGER_BASE_SKIN_1;
    }

    protected void scale(Villager p_116314_, PoseStack p_116315_, float p_116316_) {
        float f = 0.9375F;
        if (p_116314_.isBaby()) {
            f *= 0.5F;
            this.shadowRadius = 0.25F;
        } else {
            this.shadowRadius = 0.5F;
        }

        p_116315_.scale(f, f, f);
    }
}
