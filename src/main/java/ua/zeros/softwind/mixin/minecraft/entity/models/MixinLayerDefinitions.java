package ua.zeros.softwind.mixin.minecraft.entity.models;

import net.minecraft.client.model.geom.LayerDefinitions;
import net.minecraft.client.model.geom.ModelLayerLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import ua.zeros.softwind.changer.mobs.model.vanilla.ModelsToOverride;

@Mixin(LayerDefinitions.class)
public class MixinLayerDefinitions {


    @ModifyArg(
            method = "createRoots",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/google/common/collect/ImmutableMap$Builder;put(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableMap$Builder;"
            ),
            index = 1
    )
    private static Object modifyFrogModelLayer(Object key, Object value) {
        return ModelsToOverride.shouldOverride((ModelLayerLocation)key) ? ModelsToOverride.getModelLayerDefinition((ModelLayerLocation)key) : value;
    }

}
