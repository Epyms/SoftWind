package ua.zeros.softwind.mixin.minecraft.changer;

import net.minecraft.nbt.ListTag;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.changer.DisabledEnchantments;

import java.util.List;
import java.util.Map;

// Прибирає усі видалені зачарування
@Mixin(EnchantmentHelper.class)
public class MixinEnchantmentHelper {
    @Redirect(method = "getEnchantments", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;deserializeEnchantments(Lnet/minecraft/nbt/ListTag;)Ljava/util/Map;"))
    private static Map<Enchantment, Integer> getEnchantments(ListTag compoundTag) {
        Map<Enchantment, Integer> map = EnchantmentHelper.deserializeEnchantments(compoundTag);
        map.keySet().removeIf(DisabledEnchantments::isDisabled);
        return map;
    }

    @Redirect(method = "getAvailableEnchantmentResults", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z"))
    private static boolean getAvailableEnchantmentResults(List<EnchantmentInstance> instance, Object e) {
        if (e instanceof EnchantmentInstance enchantmentInstance && !DisabledEnchantments.isDisabled(enchantmentInstance.enchantment)) {
            return instance.add(enchantmentInstance);
        }
        return false;
    }

//    @Inject(method = "setEnchantments", at = @At("HEAD"))
//    private static void setEnchantments(Map<Enchantment, Integer> enchantments, ItemStack itemStack, CallbackInfo ci) {
//        enchantments.keySet().removeIf(DisabledEnchantments::isDisabled);
//    }
}
