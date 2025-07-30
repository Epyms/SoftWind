package ua.zeros.softwind.changer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.BambooSaplingBlock;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import ua.zeros.softwind.block.ModBlocks;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class BlockReplacer {


    @SubscribeEvent
    public static void onRegisterBlocks(RegisterEvent event) {
        if (event.getRegistryKey().location().toString().equals("minecraft:block")) {
            event.register(ForgeRegistries.Keys.BLOCKS, helper -> {
                // Видалена тільки властивість офсету
                replaceBlock(helper, "bamboo_sapling", new BambooSaplingBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().randomTicks().instabreak().noCollission().strength(1.0F).sound(SoundType.BAMBOO_SAPLING).ignitedByLava().pushReaction(PushReaction.DESTROY)));
                replaceBlock(helper, "bamboo", new BambooStalkBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).forceSolidOn().randomTicks().instabreak().strength(1.0F).sound(SoundType.BAMBOO).noOcclusion().dynamicShape().ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(ModBlocks::never)));

//                replaceBlock(helper, "minecraft", "oak_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "spruce_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "birch_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.BIRCH_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "jungle_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "acacia_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.ACACIA_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "cherry_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.CHERRY_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "dark_oak_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.DARK_OAK_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "mangrove_log", new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.MANGROVE_LOG).strength(2.0f).requiresCorrectToolForDrops()));

//                replaceBlock(helper, "minecraft", "stripped_spruce_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_SPRUCE_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_birch_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_BIRCH_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_jungle_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_JUNGLE_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_acacia_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_ACACIA_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_cherry_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_CHERRY_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_dark_oak_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_DARK_OAK_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_oak_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_mangrove_log", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_MANGROVE_LOG).strength(2.0f).requiresCorrectToolForDrops()));
//
//                replaceBlock(helper, "minecraft", "stripped_oak_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_spruce_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_SPRUCE_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_birch_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_BIRCH_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_jungle_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_JUNGLE_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_acacia_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_ACACIA_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_cherry_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_CHERRY_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_dark_oak_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_DARK_OAK_WOOD).strength(2.0f).requiresCorrectToolForDrops()));
//                replaceBlock(helper, "minecraft", "stripped_mangrove_wood", new Block(BlockBehaviour.Properties.copy(Blocks.STRIPPED_MANGROVE_WOOD).strength(2.0f).requiresCorrectToolForDrops()));

            });
        }
    }


    @SuppressWarnings("unused")
    private static void replaceBlock(RegisterEvent.RegisterHelper<Block> helper, String namespace, String path, Block newBlock) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(namespace, path);
        helper.register(id, newBlock);
    }

    @SuppressWarnings("SameParameterValue")
    private static void replaceBlock(RegisterEvent.RegisterHelper<Block> helper, String path, Block newBlock) {
        ResourceLocation id = ResourceLocation.withDefaultNamespace(path);
        helper.register(id, newBlock);
    }
}
