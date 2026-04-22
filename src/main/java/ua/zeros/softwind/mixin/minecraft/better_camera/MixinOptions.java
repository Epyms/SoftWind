package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.IBetterCameraEntity;

// встановлює кути камери в напряму погляду, коли вмикається камера від третього обличчя
@Mixin(Options.class)
public class MixinOptions {
    @Inject(method = "setCameraType", at = @At("RETURN"))
    public void setCameraType(CameraType cameraType, CallbackInfo ci) {
        if (cameraType == CameraType.THIRD_PERSON_BACK && Minecraft.getInstance().cameraEntity instanceof IBetterCameraEntity betterCamera) {
            betterCamera.sw$resetCameraRot();
        }
    }
}
