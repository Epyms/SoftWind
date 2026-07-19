package ua.zeros.softwind.server.sync;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.enums.BeePrideVariant;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.enums.WolfVariant;
import ua.zeros.softwind.registries.ProfessionVisualsType;

import java.util.Optional;

public class ModEntityDataSerializers {
    public static final EntityDataSerializer<VillagerSkinColorVariant> VILLAGER_SKIN_VARIANT = EntityDataSerializer.simpleEnum(VillagerSkinColorVariant.class);
    public static final EntityDataSerializer<BeePrideVariant> BEE_PRIDE_VARIANT = EntityDataSerializer.simpleEnum(BeePrideVariant.class);
    public static final EntityDataSerializer<WolfVariant> WOLF_VARIANT = EntityDataSerializer.simpleEnum(WolfVariant.class);

//    public static final EntityDataSerializer<Optional<CarriedEntity>> OPTIONAL_ENTITY_TYPE = ModEntityDataSerializers.simple(CarriedEntity::write, CarriedEntity::read);
    public static final EntityDataSerializer<Optional<CarriedEntity>> OPTIONAL_ENTITY_TYPE = EntityDataSerializer.optional(CarriedEntity::write, CarriedEntity::read);

    public static final EntityDataSerializer<ProfessionVisualsType> VILLAGER_PROFESSION_VISUAL = new EntityDataSerializer<>() {
        @Override
        public void write(FriendlyByteBuf buf, @NotNull ProfessionVisualsType value) {
            ResourceLocation id = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getKey(value);
            buf.writeResourceLocation(id != null ? id : ProfessionVisualsType.EMPTY.getId());
        }

        @Override
        public @NotNull ProfessionVisualsType read(FriendlyByteBuf buf) {
            // Зчитуємо ID і шукаємо об'єкт у вашій мапі/реєстрі
            ResourceLocation id = buf.readResourceLocation();
            ProfessionVisualsType visuals = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getValue(id);
            return visuals != null ? visuals : ProfessionVisualsType.EMPTY.get();
        }

        @Override
        public @NotNull ProfessionVisualsType copy(@NotNull ProfessionVisualsType value) {
            return value; // Об'єкти візуалів зазвичай незмінні (immutable)
        }
    };

    public static void register() {
        EntityDataSerializers.registerSerializer(VILLAGER_SKIN_VARIANT);
        EntityDataSerializers.registerSerializer(WOLF_VARIANT);
        EntityDataSerializers.registerSerializer(OPTIONAL_ENTITY_TYPE);
        EntityDataSerializers.registerSerializer(VILLAGER_PROFESSION_VISUAL);
        EntityDataSerializers.registerSerializer(BEE_PRIDE_VARIANT);
    }
}
