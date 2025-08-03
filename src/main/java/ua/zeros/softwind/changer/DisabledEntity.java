package ua.zeros.softwind.changer;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import java.util.Set;

public class DisabledEntity {
    private static final Set<EntityType<?>> DISABLED_ENTITY = Set.of(
            EntityType.SNIFFER,
            EntityType.CAMEL,
            EntityType.TRADER_LLAMA,
            EntityType.LLAMA
    );

    public static boolean isDisabled(Entity entity) {
        return (DISABLED_ENTITY.contains(entity.getType()));
    }
}
