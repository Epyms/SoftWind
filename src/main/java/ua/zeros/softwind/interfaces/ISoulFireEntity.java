package ua.zeros.softwind.interfaces;

public interface ISoulFireEntity {
    void sw$setSyncDataOnSoulFire(boolean onFire);
    void sw$setSecondsOnSoulFire(int ticks);
    int sw$getRemainingSoulFireTicks();
    boolean sw$displaySoulFireAnimation();
    boolean sw$isOnSoulFire();
}
