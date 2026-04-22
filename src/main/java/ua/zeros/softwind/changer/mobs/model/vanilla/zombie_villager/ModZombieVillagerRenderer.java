package ua.zeros.softwind.changer.mobs.model.vanilla.zombie_villager;

import net.minecraft.client.model.ZombieVillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.ZombieVillager;
import ua.zeros.softwind.entity.layers.HatLayer;
import ua.zeros.softwind.entity.layers.ItemInZombieHandLayer;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.interfaces.VillagerVariant;
import ua.zeros.softwind.changer.mobs.model.vanilla.villager.ModVillagerProfessionLayer;

@SuppressWarnings("NullableProblems")
public class ModZombieVillagerRenderer extends HumanoidMobRenderer<ZombieVillager, ModZombieVillagerModel<ZombieVillager>> {
    private static final ResourceLocation ZOMBIE_VILLAGER_BASE_SKIN_1 = ResourceLocation.withDefaultNamespace("textures/entity/zombie_villager/zombie_villager.png");
    private static final ResourceLocation ZOMBIE_VILLAGER_BASE_SKIN_2 = ResourceLocation.withDefaultNamespace("textures/entity/zombie_villager/zombie_villager2.png");
    private static final ResourceLocation ZOMBIE_VILLAGER_BASE_SKIN_3 = ResourceLocation.withDefaultNamespace("textures/entity/zombie_villager/zombie_villager3.png");

    public ModZombieVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new ModZombieVillagerModel<>(context.bakeLayer(ModelLayers.ZOMBIE_VILLAGER)), 0.5F);
        this.addLayer(new HumanoidArmorLayer<>(this, new ZombieVillagerModel<>(context.bakeLayer(ModelLayers.ZOMBIE_VILLAGER_INNER_ARMOR)), new ZombieVillagerModel<>(context.bakeLayer(ModelLayers.ZOMBIE_VILLAGER_OUTER_ARMOR)), context.getModelManager()));
        this.addLayer(new ModVillagerProfessionLayer<>(this, context.getResourceManager(), "zombie_villager"));
        this.addLayer(new ItemInZombieHandLayer<>(this, context)); // рендер дверей як щита
        this.addLayer(new HatLayer<>(this, context.getModelSet())); // рендер шапочки селян
        // Видаляє стандартний рендер предметів у руках
        this.layers.removeIf((renderLayer) -> renderLayer instanceof ItemInHandLayer<ZombieVillager, ModZombieVillagerModel<ZombieVillager>>);
    }

    public ResourceLocation getTextureLocation(ZombieVillager zombieVillager) {
        if (zombieVillager instanceof VillagerVariant villagerWoolVariant) {
            if (villagerWoolVariant.sw$getVillagerWoolVariant() == VillagerSkinColorVariant.WHITE) {
                return ZOMBIE_VILLAGER_BASE_SKIN_1;
            }
            if (villagerWoolVariant.sw$getVillagerWoolVariant() == VillagerSkinColorVariant.BROWN) {
                return ZOMBIE_VILLAGER_BASE_SKIN_2;
            }
            if (villagerWoolVariant.sw$getVillagerWoolVariant() == VillagerSkinColorVariant.GRAY) {
                return ZOMBIE_VILLAGER_BASE_SKIN_3;
            }
        }

        return ZOMBIE_VILLAGER_BASE_SKIN_1;
    }

    protected boolean isShaking(ZombieVillager zombieVillager) {
        return super.isShaking(zombieVillager) || zombieVillager.isConverting();
    }
}
