package ua.zeros.softwind.mixin.minecraft.entity.render.flat_models;

import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemOverrides.class)
public interface ItemOverridesAccessor {
    @Accessor("properties") ResourceLocation[] getProperties();
}
