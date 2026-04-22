package ua.zeros.softwind.mixin.minecraft.better_camera;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class MixinKeyboardInput extends Input {

    // Змінює логіку розрахунку імпульсу для руху персонажа
    // імпульси розраховується відносно напряму камери від третьої особи
    @Inject(method = "tick", at = @At("RETURN"))
    public void tick(boolean p_234118_, float p_234119_, CallbackInfo ci) {
        if (Minecraft.getInstance().options.getCameraType() == CameraType.THIRD_PERSON_BACK) {
            this.leftImpulse = 0.0F;
            this.forwardImpulse = this.up || this.down || this.left || this.right ? 1.0F : 0.0F;
            if (p_234118_) {
                this.leftImpulse *= p_234119_;
                this.forwardImpulse *= p_234119_;
            }
        }
    }
}
