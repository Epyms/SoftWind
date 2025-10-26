package ua.zeros.softwind.mixin.minecraft.farmland_trample;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirtPathBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

// Виправляє зміну колізії блока яка береться з FarmBlock.SHAPE де вона змінена на повний блок
@SuppressWarnings("unused")
@Mixin(DirtPathBlock.class)
public class MixinDirtPathBlock {
    @Shadow @Final protected static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.0D, 16.0D);
}
