package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.network.chat.CommonComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Options.class)
public class MixinOptions {
    @Unique
    private final OptionInstance<Integer> sw$fakeMipmapLevels = new OptionInstance<>("options.mipmapLevels", OptionInstance.noTooltip(), (p_232033_, p_232034_) -> CommonComponents.optionStatus(p_232033_, false), new OptionInstance.IntRange(0, 4), 0, (p_268254_) -> {});

    @Inject(method = "mipmapLevels", at = @At("HEAD"), cancellable = true)
    public void mipmapLevels(CallbackInfoReturnable<OptionInstance<Integer>> cir) {
        cir.setReturnValue(this.sw$fakeMipmapLevels);
    }
}
