/*
 * This file includes code from NBTtooltips (https://github.com/MisionThi/NBTtooltips)
 * Copyright (c) 2022 MisionThi
 * Licensed under the MIT License
 */

package ua.zeros.softwind.mixin.minecraft.tooltip;

import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.SwKeyMapping;
import ua.zeros.softwind.client.TooltipChanger;

import javax.annotation.Nullable;
import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

///  Прибирає відображення швидкості атаки, додає відображення опису якщо є та nbt тегів
@SuppressWarnings("deprecation")
@Mixin(ItemStack.class)
public abstract class MixinTooltipChanger {

    @Shadow public abstract Item getItem();
    @Shadow public abstract boolean hasCustomHoverName();
    @Shadow public abstract Component getHoverName();
    @Shadow public abstract Rarity getRarity();
    @Shadow protected abstract int getHideFlags();
    @Shadow public abstract boolean hasTag();
    @Shadow public abstract ListTag getEnchantmentTags();
    @Shadow @Nullable private CompoundTag tag;
    @Shadow @Final private static Style LORE_STYLE;
    @Shadow public abstract Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot p_41639_);
    @Shadow private static boolean shouldShowInTooltip(int p_41627_, ItemStack.TooltipPart p_41628_) { throw new UnsupportedOperationException("Implemented via mixin"); }
    @Shadow private static Collection<Component> expandBlockState(String p_41762_) { throw new UnsupportedOperationException("Implemented via mixin"); }
    @Shadow @Final public static DecimalFormat ATTRIBUTE_MODIFIER_FORMAT;
    @Shadow public abstract boolean isDamaged();
    @Shadow public abstract int getMaxDamage();
    @Shadow public abstract int getDamageValue();
    @Shadow @Final private static Component DISABLED_ITEM_TOOLTIP;

    @Inject(method = "getTooltipLines", at = @At("HEAD"), cancellable = true)
    public void getTooltipLines(Player player, TooltipFlag tooltipFlag, CallbackInfoReturnable<List<Component>> cir) {
        ItemStack self = (ItemStack) (Object)this;
        AtomicBoolean haveFortuneEnchant = new AtomicBoolean(false);
        AtomicInteger fortuneEnchantLevel = new AtomicInteger(0);

        ArrayList<Component> tooltipComponents = Lists.newArrayList();
        MutableComponent mutablecomponent = Component.empty().append(this.getHoverName()).withStyle(this.getRarity().getStyleModifier());
        if (this.hasCustomHoverName()) {
            mutablecomponent.withStyle(ChatFormatting.ITALIC);
        }

        tooltipComponents.add(mutablecomponent);
        if (!tooltipFlag.isAdvanced() && !this.hasCustomHoverName() && self.is(Items.FILLED_MAP)) {
            Integer integer = MapItem.getMapId(self);
            if (integer != null) {
                tooltipComponents.add(Component.literal("#" + integer).withStyle(ChatFormatting.GRAY));
            }
        }

        int j = this.getHideFlags();
        if (shouldShowInTooltip(j, ItemStack.TooltipPart.ADDITIONAL)) {
            this.getItem().appendHoverText(self, player == null ? null : player.level(), tooltipComponents, tooltipFlag);
        }

        if (this.hasTag()) {
            if (shouldShowInTooltip(j, ItemStack.TooltipPart.UPGRADES) && player != null) {
                ArmorTrim.appendUpgradeHoverText(self, player.level().registryAccess(), tooltipComponents);
            }

            if (shouldShowInTooltip(j, ItemStack.TooltipPart.ENCHANTMENTS)) {
                sw$appendEnchantmentNames(tooltipComponents, this.getEnchantmentTags(), haveFortuneEnchant, fortuneEnchantLevel);
            }

            if (this.tag.contains("display", 10)) {
                CompoundTag compoundtag = this.tag.getCompound("display");
                if (shouldShowInTooltip(j, ItemStack.TooltipPart.DYE) && compoundtag.contains("color", 99)) {
                    if (tooltipFlag.isAdvanced()) {
                        tooltipComponents.add(Component.translatable("item.color", String.format(Locale.ROOT, "#%06X", compoundtag.getInt("color"))).withStyle(ChatFormatting.GRAY));
                    } else {
                        tooltipComponents.add(Component.translatable("item.dyed").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
                    }
                }

                if (compoundtag.getTagType("Lore") == 9) {
                    ListTag listtag = compoundtag.getList("Lore", 8);

                    for(int i = 0; i < listtag.size(); ++i) {
                        String s = listtag.getString(i);

                        try {
                            MutableComponent mutablecomponent1 = Component.Serializer.fromJson(s);
                            if (mutablecomponent1 != null) {
                                tooltipComponents.add(ComponentUtils.mergeStyles(mutablecomponent1, LORE_STYLE));
                            }
                        } catch (Exception exception) {
                            compoundtag.remove("Lore");
                        }
                    }
                }
            }
        }

        if (shouldShowInTooltip(j, ItemStack.TooltipPart.MODIFIERS)) {
            for(EquipmentSlot equipmentslot : EquipmentSlot.values()) {
                Multimap<Attribute, AttributeModifier> multimap = this.getAttributeModifiers(equipmentslot);
                if (!multimap.isEmpty()) {
                    tooltipComponents.add(CommonComponents.EMPTY);
                    tooltipComponents.add(Component.translatable("item.modifiers." + equipmentslot.getName()).withStyle(ChatFormatting.GRAY));

                    for(Map.Entry<Attribute, AttributeModifier> entry : multimap.entries()) {
                        AttributeModifier attributemodifier = entry.getValue();
                        if (attributemodifier.getId() == ItemAccessor.getBaseAttackSpeedUUID()) continue;

                        double d0 = attributemodifier.getAmount();
                        boolean flag = false;
                        if (player != null) {
                            if (attributemodifier.getId() == ItemAccessor.getBaseAttackDamageUUID()) {
                                d0 += player.getAttributeBaseValue(Attributes.ATTACK_DAMAGE);
                                d0 += EnchantmentHelper.getDamageBonus(self, MobType.UNDEFINED);
                                flag = true;
                            }
//                            else if (attributemodifier.getId() == ItemAccessor.getBaseAttackSpeedUUID()) {
//                                d0 += player.getAttributeBaseValue(Attributes.ATTACK_SPEED);
//                                flag = true;
//                            }
                        }

                        double d1;
                        if (attributemodifier.getOperation() != AttributeModifier.Operation.MULTIPLY_BASE && attributemodifier.getOperation() != AttributeModifier.Operation.MULTIPLY_TOTAL) {
                            if (entry.getKey().equals(Attributes.KNOCKBACK_RESISTANCE)) {
                                d1 = d0 * 10.0D;
                            } else {
                                d1 = d0;
                            }
                        } else {
                            d1 = d0 * 100.0D;
                        }

                        if (flag) {
                            tooltipComponents.add(CommonComponents.space().append(Component.translatable("attribute.modifier.equals." + attributemodifier.getOperation().toValue(), ATTRIBUTE_MODIFIER_FORMAT.format(d1), Component.translatable(entry.getKey().getDescriptionId()))).withStyle(ChatFormatting.DARK_GREEN));
                        } else if (d0 > 0.0D) {
                            tooltipComponents.add(Component.translatable("attribute.modifier.plus." + attributemodifier.getOperation().toValue(), ATTRIBUTE_MODIFIER_FORMAT.format(d1), Component.translatable(entry.getKey().getDescriptionId())).withStyle(ChatFormatting.BLUE));
                        } else if (d0 < 0.0D) {
                            d1 *= -1.0D;
                            tooltipComponents.add(Component.translatable("attribute.modifier.take." + attributemodifier.getOperation().toValue(), ATTRIBUTE_MODIFIER_FORMAT.format(d1), Component.translatable(entry.getKey().getDescriptionId())).withStyle(ChatFormatting.RED));
                        }
                    }
                }
            }
        }

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(this.getItem());
        int emptyLineIndex = this.sw$addDescription(itemId, tooltipComponents, haveFortuneEnchant.get(), fortuneEnchantLevel.get());
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        if (this.hasTag()) {
            if (shouldShowInTooltip(j, ItemStack.TooltipPart.UNBREAKABLE) && this.tag.getBoolean("Unbreakable")) {
                tooltipComponents.add(Component.translatable("item.unbreakable").withStyle(ChatFormatting.BLUE));
            }

            if (shouldShowInTooltip(j, ItemStack.TooltipPart.CAN_DESTROY) && this.tag.contains("CanDestroy", 9)) {
                ListTag canDestroy = this.tag.getList("CanDestroy", 8);
                if (!canDestroy.isEmpty()) {
                    tooltipComponents.add(CommonComponents.EMPTY);
                    tooltipComponents.add(Component.translatable("item.canBreak").withStyle(ChatFormatting.GRAY));

                    for(int k = 0; k < canDestroy.size(); ++k) {
                        tooltipComponents.addAll(expandBlockState(canDestroy.getString(k)));
                    }
                }
            }

            if (shouldShowInTooltip(j, ItemStack.TooltipPart.CAN_PLACE) && this.tag.contains("CanPlaceOn", 9)) {
                ListTag canPlaceOn = this.tag.getList("CanPlaceOn", 8);
                if (!canPlaceOn.isEmpty()) {
                    tooltipComponents.add(CommonComponents.EMPTY);
                    tooltipComponents.add(Component.translatable("item.canPlace").withStyle(ChatFormatting.GRAY));

                    for(int l = 0; l < canPlaceOn.size(); ++l) {
                        tooltipComponents.addAll(expandBlockState(canPlaceOn.getString(l)));
                    }
                }
            }
        }

        if (tooltipFlag.isAdvanced()) {
            if (this.isDamaged()) {
                tooltipComponents.add(Component.translatable("item.durability", this.getMaxDamage() - this.getDamageValue(), this.getMaxDamage()));
            }

            tooltipComponents.add(Component.literal(itemId.toString()).withStyle(ChatFormatting.DARK_GRAY));
            if (this.hasTag()) {
                tooltipComponents.add(Component.translatable("item.nbt_tags", this.tag.getAllKeys().size()).withStyle(ChatFormatting.DARK_GRAY));
            }
        }

        if (player != null && !this.getItem().isEnabled(player.level().enabledFeatures())) {
            tooltipComponents.add(DISABLED_ITEM_TOOLTIP);
        }

        net.minecraftforge.event.ForgeEventFactory.onItemTooltip(self, player, tooltipComponents, tooltipFlag);
        this.sw$addNbtTags(player, tooltipFlag, tooltipComponents); // Додано відображення nbt тегів
        // Видалити пустий рядок якщо це крайній елемент
        if (tooltipComponents.size() == emptyLineIndex + 1) {
            tooltipComponents.remove(emptyLineIndex);
        }
        cir.setReturnValue(tooltipComponents);
    }

    ///  Додатково позначає hasFortuneEnchant якщо є зачарування Вдача на кайлі
    @Unique
    private static void sw$appendEnchantmentNames(List<Component> componentList, ListTag nbt, AtomicBoolean haveFortuneEnchant, AtomicInteger fortuneEnchantLevel) {
        for(int i = 0; i < nbt.size(); ++i) {
            CompoundTag compoundtag = nbt.getCompound(i);
            BuiltInRegistries.ENCHANTMENT.getOptional(EnchantmentHelper.getEnchantmentId(compoundtag)).ifPresent((enchantment) -> {
                int enchantmentLevel = EnchantmentHelper.getEnchantmentLevel(compoundtag);
                componentList.add(enchantment.getFullname(enchantmentLevel));
                if (enchantment == Enchantments.BLOCK_FORTUNE) {
                    haveFortuneEnchant.set(true);
                    fortuneEnchantLevel.set(enchantmentLevel);
                }
            });
        }

    }

    @Unique
    private void sw$addNbtTags(Player player, TooltipFlag context, ArrayList<Component> list) {
        boolean isKeybindPressed = SwKeyMapping.isKeyDown(InputConstants.KEY_LSHIFT);
        // If the advanced tooltips are on and the shift key is pressed the method is run.
        if (context.isAdvanced() && isKeybindPressed && player.getAbilities().instabuild) {
            // initialise the needed data
            ItemStack itemStack = (ItemStack) (Object) this;

            // Before calling the main method from the `tooltip changer` class.
            // We check if the item even has custom NBT.
            if (itemStack.hasTag()) TooltipChanger.Main(itemStack, list);
        }
    }

    @Unique
    public int sw$addDescription(ResourceLocation itemId, List<Component> list, boolean haveFortuneEnchant, int fortuneEnchantLevel) {
        boolean isKeybindPressed = SwKeyMapping.isKeybindDown(SwKeyMapping.SHOW_ITEM_DESCRIPTION);
        List<Component> tooltipComponents = new ArrayList<>(3);
        Component hiddenSubComponent = isKeybindPressed ? Component.empty() : Component.translatable("softwind.show_item_description_hidden");
        tooltipComponents.add(Component.translatable("softwind.show_item_description", hiddenSubComponent).withStyle(ChatFormatting.DARK_GRAY));
        boolean hiddenDescription = false;

        String type = this.getItem() instanceof BlockItem ? "block" : "item";
        String descriptionId = String.format("%s.%s.%s.description", type, itemId.getNamespace(), itemId.getPath());
        if (I18n.exists(descriptionId)) {
            if (isKeybindPressed) {
                String rawText = Component.translatable(descriptionId).getString();
                for (String line : rawText.split("\n")) {
                    tooltipComponents.add(Component.literal(line).withStyle(ChatFormatting.GRAY));
                }
            } else {
                hiddenDescription = true;
            }
        }

        String descriptionIdSecond = "tooltip.softwind.fortune_enchant.description.second";
        if (haveFortuneEnchant && I18n.exists(descriptionIdSecond)) {
            if (isKeybindPressed) {
                if (tooltipComponents.size() > 1) tooltipComponents.add(CommonComponents.EMPTY); // відступ від попереднього повідомлення
                String rawText = Component.translatable(descriptionIdSecond, fortuneEnchantLevel).getString();
                for (String line : rawText.split("\n")) {
                    tooltipComponents.add(Component.literal(line).withStyle(ChatFormatting.GRAY));
                }
            } else {
                hiddenDescription = true;
            }
        }

        if (tooltipComponents.size() > 1 || hiddenDescription) {
            tooltipComponents.add(CommonComponents.EMPTY);
            list.addAll(tooltipComponents);
            return list.size() - 1;
        }

        return -1;
    }

    // @Local витягує змінну з метода те викликався redirect, тут це getTooltipLines
//    @Redirect(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shouldShowInTooltip(ILnet/minecraft/world/item/ItemStack$TooltipPart;)Z"))
//    public boolean addDescription(int mask, ItemStack.TooltipPart tooltipPart, @Local List<Component> list) {
//        if (tooltipPart == ItemStack.TooltipPart.UNBREAKABLE) {
//            ResourceLocation id = BuiltInRegistries.ITEM.getKey(this.getItem());
//            String descriptionId = String.format("item.%s.%s.description", id.getNamespace(), id.getPath());
//            if (I18n.exists(descriptionId)) {
//                boolean isKeybindPressed = SwKeyMapping.isKeybindDown(SwKeyMapping.SHOW_ITEM_DESCRIPTION);
//                list.add(CommonComponents.EMPTY);
//                Component hiddenSubComponent = isKeybindPressed ? Component.empty() : Component.translatable("softwind.show_item_description_hidden");
//                list.add(Component.translatable("softwind.show_item_description", hiddenSubComponent).withStyle(ChatFormatting.DARK_GRAY));
//                if (isKeybindPressed) {
//                    list.add(Component.translatable(descriptionId).withStyle(ChatFormatting.GRAY));
//                }
//                list.add(CommonComponents.EMPTY);
//            }
//        }
//
//        return shouldShowInTooltip(mask, tooltipPart);
//    }


}
