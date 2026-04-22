package ua.zeros.softwind.interfaces;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public interface IBetterCamera {
    HitResult sw$pickWithOffset(double pickRange, boolean fluid);
    boolean sw$isPlayerTransparent(Entity player);
    float sw$getPickRangeDepth();
    Vec3 sw$getViewVector();

}
