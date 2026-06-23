package ua.zeros.softwind.mixin.minecraft.entity.models;

import net.minecraft.client.model.PiglinHeadModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.mobs.model.vanilla.piglin.ModPiglinModel;

@Mixin(PiglinHeadModel.class)
public class MixinPiglinHeadModel {
    @Inject(method = "createHeadModel", at = @At("HEAD"), cancellable = true)
    private static void createHeadModel(CallbackInfoReturnable<MeshDefinition> cir) {
        MeshDefinition meshdefinition = new MeshDefinition();
        ModPiglinModel.addHead(CubeDeformation.NONE, meshdefinition);
        cir.setReturnValue(meshdefinition);
    }
}
