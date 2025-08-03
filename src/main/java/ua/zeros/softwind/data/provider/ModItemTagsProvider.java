package ua.zeros.softwind.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.server.ModTags;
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

        tag(ModTags.FISHING_BITE).add(Items.ROTTEN_FLESH);

        // JACARANDA_LOGS
        tag(ModTags.JACARANDA_LOGS)
                .add(ModItems.JACARANDA_LOG.get())
                .add(ModItems.STRIPPED_JACARANDA_LOG.get());

        // WILLOW_LOGS
        tag(ModTags.WILLOW_LOGS)
                .add(ModItems.WILLOW_LOG.get())
                .add(ModItems.STRIPPED_WILLOW_LOG.get());

        // FARLANDS_LOGS
        tag(ModTags.FARLANDS_LOGS)
                .add(ModItems.FARLANDS_LOG.get())
                .add(ModItems.STRIPPED_FARLANDS_LOG.get());

        // LEAVES
        tag(ItemTags.LEAVES)
                .add(ModItems.JACARANDA_LEAVES.get())
                .add(ModItems.WILLOW_LEAVES.get());
    }
}
