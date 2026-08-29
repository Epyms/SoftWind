package ua.zeros.softwind.data;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import ua.zeros.softwind.data.provider.*;

import java.util.List;
import java.util.Set;

public class ModLootTableSubProvider extends LootTableProvider {
    public ModLootTableSubProvider(PackOutput packOutput) {
        super(packOutput, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModGiftLootTablesProvider::new, LootContextParamSets.GIFT),
                new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(VanillaBlockLootTableProvider::new, LootContextParamSets.BLOCK),

                new LootTableProvider.SubProviderEntry(VanillaGiftLootTablesProvider::new, LootContextParamSets.GIFT),
                new LootTableProvider.SubProviderEntry(VanillaBarterLootTablesProvider::new, LootContextParamSets.PIGLIN_BARTER),
                new LootTableProvider.SubProviderEntry(VanillaFishingLootTablesProvider::new, LootContextParamSets.FISHING),

                new LootTableProvider.SubProviderEntry(ModEntitiesLootTablesProvider::new, LootContextParamSets.ENTITY))
        );
    }
}
