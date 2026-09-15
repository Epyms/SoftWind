package ua.zeros.softwind.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.tags.SwTags;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> providerCompletableFuture, CompletableFuture<TagsProvider.TagLookup<Block>> blockProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, providerCompletableFuture, blockProvider, SoftWind.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(ItemTags.PICKAXES).add(ModItems.MAGIC_STICK.get());
        tag(ItemTags.SHOVELS).add(ModItems.MAGIC_STICK.get());
        tag(ItemTags.AXES).add(ModItems.MAGIC_STICK.get());

        tag(SwTags.FISHING_BITE).add(Items.ROTTEN_FLESH);

        tag(SwTags.KEEP_AFTER_DEATH)
                .add(Items.RECOVERY_COMPASS)

                .add(Items.NETHERITE_HELMET)
                .add(Items.NETHERITE_CHESTPLATE)
                .add(Items.NETHERITE_LEGGINGS)
                .add(Items.NETHERITE_BOOTS)
                .add(Items.NETHERITE_SWORD)
                .add(Items.NETHERITE_PICKAXE)
                .add(Items.NETHERITE_AXE)
                .add(Items.NETHERITE_SHOVEL)
                .add(Items.NETHERITE_HOE)
                .add(ModItems.WOOLF_ARMOR_RUBY.get())
                .add(Items.LODESTONE) // теж не буде випадати, тому що створюється з рубіна

                .add(ModItems.MAGIC_STICK.get());

        tag((ItemTags.NOTE_BLOCK_TOP_INSTRUMENTS))
                .add(ModItems.ENDERMAN_HEAD.get());

        tag((Tags.Items.HEADS))
                .add(ModItems.ENDERMAN_HEAD.get());

        tag((SwTags.TORCH_AMMO))
                .add(Items.REDSTONE_TORCH)
                .add(Items.SOUL_TORCH)
                .add(Items.TORCH);

        tag(SwTags.EGGS)
                .add(Items.EGG)
                .add(ModItems.DUCK_EGG.get());

        // JACARANDA_LOGS
        tag(SwTags.JACARANDA_LOGS)
                .add(ModItems.JACARANDA_LOG.get())
                .add(ModItems.STRIPPED_JACARANDA_LOG.get());

        // WILLOW_LOGS
        tag(SwTags.WILLOW_LOGS)
                .add(ModItems.WILLOW_LOG.get())
                .add(ModItems.STRIPPED_WILLOW_LOG.get());

        // WILLOW_LOGS
        tag(SwTags.MAPLE_LOGS)
                .add(ModItems.MAPLE_LOG.get())
                .add(ModItems.STRIPPED_MAPLE_LOG.get());

        // FARLANDS_LOGS
        tag(SwTags.FARLANDS_LOGS)
                .add(ModItems.FARLANDS_LOG.get())
                .add(ModItems.STRIPPED_FARLANDS_LOG.get());

        // LEAVES
        tag(ItemTags.LEAVES)
                .add(ModItems.FLOWERING_OAK_LEAVES.get())
                .add(ModItems.JACARANDA_LEAVES.get())
                .add(ModItems.WILLOW_LEAVES.get())
                .add(ModItems.MAPLE_LEAVES.get())
                .add(ModItems.PALM_LEAVES.get())
                .add(ModItems.FALLING_LEAVES.get());

        tag(ItemTags.WOODEN_SLABS)
                .add(ModItems.JACARANDA_SLAB.get())
                .add(ModItems.WILLOW_SLAB.get())
                .add(ModItems.MAPLE_SLAB.get())
                .add(ModItems.FARLANDS_SLAB.get());

        tag(ItemTags.SLABS)
                .add(ModItems.JACARANDA_SLAB.get())
                .add(ModItems.WILLOW_SLAB.get())
                .add(ModItems.MAPLE_SLAB.get())
                .add(ModItems.FARLANDS_SLAB.get())
                .add(ModItems.LAPIS_BRICKS_SLAB.get());

        tag(ItemTags.WALLS)
                .add(ModItems.LAPIS_BRICKS_WALL.get());

        tag(ItemTags.PLANKS)
                .add(ModItems.JACARANDA_PLANKS.get())
                .add(ModItems.WILLOW_PLANKS.get())
                .add(ModItems.MAPLE_PLANKS.get())
                .add(ModItems.FARLANDS_PLANKS.get());

        tag(ItemTags.WOODEN_STAIRS)
                .add(ModItems.JACARANDA_STAIRS.get())
                .add(ModItems.WILLOW_STAIRS.get())
                .add(ModItems.MAPLE_STAIRS.get())
                .add(ModItems.FARLANDS_STAIRS.get());

        tag(ItemTags.STAIRS)
                .add(ModItems.JACARANDA_STAIRS.get())
                .add(ModItems.WILLOW_STAIRS.get())
                .add(ModItems.MAPLE_STAIRS.get())
                .add(ModItems.FARLANDS_STAIRS.get())
                .add(ModItems.LAPIS_BRICKS_STAIRS.get());

        tag(ItemTags.WOODEN_FENCES)
                .add(ModItems.JACARANDA_FENCE.get())
                .add(ModItems.WILLOW_FENCE.get())
                .add(ModItems.MAPLE_FENCE.get())
                .add(ModItems.FARLANDS_FENCE.get());

        tag(ItemTags.FENCES)
                .add(ModItems.JACARANDA_FENCE.get())
                .add(ModItems.WILLOW_FENCE.get())
                .add(ModItems.MAPLE_FENCE.get())
                .add(ModItems.FARLANDS_FENCE.get());

        tag(ItemTags.FENCE_GATES)
                .add(ModItems.JACARANDA_GATE.get())
                .add(ModItems.WILLOW_GATE.get())
                .add(ModItems.MAPLE_GATE.get())
                .add(ModItems.FARLANDS_GATE.get());

        tag(ItemTags.WOODEN_DOORS)
                .add(ModItems.JACARANDA_DOOR.get())
                .add(ModItems.WILLOW_DOOR.get())
                .add(ModItems.MAPLE_DOOR.get())
                .add(ModItems.FARLANDS_DOOR.get());

        tag(ItemTags.DOORS)
                .add(ModItems.GLASS_DOOR.get())
                .add(ModItems.JACARANDA_DOOR.get())
                .add(ModItems.WILLOW_DOOR.get())
                .add(ModItems.MAPLE_DOOR.get())
                .add(ModItems.FARLANDS_DOOR.get());

        tag(ItemTags.WOODEN_TRAPDOORS)
                .add(ModItems.JACARANDA_TRAPDOOR.get())
                .add(ModItems.WILLOW_TRAPDOOR.get())
                .add(ModItems.MAPLE_TRAPDOOR.get())
                .add(ModItems.FARLANDS_TRAPDOOR.get());

        tag(ItemTags.TRAPDOORS)
                .add(ModItems.GLASS_TRAPDOOR.get())
                .add(ModItems.JACARANDA_TRAPDOOR.get())
                .add(ModItems.WILLOW_TRAPDOOR.get())
                .add(ModItems.MAPLE_TRAPDOOR.get())
                .add(ModItems.FARLANDS_TRAPDOOR.get());

        tag(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(ModItems.JACARANDA_PRESSURE_PLATE.get())
                .add(ModItems.WILLOW_PRESSURE_PLATE.get())
                .add(ModItems.MAPLE_PRESSURE_PLATE.get())
                .add(ModItems.FARLANDS_PRESSURE_PLATE.get());

        tag(ItemTags.WOODEN_BUTTONS)
                .add(ModItems.JACARANDA_BUTTON.get())
                .add(ModItems.WILLOW_BUTTON.get())
                .add(ModItems.MAPLE_BUTTON.get())
                .add(ModItems.FARLANDS_BUTTON.get());

        tag(ItemTags.BUTTONS)
                .add(ModItems.JACARANDA_BUTTON.get())
                .add(ModItems.WILLOW_BUTTON.get())
                .add(ModItems.MAPLE_BUTTON.get())
                .add(ModItems.FARLANDS_BUTTON.get());

        tag(ItemTags.SIGNS)
                .add(ModItems.JACARANDA_SIGN.get())
                .add(ModItems.WILLOW_SIGN.get())
                .add(ModItems.MAPLE_SIGN.get())
                .add(ModItems.FARLANDS_SIGN.get());

        tag(ItemTags.HANGING_SIGNS)
                .add(ModItems.JACARANDA_HANGING_SIGN.get())
                .add(ModItems.WILLOW_HANGING_SIGN.get())
                .add(ModItems.MAPLE_HANGING_SIGN.get())
                .add(ModItems.FARLANDS_HANGING_SIGN.get());

        tag(ItemTags.LOGS_THAT_BURN)
                .add(ModItems.JACARANDA_LOG.get())
                .add(ModItems.STRIPPED_JACARANDA_LOG.get())
                .add(ModItems.WILLOW_LOG.get())
                .add(ModItems.STRIPPED_WILLOW_LOG.get())
                .add(ModItems.MAPLE_LOG.get())
                .add(ModItems.STRIPPED_MAPLE_LOG.get())
                .add(ModItems.FARLANDS_LOG.get())
                .add(ModItems.STRIPPED_FARLANDS_LOG.get());

        tag(SwTags.ELYTRA_REPAIRABLE)
                .add(ModItems.BEAR_HIDE.get());
    }
}
