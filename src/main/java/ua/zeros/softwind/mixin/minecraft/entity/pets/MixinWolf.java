package ua.zeros.softwind.mixin.minecraft.entity.pets;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.enums.WolfVariant;
import ua.zeros.softwind.interfaces.IWolf;
import ua.zeros.softwind.item.DyeableWolfArmorItem;
import ua.zeros.softwind.item.WolfArmorItem;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;

import java.util.UUID;

// Гладити приручених собак
@Mixin(Wolf.class)
public abstract class MixinWolf extends TamableAnimal implements IWolf {
    @Unique private static final UUID SW$ARMOR_MODIFIER_UUID = UUID.fromString("556E1665-8B70-41C8-8F9D-CF9B7667F295");

    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<WolfVariant> WOLF_VARIANT = SynchedEntityData.defineId(Wolf.class, ModEntityDataSerializers.WOLF_VARIANT);
    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<Integer> WOLF_BARK_TONE = SynchedEntityData.defineId(Wolf.class, EntityDataSerializers.INT);

    @Unique private float softwind$soundTime = 0;

    protected MixinWolf(EntityType<? extends TamableAnimal> entityType, Level level) { super(entityType, level); }

    ///  Варіанти скіна для вовка  /////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "<init>", at = @At("RETURN"))
    private void constructor(EntityType<? extends TamableAnimal> entityType, Level level, CallbackInfo ci) {
        if (!level.isClientSide()) {
            this.getEntityData().set(WOLF_VARIANT, WolfVariant.getRandomVariant());
            this.getEntityData().set(WOLF_BARK_TONE, this.random.nextInt(100));
        }
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(WOLF_VARIANT, WolfVariant.GRAY);
        this.entityData.define(WOLF_BARK_TONE, 100);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putString("skin_color_variant", this.getEntityData().get(WOLF_VARIANT).toString());
        compoundTag.putInt("bark_tone_variant", this.getEntityData().get(WOLF_BARK_TONE));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("skin_color_variant")) this.getEntityData().set(WOLF_VARIANT, WolfVariant.byName(compoundTag.getString("skin_color_variant")));
        if (compoundTag.contains("bark_tone_variant")) this.getEntityData().set(WOLF_BARK_TONE, compoundTag.getInt("bark_tone_variant"));
    }

    @Override
    public WolfVariant softwind$getSkinVariant() {
        return this.getEntityData().get(WOLF_VARIANT);
    }

    @Unique
    public float sw$getBarkToneVariant() {
        return this.getEntityData().get(WOLF_BARK_TONE);
    }

    @Override
    public float getVoicePitch() {
        return this.isBaby() ? super.getVoicePitch() : super.getVoicePitch() - (this.sw$getBarkToneVariant() / 100.0F / 2);
    }

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        if (this.softwind$soundTime > 0) {
            this.softwind$soundTime--;
        }
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    public void mobInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir) {
        if (!player.level().isClientSide && this.isTame()) {

            if (player.equals(this.getOwner())) {
                ItemStack mainHand = player.getItemInHand(InteractionHand.MAIN_HAND);
                if (mainHand.getItem() instanceof WolfArmorItem && softwind$isArmor(mainHand) && softwind$replaceableArmor(mainHand)) {
                    if (this.softwind$haveArmor()) {
                        this.spawnAtLocation(this.getItemBySlot(EquipmentSlot.CHEST));
                        this.softwind$setArmorEquipment(ItemStack.EMPTY);
                    }

                    this.softwind$setArmorEquipment(mainHand.copy());
                    mainHand.grow(-1);
                    cir.setReturnValue(InteractionResult.SUCCESS);
                    return;
                }

                if (mainHand.is(Items.SHEARS) && this.softwind$haveArmor()) {
                    this.spawnAtLocation(this.getItemBySlot(EquipmentSlot.CHEST));
                    this.softwind$setArmorEquipment(ItemStack.EMPTY);
                    mainHand.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(InteractionHand.MAIN_HAND));
                    this.playSound(SoundEvents.SHEEP_SHEAR);
                    cir.setReturnValue(InteractionResult.SUCCESS);
                    return;
                }
            }

            if (player.isShiftKeyDown()) {
                if (!softwind$isPlaySound()) {
                    SoundEvent soundEvents = this.random.nextFloat() > 0.05F ? SoundEvents.WOLF_WHINE : SoundEvents.WOLF_PANT;
                    float f = 0.6F + 0.4F * (this.random.nextFloat() - this.random.nextFloat());
                    this.playSound(soundEvents, f, this.getVoicePitch());
                    this.softwind$soundTime = soundEvents.getRange(f);
                }
                player.level().broadcastEntityEvent(this, (byte)18);
                cir.setReturnValue(InteractionResult.SUCCESS);
            }
        }
    }

    ///  Armor  ////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Unique
    private void softwind$setArmorEquipment(ItemStack itemStack) {
        this.softwind$setArmor(itemStack);
        if (!this.level().isClientSide) {

            AttributeInstance attributeInstance = this.getAttribute(Attributes.ARMOR);
            if (attributeInstance == null) return;

            attributeInstance.removeModifier(SW$ARMOR_MODIFIER_UUID);
            if (this.softwind$isArmor(itemStack)) {
                int i = ((WolfArmorItem)itemStack.getItem()).getProtection();
                if (i != 0) {
                    AttributeInstance attributeInstance1 = this.getAttribute(Attributes.ARMOR);
                    if (attributeInstance1 == null) return;
                    attributeInstance1.addTransientModifier(new AttributeModifier(SW$ARMOR_MODIFIER_UUID, "Wolf armor bonus", i, AttributeModifier.Operation.ADDITION));
                    this.playSound(SoundEvents.ARMOR_EQUIP_LEATHER);
                }
            }
        }
    }

    @Unique
    private boolean softwind$haveArmor() {
        ItemStack itemStack = this.getItemBySlot(EquipmentSlot.CHEST);
        return !itemStack.isEmpty() && itemStack.getItem() instanceof WolfArmorItem;
    }

    @Unique
    private boolean softwind$replaceableArmor(ItemStack itemStack) {
        ItemStack itemStackArmor = this.getItemBySlot(EquipmentSlot.CHEST);
        Item itemArmor = itemStackArmor.getItem();
        Item item = itemStack.getItem();
        boolean flag = false;
        if (item instanceof DyeableWolfArmorItem dyeableWolfArmorItem) {
            if (itemArmor instanceof DyeableWolfArmorItem dyeableWolfArmorItem1) {
                flag = dyeableWolfArmorItem.getColor(itemStackArmor) != dyeableWolfArmorItem1.getColor(itemStack);
            }
        }
        return flag || item != itemArmor;
    }

    @Unique
    private void softwind$setArmor(ItemStack itemStack) {
        this.setItemSlot(EquipmentSlot.CHEST, itemStack);
        this.setDropChance(EquipmentSlot.CHEST, 0.0F);
    }

    @Unique
    public boolean softwind$isArmor(ItemStack itemStack) {
        return itemStack.getItem() instanceof WolfArmorItem;
    }
    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Unique
    private boolean softwind$isPlaySound() {
        return this.softwind$soundTime > 0;
    }
}
