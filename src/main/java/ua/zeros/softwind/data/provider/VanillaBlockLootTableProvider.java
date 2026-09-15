package ua.zeros.softwind.data.provider;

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
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.functions.CopyNbtFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.nbt.ContextNbtProvider;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.data.ModBuiltInLootTables;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.item.ModItems;

import java.util.Collections;
import java.util.Set;

public class VanillaBlockLootTableProvider extends BlockLootSubProvider {

    private static final Set<Item> EXPLOSION_RESISTANT = Collections.emptySet();

    public VanillaBlockLootTableProvider() {
        super(EXPLOSION_RESISTANT, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    protected void generate() {
//        this.dropSelf(Blocks.RED_BED);

        this.dropSelf(Blocks.MUSHROOM_STEM);
        this.dropSelf(Blocks.BROWN_MUSHROOM_BLOCK);
        this.dropSelf(Blocks.RED_MUSHROOM_BLOCK);

        /// Залишено лут для старих червоних ліжок, бо у селищах стоять саме вони, і якщо прибрати це з них буде випадати звичайне червоне ліжко замість грубих
        add(Blocks.RED_BED, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.RED_BED)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.RED_BED)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.VILLAGER, false)
                                                .hasProperty(BlockStateProperties.BED_PART, BedPart.HEAD))
                                )))

                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.ROUGH_BED.get())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.RED_BED)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.VILLAGER, true)
                                                .hasProperty(BlockStateProperties.BED_PART, BedPart.HEAD))
                                )))
        );

        add(Blocks.YELLOW_BED, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.YELLOW_BED)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.YELLOW_BED)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.VILLAGER, false)
                                                .hasProperty(BlockStateProperties.BED_PART, BedPart.HEAD))
                                )))

                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.ROUGH_BED.get())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.YELLOW_BED)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.VILLAGER, true)
                                                .hasProperty(BlockStateProperties.BED_PART, BedPart.HEAD))
                                )))
        );

        add(Blocks.DECORATED_POT, this::createDecoratedPotTable);
    }

    private LootTable.Builder createDecoratedPotTable(Block block) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootTableReference.lootTableReference(ModBuiltInLootTables.DECORATED_POD)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DECORATED_POT)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(BlockStateProperties.CRACKED, true)))))

                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(block)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DECORATED_POT)
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(BlockStateProperties.CRACKED, false)))
                                .apply(CopyNbtFunction.copyData(ContextNbtProvider.BLOCK_ENTITY).copy("sherds", "BlockEntityTag.sherds"))));



    }

//    private LootTable.Builder createDecoratedPotTable(Block block) {
//        return LootTable.lootTable()
//                .withPool(LootPool.lootPool()
//                        .setRolls(ConstantValue.exactly(1.0F))
//                        .add(DynamicLoot.dynamicEntry(DecoratedPotBlock.SHERDS_DYNAMIC_DROP_ID)
//                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DECORATED_POT)
//                                        .setProperties(StatePropertiesPredicate.Builder.properties()
//                                                .hasProperty(BlockStateProperties.CRACKED, false)))
//                                .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ItemTags.BREAKS_DECORATED_POTS)))
//                                .when(HAS_NO_SILK_TOUCH)
//                                .otherwise(LootItem.lootTableItem(block).apply(CopyNbtFunction.copyData(ContextNbtProvider.BLOCK_ENTITY).copy("sherds", "BlockEntityTag.sherds")))));
//    }

    ///  ОБОВ'ЯЗКОВО ДОДАТИ СЮДИ БЛОК ПЕРЕД ГЕНЕРАЦІЄЮ ТАБЛИЦІ ЛУТУ ////////////////////////////////////////////////////
    ///  якщо не додати буде помилка, що реєструється не блок  /////////////////////////////////////////////////////////
    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return Set.of(Blocks.MUSHROOM_STEM, Blocks.BROWN_MUSHROOM_BLOCK, Blocks.RED_MUSHROOM_BLOCK, Blocks.RED_BED, Blocks.YELLOW_BED, Blocks.DECORATED_POT);
    }
}
