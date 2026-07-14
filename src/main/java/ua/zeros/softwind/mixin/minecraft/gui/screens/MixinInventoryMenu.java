package ua.zeros.softwind.mixin.minecraft.gui.screens;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.screen.inventory.ArmorSlot;

// Змінює позиції комірок крафту та результату, також замінює комірки броні на ArmorSlot з підтримкою інвентарю наплічників
@Mixin(InventoryMenu.class)
public abstract class MixinInventoryMenu extends RecipeBookMenu<CraftingContainer> {
    @SuppressWarnings("DataFlowIssue") public MixinInventoryMenu() { super(null, 0); } // фантомний конструктор для mixin

    @Shadow @Final private CraftingContainer craftSlots;
    @Shadow @Final private ResultContainer resultSlots;
    @Shadow @Final private static EquipmentSlot[] SLOT_IDS;
    @Shadow @Final static final ResourceLocation[] TEXTURE_EMPTY_SLOTS = new ResourceLocation[]{InventoryMenu.EMPTY_ARMOR_SLOT_BOOTS, InventoryMenu.EMPTY_ARMOR_SLOT_LEGGINGS, InventoryMenu.EMPTY_ARMOR_SLOT_CHESTPLATE, InventoryMenu.EMPTY_ARMOR_SLOT_HELMET};

    @Shadow static void onEquipItem(Player p_270432_, EquipmentSlot p_270254_, ItemStack p_270316_, ItemStack p_270993_) {}

    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/InventoryMenu;addSlot(Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/world/inventory/Slot;"))
    public Slot cancelAddSlots(InventoryMenu instance, Slot slot) {
        return null;
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    public void init(Inventory inventory, boolean p_39707_, Player player, CallbackInfo ci) {
        int xOffset = -6;
        int yOffset = 2;

        this.addSlot(new ResultSlot(inventory.player, this.craftSlots, this.resultSlots, 0, 154 + xOffset, 28 + yOffset));

        // слоти крафту
        xOffset = 12;
        for(int i = 0; i < 2; ++i) {
            for(int j = 0; j < 2; ++j) {
                this.addSlot(new Slot(this.craftSlots, j + i * 2, 98 + xOffset + j * 18, 18 + yOffset + i * 18));
            }
        }

        // слоти броні
        for(int k = 0; k < 4; ++k) {
            final EquipmentSlot equipmentslot = SLOT_IDS[k];
            this.addSlot(new ArmorSlot(inventory, 39 - k, 8, 8 + k * 18, equipmentslot, player, TEXTURE_EMPTY_SLOTS));
        }

        // слоти основного інвентарю
        for(int l = 0; l < 3; ++l) {
            for(int j1 = 0; j1 < 9; ++j1) {
                this.addSlot(new Slot(inventory, j1 + (l + 1) * 9, 8 + j1 * 18, 84 + l * 18));
            }
        }

        // слоти хотбару
        for(int i1 = 0; i1 < 9; ++i1) {
            this.addSlot(new Slot(inventory, i1, 8 + i1 * 18, 142));
        }

        // слот лівої руки
        this.addSlot(new Slot(inventory, 40, 77, 62) {
            public void setByPlayer(@NotNull ItemStack itemStack) {
                onEquipItem(player, EquipmentSlot.OFFHAND, itemStack, this.getItem());
                super.setByPlayer(itemStack);
            }

            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, InventoryMenu.EMPTY_ARMOR_SLOT_SHIELD);
            }
        });
    }
}
