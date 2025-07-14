package ua.zeros.softwind.data;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.server.ModProperties;
import ua.zeros.softwind.item.ModItems;

import java.util.Collections;
import java.util.Set;

public class VanillaBLockLootTable extends BlockLootSubProvider {

    private static final Set<Item> EXPLOSION_RESISTANT = Collections.emptySet();

    protected VanillaBLockLootTable() {
        super(EXPLOSION_RESISTANT, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    protected void generate() {
//        this.dropSelf(Blocks.RED_BED);

        add(Blocks.RED_BED, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.RED_BED)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.RED_BED)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModProperties.VILLAGER, false)
                                                .hasProperty(BlockStateProperties.BED_PART, BedPart.HEAD))
                                )))

                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.ROUGH_BED.get())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.RED_BED)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModProperties.VILLAGER, true)
                                                .hasProperty(BlockStateProperties.BED_PART, BedPart.HEAD))
                                )))
        );


    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return Set.of(Blocks.RED_BED);
    }
}
