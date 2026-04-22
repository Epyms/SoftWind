package ua.zeros.softwind.interfaces;

import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.registries.ProfessionVisualsType;

public interface VillagerVariant {
    void sw$setVillagerWoolVariant(VillagerSkinColorVariant variant);
    VillagerSkinColorVariant sw$getVillagerWoolVariant();

   ProfessionVisualsType sw$getVillagerProfessionVisual();
   void sw$setVillagerProfessionVisual(ProfessionVisualsType visuals);
}
