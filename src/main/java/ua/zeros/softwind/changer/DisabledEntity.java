package ua.zeros.softwind.changer;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import java.util.Set;

public class DisabledEntity {
    private static final Set<EntityType<?>> DISABLED_ENTITY = Set.of(
            EntityType.SNIFFER,
            EntityType.CAMEL,
            EntityType.TRADER_LLAMA,
            EntityType.LLAMA,
            EntityType.PHANTOM,
            EntityType.WARDEN,
            EntityType.ENDERMITE,
            EntityType.VINDICATOR,
            EntityType.STRIDER,
            EntityType.RAVAGER,
            EntityType.ALLAY,
            EntityType.SALMON,
            EntityType.TROPICAL_FISH,
            EntityType.PUFFERFISH,
            EntityType.PANDA,
            EntityType.WITCH,
            EntityType.SLIME
    );

    @SuppressWarnings("DataFlowIssue")
    public static boolean isDisabled(Entity entity) {
        if (entity == null) {
            System.out.println("isDisabled == null");
        }
        return (DISABLED_ENTITY.contains(entity.getType()));
    }
}
