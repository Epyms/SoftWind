package ua.zeros.softwind.changer;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import ua.zeros.softwind.changer.data_config.DataLoader;

import java.util.HashSet;
import java.util.Set;

public class DisableBlockEntityRender {
    private static final Set<BlockEntityType<? extends BlockEntity>> DISABLED_ENTITY_RENDERERS = new HashSet<>();

    private static void addAll() {
        Set<BlockEntityType<? extends BlockEntity>> disabledEntityRenderers = Set.of(
                BlockEntityType.CHEST,
                BlockEntityType.ENDER_CHEST,
                BlockEntityType.TRAPPED_CHEST,
                BlockEntityType.BED
        );

        DISABLED_ENTITY_RENDERERS.addAll(disabledEntityRenderers);
        DataLoader.addAllDisabledBlockEntityRenderer(DISABLED_ENTITY_RENDERERS);
    }

    static {
        addAll();
    }

    public static  <T extends BlockEntity> boolean isDisabled(BlockEntityType<? extends T> blockEntityType) {
        return (DISABLED_ENTITY_RENDERERS.contains(blockEntityType));
    }
}
