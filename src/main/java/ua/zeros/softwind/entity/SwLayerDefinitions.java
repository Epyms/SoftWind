package ua.zeros.softwind.entity;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;
import ua.zeros.softwind.changer.mobs.model.vanilla.wolf.WolfArmorModel;
import ua.zeros.softwind.entity.layers.models.EndermanHeadModel;
import ua.zeros.softwind.entity.layers.models.HatModel;
import ua.zeros.softwind.entity.renderer.ModSignRenderer;
import ua.zeros.softwind.server.SwWoodType;

@SuppressWarnings("CodeBlock2Expr")
public class SwLayerDefinitions {
    public static void createRoots(EntityRenderersEvent.RegisterLayerDefinitions event) {
        LayerDefinition layerdefinition = ModSignRenderer.createSignLayer();
        SwWoodType.values().forEach((woodType) -> {
            event.registerLayerDefinition(SwModelLayers.createSignModelName(woodType), () -> layerdefinition);
        });

        LayerDefinition layerdefinition2 = HangingSignRenderer.createHangingSignLayer();
        SwWoodType.values().forEach((woodType) -> {
            event.registerLayerDefinition(SwModelLayers.createHangingSignModelName(woodType), () -> layerdefinition2);
        });

        event.registerLayerDefinition(SwModelLayers.WOLF_ARMOR, () -> LayerDefinition.create(WolfArmorModel.createBodyLayer(new CubeDeformation(0.2F)), 64, 32));
        event.registerLayerDefinition(SwModelLayers.FARMER_HAT, () -> LayerDefinition.create(HatModel.createBodyLayer(), 64, 80));
        event.registerLayerDefinition(SwModelLayers.VILLAGER_BED_HEAD, SwLayerDefinitions::createVillagerBedHeadLayer);
        event.registerLayerDefinition(SwModelLayers.VILLAGER_BED_FOOT, SwLayerDefinitions::createVillagerBedFootLayer);

        event.registerLayerDefinition(SwModelLayers.ENDERMAN_HEAD, EndermanHeadModel::createHeadLayer);
    }

    public static LayerDefinition createVillagerBedHeadLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        partdefinition.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 9.0F), PartPose.ZERO);
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public static LayerDefinition createVillagerBedFootLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        partdefinition.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 25).addBox(0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 9.0F), PartPose.ZERO);
        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}
