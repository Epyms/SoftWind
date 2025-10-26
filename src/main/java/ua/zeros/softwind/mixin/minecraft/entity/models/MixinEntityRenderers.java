package ua.zeros.softwind.mixin.minecraft.entity.models;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.changer.mobs.model.vanilla.ModelsToOverride;

import java.util.Map;

@Mixin(EntityRenderers.class)
public class MixinEntityRenderers {

    @Shadow @Final private static Map<EntityType<?>, EntityRendererProvider<?>> PROVIDERS;

    @Inject(method = "register", at = @At("HEAD"), cancellable = true)
    private static <T extends Entity> void register(EntityType<? extends T> entityType, EntityRendererProvider<T> entityRendererProvider, CallbackInfo ci) {
        if (ModelsToOverride.shouldOverride(entityType)) {
            PROVIDERS.put(entityType, ModelsToOverride.getModelRenderProvider(entityType));
            ci.cancel();
        }
    }
}
