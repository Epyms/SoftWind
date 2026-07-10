package ua.zeros.softwind.client.screen;

import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.block.EnderLensBlock;
import ua.zeros.softwind.mixin.minecraft.enderlens.MainCameraAccessor;

public class EnderLensScreen extends Screen {

    private final BlockPos lensPos;
    private final Minecraft minecraft;
    private final Camera camera;

    private Vec3 lensPosOffset = Vec3.ZERO;
    private CameraType oldCameraType;
    private boolean oldBobView;

    private float viewDistance = 50.0F;

    public EnderLensScreen(Minecraft minecraft, BlockPos lensPos) {
        super(Component.literal("EnderLensScreen"));
        this.minecraft = minecraft;
        this.lensPos = lensPos;
        this.camera = minecraft.gameRenderer.getMainCamera();
    }

    @Override
    public void tick() {
        // перевірити чи далеко від EnderLens гравець, і якщо далеко, то закрити екран
        if (this.minecraft.level != null && this.minecraft.player != null) {
            if (!(this.minecraft.level.getBlockState(this.lensPos).getBlock() instanceof EnderLensBlock)) this.onClose();
            if (!this.lensPos.closerToCenterThan(this.minecraft.player.position(), 6)) this.onClose();
        }
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (button == 0) {
            double sensitivity = this.minecraft.options.sensitivity().get() * (double)0.6F + (double)0.2F; // TODO додати залежність плавності обертання від дистанції
            this.setCameraRotation(this.camera.getYRot() + (float) (4.0F * sensitivity * dragX) * 0.15F, Mth.clamp(this.camera.getXRot() + (float) (4.0F * sensitivity * dragY) * 0.15F, 0, 90));
        }
//        else if (button == 1) {
//            Vector3f leftVector = camera.getLeftVector().normalize();
//            Vector3f upVector = camera.getUpVector().normalize();
//            this.lensPosOffset = this.lensPosOffset.add(new Vec3(leftVector.mul((float) -dragX * 2).add(upVector.mul((float) -dragY * 2))));
//        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollValue) {
        this.viewDistance += (float) -scrollValue * ( 20.0F * this.viewDistance / 200.0F );
        // Потрібно тільки для того, щоб при віддаленні проєкціє чанки відразу малювалися і не було пустих місць
        this.setCameraRotation(camera.getYRot() + 0.0001F, camera.getXRot());
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false; // Дозволяє грі працювати у фоні, поки меню відкрите
    }

    @Override
    protected void init() {
        this.setEnabled(true);

        LocalPlayer localPlayer = this.minecraft.player;
        if (localPlayer != null) {
            this.setCameraRotation(localPlayer.getYRot(), 35.0F);
        }
    }

    @Override
    public void onClose() {
        super.onClose();
        this.setEnabled(false);
    }


    @SuppressWarnings("SimplifiableConditionalExpression")
    private void setEnabled(boolean enabled) {
        if (enabled) {
            this.oldCameraType = Minecraft.getInstance().options.getCameraType();
            this.oldBobView = Minecraft.getInstance().options.bobView().get();
        }
        Minecraft.getInstance().options.hideGui = enabled;
        Minecraft.getInstance().options.setCameraType(enabled ? CameraType.THIRD_PERSON_BACK : this.oldCameraType);
        Minecraft.getInstance().options.bobView().set(enabled ? false : oldBobView);
        Minecraft.getInstance().execute(() -> {
            Minecraft client = Minecraft.getInstance();
            if (client.level != null) {
                client.levelRenderer.allChanged();
            }
        });
    }

    private void setCameraRotation(float yRot, float xRot) {
        if (this.camera instanceof MainCameraAccessor mainCameraAccessor) {
            mainCameraAccessor.setRot(yRot, xRot);
        }
    }

    public Vec3 getViewPosition() {
        return this.lensPos.getCenter();
    }

    public Vec3 getLensPosOffset() {
        return this.lensPosOffset;
    }

    public float getViewDistance() {
        return this.viewDistance;
    }

    public static boolean isEnabled() {
        return Minecraft.getInstance().screen instanceof EnderLensScreen;
    }
}
