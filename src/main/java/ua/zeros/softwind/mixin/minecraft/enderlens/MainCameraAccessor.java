package ua.zeros.softwind.mixin.minecraft.enderlens;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Camera.class)
public interface MainCameraAccessor {
    @Invoker("setRotation")
    void setRot(float p_90573_, float p_90574_);
}
