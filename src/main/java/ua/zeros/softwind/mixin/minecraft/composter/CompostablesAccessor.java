package ua.zeros.softwind.mixin.minecraft.composter;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.ComposterBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ComposterBlock.class)
public interface CompostablesAccessor {
    @Invoker("add")
    static void add(float chance, ItemLike itemLike) {
        throw new AssertionError();
    }
}
