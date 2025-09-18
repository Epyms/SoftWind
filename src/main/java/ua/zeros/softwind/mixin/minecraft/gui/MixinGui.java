package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.*;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Gui.class)
public class MixinGui {

    @Shadow
    @Final
    protected Minecraft minecraft;

    // приціл буде відображатися у всіх режимах камери крім вигляду з переду
    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    public boolean renderCrosshair(CameraType instance) {
        return instance != CameraType.THIRD_PERSON_FRONT;
    }

    // Вимикає рендер індикатора атаки під прицілом
    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;"))
    public Object renderCrosshair(OptionInstance<?> instance) {
        if (instance == this.minecraft.options.attackIndicator()) return AttackIndicatorStatus.OFF;
        return instance.get();
    }
}
