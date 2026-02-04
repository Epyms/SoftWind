package ua.zeros.softwind.mixin.minecraft.entity.render.flat_models;

import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ItemOverrides.BakedOverride.class)
public interface BakedOverrideAccessor {
    @Accessor("matchers") ItemOverrides.PropertyMatcher[] getMatchers();
    @Accessor("model") BakedModel getModel();

    @Invoker("<init>") // для доступу до приватного конструктора
    static ItemOverrides.BakedOverride create(ItemOverrides.PropertyMatcher[] matchers, BakedModel model) {
        throw new AssertionError();
    }

    @Invoker("test") boolean test2(float[] p_173486_);
}
