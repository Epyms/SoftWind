package ua.zeros.softwind.mixin.minecraft.changer.disable_items;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackLinkedSet;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.util.MutableHashedLinkedMap;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.ModLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Копія методу з класу forge, де додана всього одна перевірка stack.isEmpty()
@SuppressWarnings("UnstableApiUsage")
@Mixin(ForgeHooks.class)
public class MixinForgeHooks {

    @Inject(method = "onCreativeModeTabBuildContents", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onCreativeModeTabBuildContents(CreativeModeTab tab, ResourceKey<CreativeModeTab> tabKey, CreativeModeTab.DisplayItemsGenerator originalGenerator, CreativeModeTab.ItemDisplayParameters params, CreativeModeTab.Output output, CallbackInfo ci) {
        final var entries = new MutableHashedLinkedMap<ItemStack, CreativeModeTab.TabVisibility>(ItemStackLinkedSet.TYPE_AND_TAG,
                (key, left, right) -> CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );

        originalGenerator.accept(params, (stack, vis) -> {
            if (!stack.isEmpty()) { // Додана перевірка на пустий ItemStack, інакше виникала помилка "new IllegalArgumentException("The stack count must be 1")" при створенні вкладки креативу
                if (stack.getCount() != 1)
                    throw new IllegalArgumentException("The stack count must be 1");
                entries.put(stack, vis);
            }
        });

        ModLoader.get().postEvent(new BuildCreativeModeTabContentsEvent(tab, tabKey, params, entries));

        for (var entry : entries)
            output.accept(entry.getKey(), entry.getValue());

        ci.cancel();
    }
}
