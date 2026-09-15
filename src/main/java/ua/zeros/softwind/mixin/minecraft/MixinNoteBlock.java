package ua.zeros.softwind.mixin.minecraft;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.NoteBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.interfaces.minecraft.CustomNodeBlockSound;

/// Додає власні звуки до модових блоків
@Mixin(NoteBlock.class)
public class MixinNoteBlock {
    @Redirect(method = "triggerEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;playSeededSound(Lnet/minecraft/world/entity/player/Player;DDDLnet/minecraft/core/Holder;Lnet/minecraft/sounds/SoundSource;FFJ)V"))
    public void triggerEvent(Level instance, Player player, double x, double y, double z, Holder<SoundEvent> soundEventHolder, SoundSource soundSource, float volume, float pitch, long seed, @Local(argsOnly = true) BlockPos blockPos) {
        if (instance.getBlockState(blockPos.above()).getBlock() instanceof CustomNodeBlockSound customNodeBlockSound) {
            soundEventHolder = customNodeBlockSound.getCustomNoteSound();
        }
        instance.playSeededSound(player, x, y, z, soundEventHolder, soundSource, volume, pitch, seed);
    }
}
