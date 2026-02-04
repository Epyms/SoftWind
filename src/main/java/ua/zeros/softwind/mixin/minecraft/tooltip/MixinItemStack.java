package ua.zeros.softwind.mixin.minecraft.tooltip;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.network.chat.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.*;

// Видаляє з ToolTip інформацію про швидкість атаки
@Mixin(ItemStack.class)
public abstract class MixinItemStack {
    @Redirect(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getAttributeModifiers(Lnet/minecraft/world/entity/EquipmentSlot;)Lcom/google/common/collect/Multimap;"))
    public Multimap<Attribute, AttributeModifier> modifyAttributes(ItemStack instance, EquipmentSlot equipmentSlot) {
        Multimap<Attribute, AttributeModifier> original = instance.getAttributeModifiers(equipmentSlot);
        Multimap<Attribute, AttributeModifier> modified = HashMultimap.create();

        for (Map.Entry<Attribute, AttributeModifier> entry : original.entries()) {
            if (!entry.getKey().equals(Attributes.ATTACK_SPEED)) modified.put(entry.getKey(), entry.getValue());
        }

        return modified;
    }
}
