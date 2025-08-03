package ua.zeros.softwind.mixin.minecraft.axe_strippables;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

// Створює accessor для додавання strippable блоків сокирою
@Mixin(AxeItem.class)
public interface AxeItemAccessor {
    @Accessor("STRIPPABLES")
    static Map<Block, Block> getStrippables() {
        throw new UnsupportedOperationException();
    }
}
