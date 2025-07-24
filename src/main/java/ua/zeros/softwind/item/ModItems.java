package ua.zeros.softwind.item;

import net.minecraft.ChatFormatting;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.ModBlocks;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SoftWind.MODID);

    public static final RegistryObject<Item> BEER_HIDE = ITEMS.register("beer_hide", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOTH = ITEMS.register("cloth", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOTH_BLOCK = ITEMS.register("cloth_block", () -> new BlockItem(ModBlocks.CLOTH.get(), new Item.Properties()));

    public static final RegistryObject<Item> SWEET_BERRY_BUSH = ITEMS.register("sweet_berry_bush_stem", () -> new BlockItem(ModBlocks.SWEET_BERRY_BUSH.get(), new Item.Properties()));

    public static final RegistryObject<Item> ROUGH_BED = ITEMS.register("rough_bed", () -> new VillagerBedItem(Blocks.RED_BED, new Item.Properties().stacksTo(1)));

    public static final Rarity RED_RARITY = Rarity.create("red", ChatFormatting.RED);
    public static final RegistryObject<MagicStick> MAGIC_STICK = ITEMS.register("magic_stick", () -> new MagicStick(new Item.Properties().rarity(RED_RARITY)));
}