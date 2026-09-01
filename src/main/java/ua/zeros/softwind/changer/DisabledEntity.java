package ua.zeros.softwind.changer;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import ua.zeros.softwind.changer.data_config.DataLoader;

import java.util.HashSet;
import java.util.Set;

public class DisabledEntity {
    private static final Set<EntityType<?>> DISABLED_ENTITY = new HashSet<>();

    private static void addAll() {
        Set<EntityType<?>> disabledEntity = Set.of(
                EntityType.SNIFFER,
                EntityType.CAMEL,
                EntityType.TRADER_LLAMA,
//            EntityType.LLAMA,
                EntityType.PHANTOM,
                EntityType.WARDEN,
                EntityType.ENDERMITE,
                EntityType.VINDICATOR,
                EntityType.STRIDER,
                EntityType.RAVAGER,
                EntityType.ALLAY,
                EntityType.SALMON,
                EntityType.TROPICAL_FISH,
//                EntityType.PUFFERFISH,
                EntityType.PANDA,
                EntityType.WITCH
//            EntityType.SLIME
        );

        DISABLED_ENTITY.addAll(disabledEntity);
        DataLoader.addAllDisabledEntity(DISABLED_ENTITY);
    }

    static {
        addAll();
    }

    public static boolean isDisabled(Entity entity) {
        return entity == null || (DISABLED_ENTITY.contains(entity.getType()));
    }
}
