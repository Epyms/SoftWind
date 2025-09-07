package ua.zeros.softwind.data;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.ModProperties;

import java.util.Collections;
import java.util.Set;

public class ModBLockLootTable extends BlockLootSubProvider {

    // Ванільний data клас
    //VanillaBlockLoot

    // static final Set<Item> EXPLOSION_RESISTANT = Stream.of(Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL, Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD, Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX).map(ItemLike::asItem).collect(Collectors.toSet()Stream.of(Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL, Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD, Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX).map(ItemLike::asItem).collect(Collectors.toSet());
    private static final Set<Item> EXPLOSION_RESISTANT = Collections.emptySet();

    protected ModBLockLootTable() {
//        super(EXPLOSION_RESISTANT, FeatureFlags.REGISTRY.allFlags());
        super(EXPLOSION_RESISTANT, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.CLOTH.get());
        this.dropSelf(ModBlocks.TRUE_MELON.get());
        this.dropSelf(ModBlocks.CARVED_MELON.get());
        this.dropSelf(ModBlocks.CARVED_TRUE_MELON.get());

        // TODO замінити саджанець на жакарандовий
        this.add(ModBlocks.JACARANDA_LEAVES.get(), (block) -> createLeavesDrops(block, Blocks.BIRCH_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.dropSelf(ModBlocks.JACARANDA_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_JACARANDA_LOG.get());
        this.dropSelf(ModBlocks.JACARANDA_PLANKS.get());
        this.dropSelf(ModBlocks.JACARANDA_SLAB.get());
        this.dropSelf(ModBlocks.JACARANDA_STAIRS.get());
        this.dropSelf(ModBlocks.JACARANDA_FENCE.get());
        this.dropSelf(ModBlocks.JACARANDA_GATE.get());
        this.add(ModBlocks.JACARANDA_DOOR.get(), this::createDoorTable);
        this.dropSelf(ModBlocks.JACARANDA_TRAPDOOR.get());
        this.dropSelf(ModBlocks.JACARANDA_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.JACARANDA_BUTTON.get());
        this.dropSelf(ModBlocks.JACARANDA_SIGN.get());
        this.dropSelf(ModBlocks.JACARANDA_HANGING_SIGN.get());

        // TODO замінити саджанець на жакарандовий
        this.add(ModBlocks.WILLOW_LEAVES.get(), (block) -> createLeavesDrops(block, Blocks.BIRCH_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(ModBlocks.WILLOW_VINE.get(), BlockLootSubProvider::createShearsOnlyDrop);
        this.dropSelf(ModBlocks.WILLOW_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_WILLOW_LOG.get());
        this.dropSelf(ModBlocks.WILLOW_PLANKS.get());
        this.dropSelf(ModBlocks.WILLOW_SLAB.get());
        this.dropSelf(ModBlocks.WILLOW_STAIRS.get());
        this.dropSelf(ModBlocks.WILLOW_FENCE.get());
        this.dropSelf(ModBlocks.WILLOW_GATE.get());
        this.add(ModBlocks.WILLOW_DOOR.get(), this::createDoorTable);
        this.dropSelf(ModBlocks.WILLOW_TRAPDOOR.get());
        this.dropSelf(ModBlocks.WILLOW_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.WILLOW_BUTTON.get());
        this.dropSelf(ModBlocks.WILLOW_SIGN.get());
        this.dropSelf(ModBlocks.WILLOW_HANGING_SIGN.get());

        this.dropSelf(ModBlocks.FARLANDS_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_FARLANDS_LOG.get());
        this.dropSelf(ModBlocks.FARLANDS_PLANKS.get());
        this.dropSelf(ModBlocks.FARLANDS_SLAB.get());
        this.dropSelf(ModBlocks.FARLANDS_STAIRS.get());
        this.dropSelf(ModBlocks.FARLANDS_FENCE.get());
        this.dropSelf(ModBlocks.FARLANDS_GATE.get());
        this.add(ModBlocks.FARLANDS_DOOR.get(), this::createDoorTable);
        this.dropSelf(ModBlocks.FARLANDS_TRAPDOOR.get());
        this.dropSelf(ModBlocks.FARLANDS_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.FARLANDS_BUTTON.get());
        this.dropSelf(ModBlocks.FARLANDS_SIGN.get());
        this.dropSelf(ModBlocks.FARLANDS_HANGING_SIGN.get());

        this.dropOther(ModBlocks.SWEET_BERRY_BUSH.get(), ModItems.SWEET_BERRY_BUSH.get());

        this.dropSelf(ModBlocks.ENDER_LENS.get());

        add(ModBlocks.ATTACHED_TRUE_MELON_STEM.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.TRUE_MELON_SEEDS.get())
                                .apply(SetItemCountFunction.setCount(BinomialDistributionGenerator.binomial(3, 0.53333336F))))
                ));

        add(ModBlocks.TRUE_MELON_STEM.get(), LootTable.lootTable().withPool(this.applyExplosionDecay(ModBlocks.TRUE_MELON_STEM.get(), LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ModItems.TRUE_MELON_SEEDS.get()).apply(StemBlock.AGE.getPossibleValues(), (p_249795_) -> SetItemCountFunction.setCount(BinomialDistributionGenerator.binomial(3, (float)(p_249795_ + 1) / 15.0F)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TRUE_MELON_STEM.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(StemBlock.AGE, p_249795_))))))));

        add(ModBlocks.SWEET_BERRY_BUSH.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.SWEET_BERRY_BUSH.get())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.SWEET_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModProperties.SWEET_BERRY_BUSH_GROWN, false)
                                )))
                        .add(LootItem.lootTableItem(Items.SWEET_BERRIES)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.SWEET_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModProperties.SWEET_BERRY_BUSH_GROWN, true)
                                        )).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                ));

        add(ModBlocks.REED.get(), BlockLootSubProvider::createShearsOnlyDrop);

        add(ModBlocks.ANDESITE_ORE.get(), (block) -> createOreDrop(block, Blocks.ANDESITE.asItem(), 1, 4));
        add(ModBlocks.DIORITE_ORE.get(), (block) -> createOreDrop(block, Blocks.DIORITE.asItem(), 1, 4));
        add(ModBlocks.GRANITE_ORE.get(), (block) -> createOreDrop(block, Blocks.GRANITE.asItem(), 1, 4));

        dropWhenSilkTouch(ModBlocks.WINDOW.get());
        dropWhenSilkTouch(ModBlocks.WINDOW_PANE.get());
        dropWhenSilkTouch(ModBlocks.GLASS_DOOR.get());
        dropWhenSilkTouch(ModBlocks.GLASS_TRAPDOOR.get());
    }

    @SuppressWarnings("SameParameterValue")
    protected LootTable.Builder createOreDrop(Block block, Item item, float countMin, float countMax) {
        return createSilkTouchDispatchTable(block, this.applyExplosionDecay(block, LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(UniformGenerator.between(countMin, countMax))).apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get).toList();
    }
}
