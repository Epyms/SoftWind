package ua.zeros.softwind.mixin.minecraft.camera;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.render.DebugOverlayRenderer;
import ua.zeros.softwind.interfaces.IEntity;

@Mixin(KeyboardInput.class)
public abstract class MixinKeyboardInput extends Input {


    @Inject(method = "tick", at = @At("RETURN"))
    public void tick(boolean p_234118_, float p_234119_, CallbackInfo ci) {
        if (!Minecraft.getInstance().options.getCameraType().isFirstPerson() && Minecraft.getInstance().player instanceof IEntity iEntity) {
            DebugOverlayRenderer.PlayerYROt = Mth.abs(iEntity.softwind$getCameraXRot(1) % 360);
            DebugOverlayRenderer.InputUp = this.up;
            DebugOverlayRenderer.InputDown = this.down;
            DebugOverlayRenderer.InputLeft = this.left;
            DebugOverlayRenderer.InputRight = this.right;
            this.leftImpulse = 0.0F;
            this.forwardImpulse = this.up || this.down || this.left || this.right ? 1.0F : 0.0F;
            if (p_234118_) {
                this.leftImpulse *= p_234119_;
                this.forwardImpulse *= p_234119_;
            }
        }
    }

}
