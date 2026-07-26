package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Options.class)
public class MixinOptions {
    @Unique private OptionInstance<Integer> sw$fakeMipmapLevels;
    @Unique private OptionInstance<Integer> sw$guiScale;

    @Inject(method = "mipmapLevels", at = @At("HEAD"), cancellable = true)
    public void mipmapLevels(CallbackInfoReturnable<OptionInstance<Integer>> cir) {
        cir.setReturnValue(this.sw$fakeMipmapLevels == null ? this.sw$createMipmapOption() : this.sw$fakeMipmapLevels);
    }

    @Inject(method = "guiScale", at = @At("HEAD"), cancellable = true)
    public void guiScale(CallbackInfoReturnable<OptionInstance<Integer>> cir) {
        cir.setReturnValue(this.sw$guiScale ==  null ? this.sw$createGuiScaleOption() : this.sw$guiScale);
    }

    @Unique
    private OptionInstance<Integer> sw$createMipmapOption() {
        OptionInstance<Integer> optionInstance = new OptionInstance<>("options.mipmapLevels", OptionInstance.noTooltip(), (p_232033_, p_232034_) -> CommonComponents.optionStatus(p_232033_, false), new OptionInstance.IntRange(0, 4), 0, (p_268254_) -> {});
        this.sw$fakeMipmapLevels = optionInstance;
        return optionInstance;
    }

    @Unique
    private OptionInstance<Integer> sw$createGuiScaleOption() {
        OptionInstance<Integer> optionInstance =  new OptionInstance<>("options.guiScale", OptionInstance.noTooltip(),
                (text, value) -> value == 0 ? Component.translatable("options.guiScale.auto") : Component.literal(Integer.toString(value)),
                new OptionInstance.ClampingLazyMaxIntRange(0, () -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    return !minecraft.isRunning() ? 2147483646 : minecraft.getWindow().calculateScale(0, minecraft.isEnforceUnicode());
                }, 2147483646), 3, (p_270071_) -> {});
        this.sw$guiScale = optionInstance;
        return optionInstance;
    }
}
