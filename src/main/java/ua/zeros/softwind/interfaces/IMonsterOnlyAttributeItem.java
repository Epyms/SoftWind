package ua.zeros.softwind.interfaces;

import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public interface IMonsterOnlyAttributeItem {
    Multimap<Attribute, AttributeModifier> getMonsterOnlyAttributeModifiers(EquipmentSlot equipmentSlot);
}
