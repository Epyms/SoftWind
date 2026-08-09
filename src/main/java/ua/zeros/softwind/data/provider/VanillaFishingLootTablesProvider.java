package ua.zeros.softwind.data.provider;

import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;

import java.util.function.BiConsumer;

public class VanillaFishingLootTablesProvider implements LootTableSubProvider {

    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer) {
        consumer.accept(BuiltInLootTables.FISHING_FISH, fishingFishLootTable());

//        consumer.accept(BuiltInLootTables.FISHING_JUNK, LootTable.lootTable().withPool(
//                LootPool.lootPool()
//                        .add(LootItem.lootTableItem(Blocks.LILY_PAD).setWeight(17))
//                        .add(LootItem.lootTableItem(Items.LEATHER_BOOTS).setWeight(10).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.0F, 0.9F))))
//                        .add(LootItem.lootTableItem(Items.LEATHER).setWeight(10)).add(LootItem.lootTableItem(Items.BONE).setWeight(10))
//                        .add(LootItem.lootTableItem(Items.POTION).setWeight(10).apply(SetPotionFunction.setPotion(Potions.WATER)))
//                        .add(LootItem.lootTableItem(Items.STRING).setWeight(5))
//                        .add(LootItem.lootTableItem(Items.FISHING_ROD).setWeight(2).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.0F, 0.9F))))
//                        .add(LootItem.lootTableItem(Items.BOWL).setWeight(10))
//                        .add(LootItem.lootTableItem(Items.STICK).setWeight(5))
//                        .add(LootItem.lootTableItem(Items.INK_SAC).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(10.0F))))
//                        .add(LootItem.lootTableItem(Blocks.TRIPWIRE_HOOK).setWeight(10))
//                        .add(LootItem.lootTableItem(Items.ROTTEN_FLESH).setWeight(10))
//                        .add(LootItem.lootTableItem(Blocks.BAMBOO).when(VanillaFishingLoot.IN_JUNGLE.or(VanillaFishingLoot.IN_SPARSE_JUNGLE).or(VanillaFishingLoot.IN_BAMBOO_JUNGLE)).setWeight(10))
//        ));
//
//        consumer.accept(BuiltInLootTables.FISHING_TREASURE, LootTable.lootTable().withPool(
//                LootPool.lootPool()
//                        .add(LootItem.lootTableItem(Items.NAME_TAG))
//                        .add(LootItem.lootTableItem(Items.SADDLE))
//                        .add(LootItem.lootTableItem(Items.BOW).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.0F, 0.25F))).apply(EnchantWithLevelsFunction.enchantWithLevels(ConstantValue.exactly(30.0F)).allowTreasure()))
//                        .add(LootItem.lootTableItem(Items.FISHING_ROD).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.0F, 0.25F))).apply(EnchantWithLevelsFunction.enchantWithLevels(ConstantValue.exactly(30.0F)).allowTreasure()))
//                        .add(LootItem.lootTableItem(Items.BOOK).apply(EnchantWithLevelsFunction.enchantWithLevels(ConstantValue.exactly(30.0F)).allowTreasure()))
//                        .add(LootItem.lootTableItem(Items.NAUTILUS_SHELL))
//        ));
    }

    public static LootTable.Builder fishingFishLootTable() {
        return LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(Items.COD).setWeight(60))
                .add(LootItem.lootTableItem(Items.PUFFERFISH).setWeight(13)
                ));
    }
}
