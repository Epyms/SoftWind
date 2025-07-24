package ua.zeros.softwind.interfaces;

import ua.zeros.softwind.enums.VillagerProfessionVariant;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;

public interface VillagerVariant {
    void softwind$setVillagerWoolVariant(VillagerSkinColorVariant variant);
    VillagerSkinColorVariant softwind$getVillagerWoolVariant();

    void softwind$setVillagerProfessionVariant(VillagerProfessionVariant variant);
    VillagerProfessionVariant softwind$getVillagerProfessionVariant();
}
