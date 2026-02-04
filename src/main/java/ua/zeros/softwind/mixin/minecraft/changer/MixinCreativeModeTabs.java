package ua.zeros.softwind.mixin.minecraft.changer;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.changer.DisabledEnchantments;

import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Mixin(CreativeModeTabs.class)
public class MixinCreativeModeTabs {

    @Inject(method = "generateEnchantmentBookTypesOnlyMaxLevel", at = @At(value = "HEAD"), cancellable = true)
    private static void generateEnchantmentBookTypesOnlyMaxLevel(CreativeModeTab.Output output, HolderLookup<Enchantment> holderLookup, Set<EnchantmentCategory> categorySet, CreativeModeTab.TabVisibility tabVisibility, CallbackInfo ci) {
        holderLookup.listElements().map(Holder::value).filter((enchantment) -> enchantment.allowedInCreativeTab(Items.ENCHANTED_BOOK, categorySet)).map((enchantment) -> {
            return DisabledEnchantments.isDisabled(enchantment) ? ItemStack.EMPTY : EnchantedBookItem.createForEnchantment(new EnchantmentInstance(enchantment, enchantment.getMaxLevel()));
        }).forEach((itemStack) -> {
            if (itemStack != ItemStack.EMPTY) output.accept(itemStack, tabVisibility);
        });
        ci.cancel();
    }

    @Inject(method = "generateEnchantmentBookTypesAllLevels", at = @At(value = "HEAD"), cancellable = true)
    private static void generateEnchantmentBookTypesAllLevels(CreativeModeTab.Output output, HolderLookup<Enchantment> holderLookup, Set<EnchantmentCategory> categorySet, CreativeModeTab.TabVisibility tabVisibility, CallbackInfo ci) {
        holderLookup.listElements().map(Holder::value).filter((enchantment) -> enchantment.allowedInCreativeTab(Items.ENCHANTED_BOOK, categorySet)).flatMap((enchantment) -> {

            if (DisabledEnchantments.isDisabled(enchantment)) {
                return Stream.of(ItemStack.EMPTY);
            }

            return IntStream.rangeClosed(enchantment.getMinLevel(), enchantment.getMaxLevel()).mapToObj((lvl) -> {
                return EnchantedBookItem.createForEnchantment(new EnchantmentInstance(enchantment, lvl));
            });

        }).forEach((itemStack) -> {
            if (itemStack != ItemStack.EMPTY) output.accept(itemStack, tabVisibility);
        });
        ci.cancel();
    }
}
