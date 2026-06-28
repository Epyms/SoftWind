package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.structures.MineshaftStructure;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

///  Замінює видалені дошки й деревину темного дуба на смереку
@Mixin(MineshaftStructure.Type.class)
public class MixinMineshaftStructureType {
    @Mutable @Shadow @Final private BlockState woodState;
    @Mutable @Shadow @Final private BlockState planksState;
    @Mutable @Shadow @Final private BlockState fenceState;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void Type(String enumName, int id, String name, Block wood, Block planks, Block fence, CallbackInfo ci) {
        if (enumName.equals("MESA")) {
            this.woodState = Blocks.SPRUCE_WOOD.defaultBlockState();
            this.planksState = Blocks.SPRUCE_PLANKS.defaultBlockState();
            this.fenceState = Blocks.SPRUCE_FENCE.defaultBlockState();
        }
    }
}
