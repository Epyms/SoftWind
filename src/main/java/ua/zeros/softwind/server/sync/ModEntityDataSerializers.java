package ua.zeros.softwind.server.sync;

import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import ua.zeros.softwind.enums.VillagerProfessionVariant;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.enums.WolfVariant;

import java.util.Optional;

public class ModEntityDataSerializers {
    public static final EntityDataSerializer<VillagerSkinColorVariant> VILLAGER_SKIN_VARIANT = EntityDataSerializer.simpleEnum(VillagerSkinColorVariant.class);
    public static final EntityDataSerializer<VillagerProfessionVariant> VILLAGER_PROFESSION_VARIANT = EntityDataSerializer.simpleEnum(VillagerProfessionVariant.class);
    public static final EntityDataSerializer<WolfVariant> WOLF_VARIANT = EntityDataSerializer.simpleEnum(WolfVariant.class);

//    public static final EntityDataSerializer<Optional<CarriedEntity>> OPTIONAL_ENTITY_TYPE = ModEntityDataSerializers.simple(CarriedEntity::write, CarriedEntity::read);
    public static final EntityDataSerializer<Optional<CarriedEntity>> OPTIONAL_ENTITY_TYPE = EntityDataSerializer.optional(CarriedEntity::write, CarriedEntity::read);

    static {
        EntityDataSerializers.registerSerializer(VILLAGER_SKIN_VARIANT);
        EntityDataSerializers.registerSerializer(VILLAGER_PROFESSION_VARIANT);
        EntityDataSerializers.registerSerializer(WOLF_VARIANT);
        EntityDataSerializers.registerSerializer(OPTIONAL_ENTITY_TYPE);
    }

//    public static final DeferredRegister<EntityDataSerializer<?>> ENTITY_DATA_SERIALIZERS  = DeferredRegister.create(ForgeRegistries.ENTITY_DATA_SERIALIZERS.get(), SoftWind.MODID);
//    public static final RegistryObject<EntityDataSerializer<Optional<CarriedEntity>>> OPTIONAL_ENTITY_TYPE = ENTITY_DATA_SERIALIZERS.register("carried_entity", () -> ModEntityDataSerializers.simple(CarriedEntity::write, CarriedEntity::read));
//
//    public static final RegistryObject<EntityDataSerializer<VillagerSkinColorVariant>> VILLAGER_SKIN_VARIANT = ENTITY_DATA_SERIALIZERS.register("villager_skin_variant", () -> EntityDataSerializer.simpleEnum(VillagerSkinColorVariant.class));
//    public static final RegistryObject<EntityDataSerializer<VillagerProfessionVariant>> VILLAGER_PROFESSION_VARIANT = ENTITY_DATA_SERIALIZERS.register("villager_profession_variant", () -> EntityDataSerializer.simpleEnum(VillagerProfessionVariant.class));
//    public static final RegistryObject<EntityDataSerializer<WolfVariant>> WOLF_VARIANT = ENTITY_DATA_SERIALIZERS.register("wolf_variant", () -> EntityDataSerializer.simpleEnum(WolfVariant.class));
//



//    public static void register() {
//        EntityDataSerializers.registerSerializer(VILLAGER_SKIN_VARIANT);
//        EntityDataSerializers.registerSerializer(VILLAGER_PROFESSION_VARIANT);
//        EntityDataSerializers.registerSerializer(WOLF_VARIANT);
//        EntityDataSerializers.registerSerializer(OPTIONAL_ENTITY_TYPE);
//    }
}
