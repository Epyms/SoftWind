package ua.zeros.softwind.entity;

import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.client.event.EntityRenderersEvent;
import ua.zeros.softwind.changer.mobs.model.vanilla.wolf.WolfArmorModel;
import ua.zeros.softwind.entity.layers.models.EndermanHeadModel;
import ua.zeros.softwind.entity.layers.models.HatModel;
import ua.zeros.softwind.entity.renderer.ModSignRenderer;

@SuppressWarnings("CodeBlock2Expr")
public class SwLayerDefinitions {
    public static void createRoots(EntityRenderersEvent.RegisterLayerDefinitions event) {
        LayerDefinition layerdefinition = ModSignRenderer.createSignLayer();
        WoodType.values().forEach((woodType) -> {
            event.registerLayerDefinition(SwModelLayers.createSignModelName(woodType), () -> layerdefinition);
        });

        LayerDefinition layerdefinition2 = HangingSignRenderer.createHangingSignLayer();
        WoodType.values().forEach((woodType) -> {
            event.registerLayerDefinition(SwModelLayers.createHangingSignModelName(woodType), () -> layerdefinition2);
        });

        event.registerLayerDefinition(SwModelLayers.WOLF_ARMOR, () -> LayerDefinition.create(WolfArmorModel.createBodyLayer(new CubeDeformation(0.2F)), 64, 32));
        event.registerLayerDefinition(SwModelLayers.FARMER_HAT, () -> LayerDefinition.create(HatModel.createBodyLayer(), 64, 80));

        event.registerLayerDefinition(SwModelLayers.ENDERMAN_HEAD, EndermanHeadModel::createHeadLayer);
    }
}
