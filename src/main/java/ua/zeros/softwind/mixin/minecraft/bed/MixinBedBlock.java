package ua.zeros.softwind.mixin.minecraft.bed;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.SWLevelData;

// Скасовує можливість лягти на ліжко під час Кривавого Місяця
@Mixin(BedBlock.class)
public class MixinBedBlock {
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    public void onUse(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        if (!level.isClientSide() && level instanceof SWLevelData iBloodMoon && iBloodMoon.sw$isBloodMoon()) {
            player.displayClientMessage(Component.translatable("block.softwind.blood_moon_bed_problem").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)), true);
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }

    @Inject(method = "getRenderShape", at = @At("HEAD"), cancellable = true)
    public void getRenderShape(BlockState p_51567_, CallbackInfoReturnable<RenderShape> cir) {
        cir.setReturnValue(RenderShape.MODEL);
    }
}
