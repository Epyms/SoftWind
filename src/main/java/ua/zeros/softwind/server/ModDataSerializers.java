package ua.zeros.softwind.server;

import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import ua.zeros.softwind.enums.VillagerProfessionVariant;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.enums.WolfVariant;

public class ModDataSerializers {

    public static final EntityDataSerializer<VillagerSkinColorVariant> VILLAGER_SKIN_VARIANT = EntityDataSerializer.simpleEnum(VillagerSkinColorVariant.class);
    public static final EntityDataSerializer<VillagerProfessionVariant> VILLAGER_PROFESSION_VARIANT = EntityDataSerializer.simpleEnum(VillagerProfessionVariant.class);
    public static final EntityDataSerializer<WolfVariant> WOLF_VARIANT = EntityDataSerializer.simpleEnum(WolfVariant.class);

    public static void register() {
        EntityDataSerializers.registerSerializer(VILLAGER_SKIN_VARIANT);
        EntityDataSerializers.registerSerializer(VILLAGER_PROFESSION_VARIANT);
        EntityDataSerializers.registerSerializer(WOLF_VARIANT);
    }
}
