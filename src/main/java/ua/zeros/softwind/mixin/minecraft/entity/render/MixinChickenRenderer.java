package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.renderer.entity.ChickenRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Chicken;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.interfaces.IChicken;

@Mixin(ChickenRenderer.class)
public class MixinChickenRenderer {

    @Shadow @Final
    private static ResourceLocation CHICKEN_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/chicken.png");
    @Unique
    private static final ResourceLocation SW$CHICKEN_LOCATION_EGG_READY = ResourceLocation.withDefaultNamespace("textures/entity/chicken_egg_ready.png");

    @SuppressWarnings({"AddedMixinMembersNamePattern", "MissingUnique"})
    public ResourceLocation getTextureLocation(Chicken chicken) {
        boolean haveEgg = chicken instanceof IChicken iChicken && iChicken.softwind$haveEgg();
        return haveEgg ? SW$CHICKEN_LOCATION_EGG_READY : CHICKEN_LOCATION;
    }
}
