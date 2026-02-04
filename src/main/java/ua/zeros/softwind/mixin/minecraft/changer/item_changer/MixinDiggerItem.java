package ua.zeros.softwind.mixin.minecraft.changer.item_changer;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import org.spongepowered.asm.mixin.*;
import ua.zeros.softwind.interfaces.IAttackDamageChanger;

import java.util.concurrent.atomic.AtomicReference;

// Дозволяє змінювати шкоду від інструментів
@Mixin(DiggerItem.class)
public class MixinDiggerItem extends TieredItem implements IAttackDamageChanger {
    @Shadow @Final @Mutable private Multimap<Attribute, AttributeModifier> defaultModifiers;
    @Shadow @Final @Mutable private float attackDamageBaseline;

    public MixinDiggerItem(Tier tier, Properties properties) { super(tier, properties); }

    @Override
    public void softwind$setMaxAttackDamage(float damage) {
        double attackDamage = damage + this.getTier().getAttackDamageBonus();
        double attackSpeed = softwind$getAttributeValue(Attributes.ATTACK_SPEED);

        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", attackDamage, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Weapon modifier", attackSpeed, AttributeModifier.Operation.ADDITION));
        this.defaultModifiers = builder.build();

        this.attackDamageBaseline = (float) attackDamage;
    }

    @Unique @SuppressWarnings("SameParameterValue")
    private double softwind$getAttributeValue(Attribute attribute) {
        AtomicReference<Double> value = new AtomicReference<>(0D);
        this.defaultModifiers.get(attribute).forEach((AttributeModifier attributeModifier) -> {
            if (attributeModifier != null) value.set(attributeModifier.getAmount());
        });
        return value.get();
    }
}
