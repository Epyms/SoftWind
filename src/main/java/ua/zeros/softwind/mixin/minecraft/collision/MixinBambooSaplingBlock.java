package ua.zeros.softwind.mixin.minecraft.collision;

import net.minecraft.world.level.block.BambooSaplingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(BambooSaplingBlock.class)
public class MixinBambooSaplingBlock {
    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static BlockBehaviour.Properties modifyProperties(BlockBehaviour.Properties properties) {
        return properties.offsetType(BlockBehaviour.OffsetType.NONE);
    }
}
