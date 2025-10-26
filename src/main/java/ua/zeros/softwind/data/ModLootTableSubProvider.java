package ua.zeros.softwind.data;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import ua.zeros.softwind.data.provider.ModBLockLootTableProvider;
import ua.zeros.softwind.data.provider.ModEntitiesLootTablesProvider;
import ua.zeros.softwind.data.provider.ModGiftLootTablesProvider;
import ua.zeros.softwind.data.provider.VanillaBLockLootTableProvider;

import java.util.List;
import java.util.Set;

public class ModLootTableSubProvider extends LootTableProvider {
    public ModLootTableSubProvider(PackOutput packOutput) {
        super(packOutput, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModGiftLootTablesProvider::new, LootContextParamSets.GIFT),
                new LootTableProvider.SubProviderEntry(ModBLockLootTableProvider::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(VanillaBLockLootTableProvider::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(ModEntitiesLootTablesProvider::new, LootContextParamSets.ENTITY))
        );
    }
}
