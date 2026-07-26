package ua.zeros.softwind.mixin.minecraft;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import ua.zeros.softwind.tags.SwTags;

// Додає тег, для ефективності добування блока ножицями
@Mixin(ShearsItem.class)
public class MixinShearsItem {
    @ModifyExpressionValue(method = "getDestroySpeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/tags/TagKey;)Z"))
    public boolean getDestroySpeed(boolean original, ItemStack stack, BlockState state) {
        return original || state.is(SwTags.SHEARS_MINEABLE);
    }
}
