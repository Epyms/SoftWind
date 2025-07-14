package ua.zeros.softwind.mixin.minecraft;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.interfaces.minecraft.IFireBlock;

@Mixin(FireBlock.class)
public class MixinFireBlock implements IFireBlock {

    @Shadow private final Object2IntMap<Block> igniteOdds = new Object2IntOpenHashMap<>();
    @Shadow private final Object2IntMap<Block> burnOdds = new Object2IntOpenHashMap<>();

    @Unique
    public void softwind$setFlammable(Block block, int flammableChance, int burnSpeed) {
        if (block == Blocks.AIR) {
            throw new IllegalArgumentException("Tried to set air on fire... This is bad.");
        } else {
            this.igniteOdds.put(block, flammableChance);
            this.burnOdds.put(block, burnSpeed);
        }
        System.out.printf("[%s] IFireBlock#setFlammable block: %s, flammableChance: %s, burnSpeed: %s \n", SoftWind.MODID, block.getDescriptionId(), flammableChance, burnSpeed);
    }
}
