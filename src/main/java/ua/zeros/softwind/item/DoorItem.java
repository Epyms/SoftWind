package ua.zeros.softwind.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.level.block.Block;
import ua.zeros.softwind.interfaces.IMonsterOnlyAttributeItem;

import javax.annotation.ParametersAreNonnullByDefault;

// Для заміни предмета дверей, має атрибути які застосовуються тільки для монстрів
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class DoorItem extends DoubleHighBlockItem implements IMonsterOnlyAttributeItem {
    private final Multimap<Attribute, AttributeModifier> defaultMonsterOnlyModifiers;
    private final SoundEvent soundEvent;

    private final float attackDamage;
    private final float protection;

    public DoorItem(Block block, float attackDamage, float protection, Properties properties) {
        this(block, attackDamage, protection, SoundEvents.SHIELD_BLOCK, properties);
    }

    public DoorItem(Block block, float attackDamage, float protection, SoundEvent soundEvent, Properties properties) {
        super(block, properties);

        this.soundEvent = soundEvent;
        this.attackDamage = attackDamage;
        this.protection = Mth.clamp(protection, 0, 1);

        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", this.attackDamage, AttributeModifier.Operation.ADDITION));
//        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", (double)p_204109_, AttributeModifier.Operation.ADDITION));
        this.defaultMonsterOnlyModifiers = builder.build();
    }

    public SoundEvent getSoundEvent() { return this.soundEvent;}

    public float getDamage() {
        return this.attackDamage;
    }
    public float getProtection() {
        return this.protection;
    }

    public float getFinalDamageWithProtection(float damage) {
        return damage * (1 - this.getProtection());
    }

//    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
//        return equipmentSlot == EquipmentSlot.MAINHAND ? this.defaultModifiers : super.getDefaultAttributeModifiers(equipmentSlot);
//    }

    @Override
    public Multimap<Attribute, AttributeModifier> getMonsterOnlyAttributeModifiers(EquipmentSlot equipmentSlot) {
        return equipmentSlot == EquipmentSlot.MAINHAND ? this.defaultMonsterOnlyModifiers : ImmutableMultimap.of();
    }
}
