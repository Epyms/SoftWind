package ua.zeros.softwind.changer.mobs.model.vanilla;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import ua.zeros.softwind.changer.mobs.model.vanilla.frog.ModFrogModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.frog.ModFrogRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.hoglin.ModHoglinModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.hoglin.ModHoglinRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.illager.ModIllagerModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.illager.ModIllusionerRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.illager.ModPillagerRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.iron_golem.ModIronGolemModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.iron_golem.ModIronGolemRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.pig.ModPigModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.pig.ModPigRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.piglin.ModPiglinModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.piglin.ModPiglinRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.villager.ModVillagerModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.villager.ModVillagerRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.wandering_trader.ModWanderingTraderModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.wandering_trader.ModWanderingTraderRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.zoglin.ModZoglinRenderer;
import ua.zeros.softwind.changer.mobs.model.vanilla.zombie_villager.ModZombieVillagerModel;
import ua.zeros.softwind.changer.mobs.model.vanilla.zombie_villager.ModZombieVillagerRenderer;

import java.util.HashMap;
import java.util.Map;

import static net.minecraft.client.model.geom.LayerDefinitions.INNER_ARMOR_DEFORMATION;
import static net.minecraft.client.model.geom.LayerDefinitions.OUTER_ARMOR_DEFORMATION;

public  class ModelsToOverride {

    private static final Map<EntityType<?>, EntityRendererProvider<?>> ENTITY_TYPE_ENTITY_RENDERER_PROVIDER_MAP = new HashMap<>();
    private static final Map<ModelLayerLocation, LayerDefinition> LAYER_LOCATION_LAYER_DEFINITION_MAP = new HashMap<>();

    static {
        add(EntityType.FROG, ModFrogRenderer::new, ModelLayers.FROG, ModFrogModel.createBodyLayer());
        add(EntityType.PIG, ModPigRenderer::new, ModelLayers.PIG, ModPigModel.createBodyLayer(CubeDeformation.NONE));
        add(EntityType.IRON_GOLEM, ModIronGolemRenderer::new, ModelLayers.IRON_GOLEM, ModIronGolemModel.createBodyLayer());

        LayerDefinition layerDefinitionZoglin = ModHoglinModel.createBodyLayer();
        add(EntityType.HOGLIN, ModHoglinRenderer::new, ModelLayers.HOGLIN, layerDefinitionZoglin);
        add(EntityType.ZOGLIN, ModZoglinRenderer::new, ModelLayers.ZOGLIN, layerDefinitionZoglin);

        LayerDefinition layerDefinitionPiglin = LayerDefinition.create(ModPiglinModel.createMesh(CubeDeformation.NONE), 64, 64);
        add(EntityType.PIGLIN, (context) -> new ModPiglinRenderer(context, ModelLayers.PIGLIN, ModelLayers.PIGLIN_INNER_ARMOR, ModelLayers.PIGLIN_OUTER_ARMOR, false), ModelLayers.PIGLIN, layerDefinitionPiglin);
        add(EntityType.PIGLIN_BRUTE, (context) -> new ModPiglinRenderer(context, ModelLayers.PIGLIN_BRUTE, ModelLayers.PIGLIN_INNER_ARMOR, ModelLayers.PIGLIN_OUTER_ARMOR, false), ModelLayers.PIGLIN_BRUTE, layerDefinitionPiglin);
        add(EntityType.ZOMBIFIED_PIGLIN, (context) -> new ModPiglinRenderer(context, ModelLayers.ZOMBIFIED_PIGLIN, ModelLayers.PIGLIN_INNER_ARMOR, ModelLayers.PIGLIN_OUTER_ARMOR, false), ModelLayers.ZOMBIFIED_PIGLIN, layerDefinitionPiglin);

        LayerDefinition layerDefinitionIllager = ModIllagerModel.createBodyLayer();
        add(EntityType.PILLAGER, ModPillagerRenderer::new, ModelLayers.PILLAGER, layerDefinitionIllager);
        add(EntityType.ILLUSIONER, ModIllusionerRenderer::new, ModelLayers.ILLUSIONER, layerDefinitionIllager);

        add(EntityType.VILLAGER, ModVillagerRenderer::new, ModelLayers.VILLAGER, LayerDefinition.create(ModVillagerModel.createBodyModel(), 64, 80));
        add(EntityType.ZOMBIE_VILLAGER, ModZombieVillagerRenderer::new, ModelLayers.ZOMBIE_VILLAGER, ModZombieVillagerModel.createBodyLayer());
        addLayer(ModelLayers.ZOMBIE_VILLAGER_INNER_ARMOR, ModZombieVillagerModel.createArmorLayer(INNER_ARMOR_DEFORMATION));
        addLayer(ModelLayers.ZOMBIE_VILLAGER_OUTER_ARMOR, ModZombieVillagerModel.createArmorLayer(OUTER_ARMOR_DEFORMATION));

        add(EntityType.WANDERING_TRADER, ModWanderingTraderRenderer::new, ModelLayers.WANDERING_TRADER, LayerDefinition.create(ModWanderingTraderModel.createBodyModel(), 64, 64));
    }

    public static <T extends Entity> void add(EntityType<?> entityType, EntityRendererProvider<T> entityRendererProvider, ModelLayerLocation modelLayerLocation, LayerDefinition layerDefinition) {
        ENTITY_TYPE_ENTITY_RENDERER_PROVIDER_MAP.put(entityType, entityRendererProvider);
        LAYER_LOCATION_LAYER_DEFINITION_MAP.put(modelLayerLocation, layerDefinition);
    }

    public static <T extends Entity> void add(EntityType<?> entityType, EntityRendererProvider<T> entityRendererProvider, ModelLayerLocation modelLayerLocation, MeshDefinition meshDefinition) {
        ENTITY_TYPE_ENTITY_RENDERER_PROVIDER_MAP.put(entityType, entityRendererProvider);
        LAYER_LOCATION_LAYER_DEFINITION_MAP.put(modelLayerLocation, LayerDefinition.create(meshDefinition, 64, 64));
    }

    public static void addLayer(ModelLayerLocation modelLayerLocation, LayerDefinition layerDefinition) {
        LAYER_LOCATION_LAYER_DEFINITION_MAP.put(modelLayerLocation, layerDefinition);
    }


    public static boolean shouldOverride(EntityType<?> entityType) {
        return ENTITY_TYPE_ENTITY_RENDERER_PROVIDER_MAP.containsKey(entityType);
    }

    public static boolean shouldOverride(ModelLayerLocation modelLayerLocation) {
        return LAYER_LOCATION_LAYER_DEFINITION_MAP.containsKey(modelLayerLocation);
    }

    public static EntityRendererProvider<?> getModelRenderProvider(EntityType<?> entityType) {
        return ENTITY_TYPE_ENTITY_RENDERER_PROVIDER_MAP.get(entityType);
    }

    public static LayerDefinition getModelLayerDefinition(ModelLayerLocation modelLayerLocation) {
        return LAYER_LOCATION_LAYER_DEFINITION_MAP.get(modelLayerLocation);
    }
}
