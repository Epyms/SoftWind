package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.CameraType;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Gui.class)
public class MixinGui {

    // приціл буде відображатися у всіх режимах камери крім вигляду з переду
    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    public boolean renderCrosshair(CameraType instance) {
        return instance != CameraType.THIRD_PERSON_FRONT;
    }
}
