package ua.zeros.softwind.interfaces;

public interface IBetterCameraEntity {
    float sw$getCameraXRot(float partialTick);
    float sw$getCameraYRot(float partialTick);
    void sw$setCameraRot(double x, double y);
    void sw$resetCameraRot();
}
