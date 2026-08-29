package ua.zeros.softwind.mixin.minecraft.backpack;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;
import ua.zeros.softwind.item.BackpackItem;
import ua.zeros.softwind.mixin.SoftwindPlugin;
import ua.zeros.softwind.server.container.BackpackContainer;

// Додає контейнер наплічника, щоб він був завжди відкритий коли наплічник одягнено у слот нагрудника
@Mixin(Player.class)
public abstract class MixinPlayer implements IPlayerBackpackInventory {

    @Shadow public abstract ItemStack getItemBySlot(EquipmentSlot equipmentSlot);

    @Unique public BackpackContainer sw$backpackContainer;

    @Override
    public void sw$onEquipBackpack() {
        if (this.sw$backpackContainer != null) this.sw$backpackContainer.stopOpen((Player)(Object)this);

        if (SoftwindPlugin.IS_AETHER_LOADED) {
            ItemStack backpack = AetherCommon.getBackpackFromCape((Player)(Object)this);
            if (backpack != ItemStack.EMPTY) {
                this.sw$backpackContainer = BackpackItem.getBackpackInventory(backpack);
                return;
            }
        }

        this.sw$backpackContainer = BackpackItem.getBackpackInventory(this.getItemBySlot(EquipmentSlot.CHEST));
    }

    @Override
    public BackpackContainer sw$getBackpackContainer() {
        return this.sw$backpackContainer;
    }

    @Override
    public void sw$onChangeItem(ItemStack itemStack) {
        if (this.sw$backpackContainer != null) this.sw$backpackContainer.onChangeItem(itemStack);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        ItemStack backpackStack;

        if (SoftwindPlugin.IS_AETHER_LOADED && SoftwindPlugin.AETHER_INTEGRATION) {
            backpackStack = AetherCommon.getBackpackFromCape((Player)(Object)this);
        } else {
            backpackStack = this.getItemBySlot(EquipmentSlot.CHEST);
        }

        if (backpackStack.getItem() instanceof BackpackItem) {
            this.sw$onEquipBackpack();
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (this.sw$backpackContainer != null) {
            this.sw$backpackContainer.save();
        }
    }
}
