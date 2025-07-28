package ua.zeros.softwind.changer;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class DisableBlockEntityRender {
    private static final Set<BlockEntityType<? extends BlockEntity>> DISABLED_ENTITY_RENDERERS = Set.of(
            BlockEntityType.CHEST,
            BlockEntityType.ENDER_CHEST,
            BlockEntityType.TRAPPED_CHEST
    );

    public static  <T extends BlockEntity> boolean isDisabled(BlockEntityType<? extends T> blockEntityType) {
        return (DISABLED_ENTITY_RENDERERS.contains(blockEntityType));
    }
}
