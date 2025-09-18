package ua.zeros.softwind.entity.entityType;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.item.ModItems;

public class GlowGlassItemFrame extends GlassItemFrame {
    public GlowGlassItemFrame(Level level, BlockPos blockPos, Direction direction) {
         super(ModEntityType.GLOW_GLASS_ITEM_FRAME.get(), level, blockPos, direction);
    }

    public GlowGlassItemFrame(EntityType<? extends GlassItemFrame> entityType, Level level) {
        super(entityType, level);
    }

    protected ItemStack getFrameItemStack() {
        return new ItemStack(ModItems.GLOW_GLASS_ITEM_FRAME.get());
    }
}
