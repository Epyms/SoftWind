package ua.zeros.softwind.mixin.minecraft.entity.villager;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import ua.zeros.softwind.changer.mobs.ModVillagerTrades;

import java.util.Map;

@SuppressWarnings("unused")
@Mixin(VillagerTrades.class)
public abstract class MixinVillagerTrades {
    @Shadow @Final
    public static final Map<VillagerProfession, Int2ObjectMap<VillagerTrades.ItemListing[]>> TRADES = ModVillagerTrades.TRADES;
    @Shadow @Final
    public static final Int2ObjectMap<VillagerTrades.ItemListing[]> WANDERING_TRADER_TRADES = ModVillagerTrades.WANDERING_TRADER_TRADES;
}
