package ua.zeros.softwind.data.provider;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.nbt.ContextNbtProvider;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.ModBlockStateProperties;

import java.util.Collections;
import java.util.Set;

@SuppressWarnings("deprecation")
public class ModBlockLootTableProvider extends BlockLootSubProvider {

    // Ванільний data клас
    //VanillaBlockLoot

    // static final Set<Item> EXPLOSION_RESISTANT = Stream.of(Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL, Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD, Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX).map(ItemLike::asItem).collect(Collectors.toSet()Stream.of(Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL, Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD, Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX).map(ItemLike::asItem).collect(Collectors.toSet());
    private static final Set<Item> EXPLOSION_RESISTANT = Collections.emptySet();

    public ModBlockLootTableProvider() {
//        super(EXPLOSION_RESISTANT, FeatureFlags.REGISTRY.allFlags());
        super(EXPLOSION_RESISTANT, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.CLOTH.get());
        this.dropSelf(ModBlocks.FEATHER_BLOCK.get());
        this.dropSelf(ModBlocks.FAN_BLOCK.get());
        this.dropSelf(ModBlocks.PIPE.get());

        this.dropSelf(ModBlocks.CARVED_MELON.get());
        this.dropSelf(ModBlocks.JACK_MELON_LANTERN.get());
        this.dropSelf(ModBlocks.TRUE_MELON.get());
        this.dropSelf(ModBlocks.CARVED_TRUE_MELON.get());
        this.dropSelf(ModBlocks.JACK_TRUE_MELON_LANTERN.get());

        this.dropSelf(ModBlocks.CHERRY_LEAF_CARPET.get());
        this.dropSelf(ModBlocks.JACARANDA_LEAF_CARPET.get());

        this.dropSelf(ModBlocks.SULFUR.get());
        this.dropSelf(ModBlocks.POTENT_SULFUR.get());

        this.dropSelf(ModBlocks.OBSIDIAN_PRESSURE_PLATE.get());

        this.dropOther(ModBlocks.LEAF_LITTER.get(), Items.AIR);
        this.add(ModBlocks.BIG_DANDELION.get(), (block) -> this.createSinglePropConditionTable(block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));

        this.add(ModBlocks.ALPHA_GRASS_BLOCK.get(), (block) -> this.createSingleItemTableWithSilkTouch(block, Blocks.DIRT));

        this.add(ModBlocks.FLOWERING_OAK_LEAVES.get(), (block) -> createLeavesDrops(block, ModBlocks.FLOWERING_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(ModBlocks.YELLOW_BIRCH_LEAVES.get(), (block) -> createLeavesDrops(block, Blocks.BIRCH_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(ModBlocks.FALLING_LEAVES.get(), (block) -> createLeavesDrops(block, Blocks.OAK_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(ModBlocks.PALM_LEAVES.get(), (block) -> createLeavesDrops(block, ModBlocks.PALM_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(ModBlocks.ALPHA_LEAVES.get(), (block) -> createLeavesDrops(block, ModBlocks.ALPHA_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(ModBlocks.JACARANDA_LEAVES.get(), (block) -> createLeavesDrops(block, ModBlocks.JACARANDA_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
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

        this.add(ModBlocks.WILLOW_LEAVES.get(), (block) -> createLeavesDrops(block, ModBlocks.WILLOW_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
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

        this.add(ModBlocks.MAPLE_LEAVES.get(), (block) -> createLeavesDrops(block, ModBlocks.MAPLE_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.dropSelf(ModBlocks.MAPLE_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_MAPLE_LOG.get());
        this.dropSelf(ModBlocks.MAPLE_PLANKS.get());
        this.dropSelf(ModBlocks.MAPLE_SLAB.get());
        this.dropSelf(ModBlocks.MAPLE_STAIRS.get());
        this.dropSelf(ModBlocks.MAPLE_FENCE.get());
        this.dropSelf(ModBlocks.MAPLE_GATE.get());
        this.add(ModBlocks.MAPLE_DOOR.get(), this::createDoorTable);
        this.dropSelf(ModBlocks.MAPLE_TRAPDOOR.get());
        this.dropSelf(ModBlocks.MAPLE_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.MAPLE_BUTTON.get());
        this.dropSelf(ModBlocks.MAPLE_SIGN.get());
        this.dropSelf(ModBlocks.MAPLE_HANGING_SIGN.get());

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

        ///  Саджанці  /////////////////////////////////////////////////////////////////////////////////////////////////
        this.dropSelf(ModBlocks.FLOWERING_OAK_SAPLING.get());
        this.dropSelf(ModBlocks.PALM_SAPLING.get());
        this.dropSelf(ModBlocks.JACARANDA_SAPLING.get());
        this.dropSelf(ModBlocks.MAPLE_SAPLING.get());
        this.dropSelf(ModBlocks.WILLOW_SAPLING.get());
        this.dropSelf(ModBlocks.ALPHA_SAPLING.get());

        ///  Саджанці в горщику  ///////////////////////////////////////////////////////////////////////////////////////
        this.dropPottedContents(ModBlocks.POTTED_PALM_SAPLING.get());
        this.dropPottedContents(ModBlocks.POTTED_JACARANDA_SAPLING.get());
        this.dropPottedContents(ModBlocks.POTTED_WILLOW_SAPLING.get());
        this.dropPottedContents(ModBlocks.POTTED_MAPLE_SAPLING.get());
        this.dropPottedContents(ModBlocks.POTTED_FLOWERING_OAK_SAPLING.get());
        this.dropPottedContents(ModBlocks.POTTED_ALPHA_SAPLING.get());


        this.dropSelf(ModBlocks.LAPIS_BRICKS.get());
        this.dropSelf(ModBlocks.LAPIS_BRICKS_STAIRS.get());
        this.dropSelf(ModBlocks.LAPIS_BRICKS_SLAB.get());
        this.dropSelf(ModBlocks.LAPIS_BRICKS_WALL.get());

        this.dropSelf(ModBlocks.BLACK_STOOL.get());
        this.dropSelf(ModBlocks.BLUE_STOOL.get());
        this.dropSelf(ModBlocks.BROWN_STOOL.get());
        this.dropSelf(ModBlocks.CYAN_STOOL.get());
        this.dropSelf(ModBlocks.GRAY_STOOL.get());
        this.dropSelf(ModBlocks.GREEN_STOOL.get());
        this.dropSelf(ModBlocks.LIGHT_BLUE_STOOL.get());
        this.dropSelf(ModBlocks.LIGHT_GRAY_STOOL.get());
        this.dropSelf(ModBlocks.LIME_STOOL.get());
        this.dropSelf(ModBlocks.MAGENTA_STOOL.get());
        this.dropSelf(ModBlocks.ORANGE_STOOL.get());
        this.dropSelf(ModBlocks.PINK_STOOL.get());
        this.dropSelf(ModBlocks.PURPLE_STOOL.get());
        this.dropSelf(ModBlocks.RED_STOOL.get());
        this.dropSelf(ModBlocks.WHITE_STOOL.get());
        this.dropSelf(ModBlocks.YELLOW_STOOL.get());

        this.dropOther(ModBlocks.SWEET_BERRY_BUSH.get(), ModItems.SWEET_BERRY_BUSH.get());

        this.dropSelf(ModBlocks.ENDER_LENS.get());
        this.dropSelf(ModBlocks.GOLDEN_BARS.get());
        this.dropSelf(ModBlocks.STONE_BRICK_LAMP.get());
        this.add(ModBlocks.CAGE_BOX.get(), this::createCageBoxDrop);

        this.add(ModBlocks.ATTACHED_TRUE_MELON_STEM.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.TRUE_MELON_SEEDS.get())
                                .apply(SetItemCountFunction.setCount(BinomialDistributionGenerator.binomial(3, 0.53333336F))))
                ));

        this.add(ModBlocks.TRUE_MELON_STEM.get(), LootTable.lootTable().withPool(this.applyExplosionDecay(ModBlocks.TRUE_MELON_STEM.get(), LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ModItems.TRUE_MELON_SEEDS.get()).apply(StemBlock.AGE.getPossibleValues(), (p_249795_) -> SetItemCountFunction.setCount(BinomialDistributionGenerator.binomial(3, (float)(p_249795_ + 1) / 15.0F)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TRUE_MELON_STEM.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(StemBlock.AGE, p_249795_))))))));

        this.add(ModBlocks.SWEET_BERRY_BUSH.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.SWEET_BERRY_BUSH.get())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.SWEET_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.SWEET_BERRY_BUSH_GROWN, false)
                                )))
                        .add(LootItem.lootTableItem(Items.SWEET_BERRIES)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.SWEET_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.SWEET_BERRY_BUSH_GROWN, true)
                                        )).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                ));

        this.add(ModBlocks.WATER_GRASS.get(), BlockLootSubProvider::createShearsOnlyDrop);
        this.add(ModBlocks.REED.get(), BlockLootSubProvider::createShearsOnlyDrop);

        this.add(ModBlocks.ANDESITE_ORE.get(), (block) -> createOreDrop(block, Blocks.ANDESITE.asItem(), 1, 4));
        this.add(ModBlocks.DIORITE_ORE.get(), (block) -> createOreDrop(block, Blocks.DIORITE.asItem(), 1, 4));
        this.add(ModBlocks.GRANITE_ORE.get(), (block) -> createOreDrop(block, Blocks.GRANITE.asItem(), 1, 4));

        this.dropWhenSilkTouch(ModBlocks.WINDOW.get());
        this.dropWhenSilkTouch(ModBlocks.WINDOW_PANE.get());
        this.dropWhenSilkTouch(ModBlocks.GLASS_DOOR.get());
        this.dropWhenSilkTouch(ModBlocks.GLASS_TRAPDOOR.get());
    }

    @SuppressWarnings("SameParameterValue")
    protected LootTable.Builder createOreDrop(Block block, Item item, float countMin, float countMax) {
        return createSilkTouchDispatchTable(block, this.applyExplosionDecay(block, LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(UniformGenerator.between(countMin, countMax))).apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    protected LootTable.Builder createCageBoxDrop(Block block) {
        // .apply(SetNbtFunction.setTag(new CompoundTag())) створює пустий тег: tag:{} якщо немає що копіювати, потрібно для того, щоб предмети стакалися
        return LootTable.lootTable().withPool(this.applyExplosionCondition(block, LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(block).apply(SetNbtFunction.setTag(new CompoundTag())).apply(CopyNbtFunction.copyData(ContextNbtProvider.BLOCK_ENTITY).copy("entityData", "BlockEntityTag.entityData")))));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get).toList();
    }

}
