package ua.zeros.softwind.interfaces;

import ua.zeros.softwind.server.data.BloodMoonData;

public interface SWBloodMoon {
    void softwind$setBloodMoon(boolean enable);
    BloodMoonData softwind$getBloodMoonData();
    boolean softwind$isBloodMoon();
}
