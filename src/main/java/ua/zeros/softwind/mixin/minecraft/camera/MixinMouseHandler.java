package ua.zeros.softwind.mixin.minecraft.camera;

import com.mojang.blaze3d.Blaze3D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.Input;
import net.minecraft.util.SmoothDouble;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.IEntity;

@SuppressWarnings("DataFlowIssue")
@Mixin(MouseHandler.class)
public abstract class MixinMouseHandler {

    @Shadow private double lastMouseEventTime;
    @Shadow public abstract boolean isMouseGrabbed();
    @Shadow @Final private Minecraft minecraft;
    @Shadow @Final private SmoothDouble smoothTurnX;
    @Shadow private double accumulatedDX;
    @Shadow private double accumulatedDY;
    @Shadow @Final private SmoothDouble smoothTurnY;

    @Inject(method = "turnPlayer", at = @At("HEAD"), cancellable = true)
    public void turnPlayer(CallbackInfo ci) {

        if (!Minecraft.getInstance().options.getCameraType().isFirstPerson() && !Minecraft.getInstance().options.getCameraType().isMirrored()) {
            double d0 = Blaze3D.getTime();
            double d1 = d0 - this.lastMouseEventTime;
            this.lastMouseEventTime = d0;
            if (this.isMouseGrabbed() && this.minecraft.isWindowActive()) {
                double d4 = this.minecraft.options.sensitivity().get() * (double)0.6F + (double)0.2F;
                double d5 = d4 * d4 * d4;
                double d6 = d5 * 8.0D;
                double d2;
                double d3;
                if (this.minecraft.options.smoothCamera) {
                    double d7 = this.smoothTurnX.getNewDeltaValue(this.accumulatedDX * d6, d1 * d6);
                    double d8 = this.smoothTurnY.getNewDeltaValue(this.accumulatedDY * d6, d1 * d6);
                    d2 = d7;
                    d3 = d8;
                } else if (this.minecraft.options.getCameraType().isFirstPerson() && this.minecraft.player.isScoping()) {
                    this.smoothTurnX.reset();
                    this.smoothTurnY.reset();
                    d2 = this.accumulatedDX * d5;
                    d3 = this.accumulatedDY * d5;
                } else {
                    this.smoothTurnX.reset();
                    this.smoothTurnY.reset();
                    d2 = this.accumulatedDX * d6;
                    d3 = this.accumulatedDY * d6;
                }

                this.accumulatedDX = 0.0D;
                this.accumulatedDY = 0.0D;
                int i = 1;
                if (this.minecraft.options.invertYMouse().get()) {
                    i = -1;
                }

                this.minecraft.getTutorial().onMouse(d2, d3);

                /// ////////////////////////////////////////////////////////////////////////////////////////////////////////
                if (this.minecraft.player instanceof IEntity iEntity) {
                    iEntity.softwind$setCameraRot((float) d2, (float) (d3 * i));

                    Input input = this.minecraft.player.input;

                    float forward = softwind$calculateImpulse(input.up, input.down);
                    float left = softwind$calculateImpulse(input.left, input.right);


                    if (forward == 1 && left == 0) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1));
                    }

                    if (forward == -1 && left == 0) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) - 180);
                    }

                    if (forward == 1 && left == 1) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) - 45);
                    }

                    if (forward == 1 && left == -1) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) + 45);
                    }

                    if (forward == -1 && left == 1) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) - 180 + 45);
                    }

                    if (forward == -1 && left == -1) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) - 180 - 45);
                    }

                    if (forward == 0 && left == 1) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) - 90);
                    }

                    if (forward == 0 && left == -1) {
                        this.minecraft.player.turn(0, d3 * (double) i);
                        softwind$smoothRotate(this.minecraft.player, iEntity.softwind$getCameraXRot(1) + 90);
                    }
                }
                /// ////////////////////////////////////////////////////////////////////////////////////////////////////////

            } else {
                this.accumulatedDX = 0.0D;
                this.accumulatedDY = 0.0D;
            }

            ci.cancel();
        }
    }

    @Unique
    private static void softwind$smoothRotate(Player player, float angle) {
        float r = angle - player.getYRot();
        player.setYRot(player.getYRot() + r * 0.15F);
    }

//    @Unique
//    private static void softwind$smoothRotate(Player player, float angle) {
//        float r = angle - player.getYRot() % 360;
//
//        player.setYRot(player.getYRot() + r * 0.15F);
//
//        System.out.println("player: " + player.getYRot() + " input: " + r);
//
////        if (r > 180) {
////            player.setYRot(player.getYRot() - r * 0.15F);
////        } else {
////            player.setYRot(player.getYRot() + r * 0.15F);
////        }
//    }

    @Unique
    private static float softwind$calculateImpulse(boolean key1, boolean key2) {
        if (key1 == key2) {
            return 0.0F;
        } else {
            return key1 ? 1.0F : -1.0F;
        }
    }
}
