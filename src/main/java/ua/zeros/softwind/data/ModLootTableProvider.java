package ua.zeros.softwind.data;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;

public class ModLootTableProvider extends LootTableProvider {
    public ModLootTableProvider(PackOutput packOutput) {
        super(packOutput, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModBLockLootTable::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(VanillaBLockLootTable::new, LootContextParamSets.BLOCK))
        );
    }
}
