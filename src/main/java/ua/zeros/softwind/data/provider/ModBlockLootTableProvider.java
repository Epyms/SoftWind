package ua.zeros.softwind.data.provider;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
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
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.ModBlockStateProperties;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SuppressWarnings("deprecation")
public class ModBlockLootTableProvider extends BlockLootSubProvider {
    private static final Set<Item> EXPLOSION_RESISTANT = Stream.of(SwBlocks.ENDERMAN_HEAD.get()).map(ItemLike::asItem).collect(Collectors.toSet());

    public ModBlockLootTableProvider() {
//        super(EXPLOSION_RESISTANT, FeatureFlags.REGISTRY.allFlags());
        super(EXPLOSION_RESISTANT, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    protected void generate() {
        this.dropSelf(SwBlocks.CLOTH.get());
        this.dropSelf(SwBlocks.FEATHER_BLOCK.get());
        this.dropSelf(SwBlocks.FAN_BLOCK.get());
        this.dropSelf(SwBlocks.PIPE.get());

        this.dropSelf(SwBlocks.CARVED_MELON.get());
        this.dropSelf(SwBlocks.JACK_MELON_LANTERN.get());
        this.dropSelf(SwBlocks.TRUE_MELON.get());
        this.dropSelf(SwBlocks.CARVED_TRUE_MELON.get());
        this.dropSelf(SwBlocks.JACK_TRUE_MELON_LANTERN.get());

        this.dropSelf(SwBlocks.CHERRY_LEAF_CARPET.get());
        this.dropSelf(SwBlocks.JACARANDA_LEAF_CARPET.get());

        this.dropSelf(SwBlocks.SULFUR.get());
        this.dropSelf(SwBlocks.POTENT_SULFUR.get());

        this.dropSelf(SwBlocks.OBSIDIAN_PRESSURE_PLATE.get());
        this.dropSelf(SwBlocks.PEDESTAL.get());
        this.dropSelf(SwBlocks.ENDERMAN_HEAD.get());
        this.dropSelf(SwBlocks.ENDERMAN_WALL_HEAD.get());
        this.dropSelf(SwBlocks.ENDER_EYE_JAR.get());

        this.dropOther(SwBlocks.LEAF_LITTER.get(), Items.AIR);
        this.add(SwBlocks.BIG_DANDELION.get(), (block) -> this.createSinglePropConditionTable(block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));

        this.add(SwBlocks.ALPHA_GRASS_BLOCK.get(), (block) -> this.createSingleItemTableWithSilkTouch(block, Blocks.DIRT));

        this.add(SwBlocks.FLOWERING_OAK_LEAVES.get(), (block) -> createLeavesDrops(block, SwBlocks.FLOWERING_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(SwBlocks.YELLOW_BIRCH_LEAVES.get(), (block) -> createLeavesDrops(block, Blocks.BIRCH_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(SwBlocks.FALLING_LEAVES.get(), (block) -> createLeavesDrops(block, Blocks.OAK_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(SwBlocks.PALM_LEAVES.get(), (block) -> createLeavesDrops(block, SwBlocks.PALM_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(SwBlocks.ALPHA_LEAVES.get(), (block) -> createLeavesDrops(block, SwBlocks.ALPHA_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(SwBlocks.JACARANDA_LEAVES.get(), (block) -> createLeavesDrops(block, SwBlocks.JACARANDA_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.dropSelf(SwBlocks.JACARANDA_LOG.get());
        this.dropSelf(SwBlocks.STRIPPED_JACARANDA_LOG.get());
        this.dropSelf(SwBlocks.JACARANDA_PLANKS.get());
        this.dropSelf(SwBlocks.JACARANDA_SLAB.get());
        this.dropSelf(SwBlocks.JACARANDA_STAIRS.get());
        this.dropSelf(SwBlocks.JACARANDA_FENCE.get());
        this.dropSelf(SwBlocks.JACARANDA_GATE.get());
        this.add(SwBlocks.JACARANDA_DOOR.get(), this::createDoorTable);
        this.dropSelf(SwBlocks.JACARANDA_TRAPDOOR.get());
        this.dropSelf(SwBlocks.JACARANDA_PRESSURE_PLATE.get());
        this.dropSelf(SwBlocks.JACARANDA_BUTTON.get());
        this.dropSelf(SwBlocks.JACARANDA_SIGN.get());
        this.dropSelf(SwBlocks.JACARANDA_HANGING_SIGN.get());

        this.add(SwBlocks.WILLOW_LEAVES.get(), (block) -> createLeavesDrops(block, SwBlocks.WILLOW_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(SwBlocks.WILLOW_VINE.get(), BlockLootSubProvider::createShearsOnlyDrop);
        this.dropSelf(SwBlocks.WILLOW_LOG.get());
        this.dropSelf(SwBlocks.STRIPPED_WILLOW_LOG.get());
        this.dropSelf(SwBlocks.WILLOW_PLANKS.get());
        this.dropSelf(SwBlocks.WILLOW_SLAB.get());
        this.dropSelf(SwBlocks.WILLOW_STAIRS.get());
        this.dropSelf(SwBlocks.WILLOW_FENCE.get());
        this.dropSelf(SwBlocks.WILLOW_GATE.get());
        this.add(SwBlocks.WILLOW_DOOR.get(), this::createDoorTable);
        this.dropSelf(SwBlocks.WILLOW_TRAPDOOR.get());
        this.dropSelf(SwBlocks.WILLOW_PRESSURE_PLATE.get());
        this.dropSelf(SwBlocks.WILLOW_BUTTON.get());
        this.dropSelf(SwBlocks.WILLOW_SIGN.get());
        this.dropSelf(SwBlocks.WILLOW_HANGING_SIGN.get());

        this.add(SwBlocks.MAPLE_LEAVES.get(), (block) -> createLeavesDrops(block, SwBlocks.MAPLE_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        this.dropSelf(SwBlocks.MAPLE_LOG.get());
        this.dropSelf(SwBlocks.STRIPPED_MAPLE_LOG.get());
        this.dropSelf(SwBlocks.MAPLE_PLANKS.get());
        this.dropSelf(SwBlocks.MAPLE_SLAB.get());
        this.dropSelf(SwBlocks.MAPLE_STAIRS.get());
        this.dropSelf(SwBlocks.MAPLE_FENCE.get());
        this.dropSelf(SwBlocks.MAPLE_GATE.get());
        this.add(SwBlocks.MAPLE_DOOR.get(), this::createDoorTable);
        this.dropSelf(SwBlocks.MAPLE_TRAPDOOR.get());
        this.dropSelf(SwBlocks.MAPLE_PRESSURE_PLATE.get());
        this.dropSelf(SwBlocks.MAPLE_BUTTON.get());
        this.dropSelf(SwBlocks.MAPLE_SIGN.get());
        this.dropSelf(SwBlocks.MAPLE_HANGING_SIGN.get());

        this.dropSelf(SwBlocks.FARLANDS_LOG.get());
        this.dropSelf(SwBlocks.STRIPPED_FARLANDS_LOG.get());
        this.dropSelf(SwBlocks.FARLANDS_PLANKS.get());
        this.dropSelf(SwBlocks.FARLANDS_SLAB.get());
        this.dropSelf(SwBlocks.FARLANDS_STAIRS.get());
        this.dropSelf(SwBlocks.FARLANDS_FENCE.get());
        this.dropSelf(SwBlocks.FARLANDS_GATE.get());
        this.add(SwBlocks.FARLANDS_DOOR.get(), this::createDoorTable);
        this.dropSelf(SwBlocks.FARLANDS_TRAPDOOR.get());
        this.dropSelf(SwBlocks.FARLANDS_PRESSURE_PLATE.get());
        this.dropSelf(SwBlocks.FARLANDS_BUTTON.get());
        this.dropSelf(SwBlocks.FARLANDS_SIGN.get());
        this.dropSelf(SwBlocks.FARLANDS_HANGING_SIGN.get());

        ///  Саджанці  /////////////////////////////////////////////////////////////////////////////////////////////////
        this.dropSelf(SwBlocks.FLOWERING_OAK_SAPLING.get());
        this.dropSelf(SwBlocks.PALM_SAPLING.get());
        this.dropSelf(SwBlocks.JACARANDA_SAPLING.get());
        this.dropSelf(SwBlocks.MAPLE_SAPLING.get());
        this.dropSelf(SwBlocks.WILLOW_SAPLING.get());
        this.dropSelf(SwBlocks.ALPHA_SAPLING.get());

        ///  Саджанці в горщику  ///////////////////////////////////////////////////////////////////////////////////////
        this.dropPottedContents(SwBlocks.POTTED_PALM_SAPLING.get());
        this.dropPottedContents(SwBlocks.POTTED_JACARANDA_SAPLING.get());
        this.dropPottedContents(SwBlocks.POTTED_WILLOW_SAPLING.get());
        this.dropPottedContents(SwBlocks.POTTED_MAPLE_SAPLING.get());
        this.dropPottedContents(SwBlocks.POTTED_FLOWERING_OAK_SAPLING.get());
        this.dropPottedContents(SwBlocks.POTTED_ALPHA_SAPLING.get());


        this.dropSelf(SwBlocks.LAPIS_BRICKS.get());
        this.dropSelf(SwBlocks.LAPIS_BRICKS_STAIRS.get());
        this.dropSelf(SwBlocks.LAPIS_BRICKS_SLAB.get());
        this.dropSelf(SwBlocks.LAPIS_BRICKS_WALL.get());

        this.dropSelf(SwBlocks.BLACK_STOOL.get());
        this.dropSelf(SwBlocks.BLUE_STOOL.get());
        this.dropSelf(SwBlocks.BROWN_STOOL.get());
        this.dropSelf(SwBlocks.CYAN_STOOL.get());
        this.dropSelf(SwBlocks.GRAY_STOOL.get());
        this.dropSelf(SwBlocks.GREEN_STOOL.get());
        this.dropSelf(SwBlocks.LIGHT_BLUE_STOOL.get());
        this.dropSelf(SwBlocks.LIGHT_GRAY_STOOL.get());
        this.dropSelf(SwBlocks.LIME_STOOL.get());
        this.dropSelf(SwBlocks.MAGENTA_STOOL.get());
        this.dropSelf(SwBlocks.ORANGE_STOOL.get());
        this.dropSelf(SwBlocks.PINK_STOOL.get());
        this.dropSelf(SwBlocks.PURPLE_STOOL.get());
        this.dropSelf(SwBlocks.RED_STOOL.get());
        this.dropSelf(SwBlocks.WHITE_STOOL.get());
        this.dropSelf(SwBlocks.YELLOW_STOOL.get());

        this.dropOther(SwBlocks.SWEET_BERRY_BUSH.get(), ModItems.SWEET_BERRY_BUSH.get());

        this.dropSelf(SwBlocks.ENDER_LENS.get());
        this.dropSelf(SwBlocks.GOLDEN_BARS.get());
        this.dropSelf(SwBlocks.STONE_BRICK_LAMP.get());
        this.add(SwBlocks.CAGE_BOX.get(), this::createCageBoxDrop);

        this.add(SwBlocks.ATTACHED_TRUE_MELON_STEM.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.TRUE_MELON_SEEDS.get())
                                .apply(SetItemCountFunction.setCount(BinomialDistributionGenerator.binomial(3, 0.53333336F))))
                ));

        this.add(SwBlocks.TRUE_MELON_STEM.get(), LootTable.lootTable().withPool(this.applyExplosionDecay(SwBlocks.TRUE_MELON_STEM.get(), LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ModItems.TRUE_MELON_SEEDS.get()).apply(StemBlock.AGE.getPossibleValues(), (p_249795_) -> SetItemCountFunction.setCount(BinomialDistributionGenerator.binomial(3, (float)(p_249795_ + 1) / 15.0F)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(SwBlocks.TRUE_MELON_STEM.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(StemBlock.AGE, p_249795_))))))));

        this.add(SwBlocks.SWEET_BERRY_BUSH.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.SWEET_BERRY_BUSH.get())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(SwBlocks.SWEET_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.SWEET_BERRY_BUSH_GROWN, false)
                                )))
                        .add(LootItem.lootTableItem(Items.SWEET_BERRIES)
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(SwBlocks.SWEET_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(ModBlockStateProperties.SWEET_BERRY_BUSH_GROWN, true)
                                        )).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                ));

        this.add(SwBlocks.WATER_GRASS.get(), BlockLootSubProvider::createShearsOnlyDrop);
        this.add(SwBlocks.REED.get(), BlockLootSubProvider::createShearsOnlyDrop);

        this.add(SwBlocks.ANDESITE_ORE.get(), (block) -> createOreDrop(block, Blocks.ANDESITE.asItem(), 1, 4));
        this.add(SwBlocks.DIORITE_ORE.get(), (block) -> createOreDrop(block, Blocks.DIORITE.asItem(), 1, 4));
        this.add(SwBlocks.GRANITE_ORE.get(), (block) -> createOreDrop(block, Blocks.GRANITE.asItem(), 1, 4));

        this.dropWhenSilkTouch(SwBlocks.WINDOW.get());
        this.dropWhenSilkTouch(SwBlocks.WINDOW_PANE.get());
        this.dropWhenSilkTouch(SwBlocks.GLASS_DOOR.get());
        this.dropWhenSilkTouch(SwBlocks.GLASS_TRAPDOOR.get());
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
        return SwBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get).toList();
    }

}
