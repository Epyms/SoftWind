package ua.zeros.softwind.interfaces.minecraft;

public interface CustomPrimaryLevelData {
    void sw$setFarlandsStart(int farlandsStart); // відстань початку Далеких Земель
    int sw$getFarlandsStart(); // відстань початку Далеких Земель
    void sw$setThunderWanderingTraderSpawnDelay(int delay); // Встановлює затримку спавну для мандрівного крамаря під час грози
    int sw$getThunderWanderingTraderSpawnDelay();
}
