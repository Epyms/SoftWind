package ua.zeros.softwind.interfaces;

import ua.zeros.softwind.server.data.BloodMoonData;
import ua.zeros.softwind.server.data.PipeManagerData;

public interface SWLevelData {
    void sw$setBloodMoon(boolean enable);
    BloodMoonData sw$getBloodMoonData();
    boolean sw$isBloodMoon();

    PipeManagerData sw$getPipeManagerData();
}
