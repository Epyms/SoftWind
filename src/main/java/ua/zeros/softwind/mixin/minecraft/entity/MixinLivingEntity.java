package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.interfaces.IMonsterOnlyAttributeItem;

import java.util.Map;

// Додає застосування атрибутів з ItemStack які призначені тільки для монстрів
@SuppressWarnings("ConstantValue")
@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
    @Shadow public abstract AttributeMap getAttributes();

    // Add Monster only Attributes
    @Inject(method = "collectEquipmentChanges", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeMap;addTransientAttributeModifiers(Lcom/google/common/collect/Multimap;)V"), locals = LocalCapture.CAPTURE_FAILSOFT)
    private void addMobOnlyAttribute(CallbackInfoReturnable<Map<EquipmentSlot, ItemStack>> cir, Map<EquipmentSlot, ItemStack> map, EquipmentSlot[] var2, int var3, int var4, EquipmentSlot equipmentslot, ItemStack itemstack, ItemStack itemstack1) {
        if (((Object)this) instanceof Monster && itemstack1.getItem() instanceof IMonsterOnlyAttributeItem iMonsterOnlyAttributeItem)  {
            this.getAttributes().addTransientAttributeModifiers(iMonsterOnlyAttributeItem.getMonsterOnlyAttributeModifiers(equipmentslot));
        }
    }

    // Remove Monster only Attributes
    @Inject(method = "collectEquipmentChanges", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeMap;removeAttributeModifiers(Lcom/google/common/collect/Multimap;)V"), locals = LocalCapture.CAPTURE_FAILSOFT)
    private void removeMobOnlyAttribute(CallbackInfoReturnable<Map<EquipmentSlot, ItemStack>> cir, Map<EquipmentSlot, ItemStack> map, EquipmentSlot[] var2, int var3, int var4, EquipmentSlot equipmentslot, ItemStack itemstack, ItemStack itemstack1) {
        if (((Object)this) instanceof Monster && itemstack.getItem() instanceof IMonsterOnlyAttributeItem iMonsterOnlyAttributeItem)  {
            this.getAttributes().removeAttributeModifiers(iMonsterOnlyAttributeItem.getMonsterOnlyAttributeModifiers(equipmentslot));
        }
    }
}
