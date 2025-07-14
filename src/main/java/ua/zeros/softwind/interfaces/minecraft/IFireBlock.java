package ua.zeros.softwind.interfaces.minecraft;

import net.minecraft.world.level.block.Block;

public interface IFireBlock {
    void softwind$setFlammable(Block block, int flammableChance, int burnSpeed);
}
