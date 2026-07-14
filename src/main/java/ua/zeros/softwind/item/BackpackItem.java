package ua.zeros.softwind.item;

import net.minecraft.ChatFormatting;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.client.screen.inventory.BackpackMenu;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;
import ua.zeros.softwind.mixin.SoftwindPlugin;
import ua.zeros.softwind.server.container.BackpackContainer;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.UUID;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class BackpackItem extends Item implements Equipable {
    // тільки для клієнта, невеликий костиль, щоб рюкзак не можна було переміщати у інвентарі не тільки на стороні сервер, чистий візуал
    public static UUID lockedBaclpackUUID = UUID.randomUUID();

    private final RegistryObject<MenuType<BackpackMenu>> menuType;
    public final int rowsCount;
    public final int rowsLength;

    public BackpackItem(Properties properties, RegistryObject<MenuType<BackpackMenu>> menuType, int rowsCount, int rowsLength) {
        super(properties);
        this.rowsLength = rowsLength;
        this.rowsCount = rowsCount;
        this.menuType = menuType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        if (level.isClientSide()) {
            BackpackItem.tryLockBackpackSlot(player, itemStack);
            return InteractionResultHolder.consume(itemStack);
        }
        BackpackItem.openMenu((ServerPlayer) player, itemStack);
        return InteractionResultHolder.success(itemStack);
    }


    ///  Inventory  ////////////////////////////////////////////////////////////////////////////////////////////////////
    public static void openMenu(ServerPlayer serverPlayer, ItemStack backpackItemStack) {
        BackpackContainer backpackContainer = BackpackItem.getBackpackInventory(backpackItemStack);
        if (backpackContainer != null) BackpackItem.openMenu(serverPlayer, backpackItemStack, backpackContainer);
    }

    public static void openMenu(ServerPlayer serverPlayer) {
        ItemStack itemStack = BackpackItem.findBackpack(serverPlayer);

        if (serverPlayer instanceof IPlayerBackpackInventory iPlayerBackpackInventory) {
            BackpackContainer backpackContainer = iPlayerBackpackInventory.sw$getBackpackContainer();
            if (backpackContainer != null) {
                BackpackItem.openMenu(serverPlayer, itemStack, backpackContainer);
                return;
            }
        }

        BackpackItem.openMenu(serverPlayer, itemStack);
    }

    public static void openMenu(ServerPlayer serverPlayer, ItemStack backpackItemStack, BackpackContainer backpackContainer) {
        if (!(backpackItemStack.getItem() instanceof BackpackItem backpackItem)) return;

        CompoundTag tag = backpackItemStack.getOrCreateTag();
        if (!tag.contains("backpack_uuid")) {
            tag.putUUID("backpack_uuid", UUID.randomUUID());
            backpackItemStack.setTag(tag);
        }

        serverPlayer.openMenu(new SimpleMenuProvider((containerId, playerInventory, player1) -> BackpackMenu.create(containerId, playerInventory, backpackContainer, backpackItem, tag.getUUID("backpack_uuid")), backpackItem.getStackName(backpackItemStack)));
    }


    public static @Nullable BackpackContainer getBackpackInventory(ItemStack backpackItemStack) {
        return backpackItemStack.getItem() instanceof BackpackItem ? new BackpackContainer(backpackItemStack) : null;
    }

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static ItemStack findBackpack(Player player) {
        if (SoftwindPlugin.IS_AETHER_LOADED) {
            ItemStack stack = AetherCommon.getBackpackFromCape(player);
            if (stack.getItem() instanceof BackpackItem) return stack;
        }

        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        if (itemStack.getItem() instanceof BackpackItem) {
            return itemStack;
        }

        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof BackpackItem) return stack;
        }
        return ItemStack.EMPTY;
    }

    // спроба вгадати на стороні клієнта рюкзак, зля того, щоб його не можна було рухати в інвентарі коли його відкрити
    // тільки візуал, бо на стороні клієнта рюкзак й так не можна перемістити
    public static void tryLockBackpackSlot(Player player) {
        BackpackItem.tryLockBackpackSlot(player, ItemStack.EMPTY);
    }

    public static void tryLockBackpackSlot(Player player, ItemStack itemStack) {
        itemStack = itemStack.equals(ItemStack.EMPTY) ? BackpackItem.findBackpack(player) : itemStack;
        CompoundTag tag = itemStack.getOrCreateTag();
        if (tag.contains("backpack_uuid")) {
            BackpackItem.lockedBaclpackUUID = tag.getUUID("backpack_uuid");
        }
    }

    public RegistryObject<MenuType<BackpackMenu>> getMenuType() {
        return menuType;
    }

    ///  save/load inventory  //////////////////////////////////////////////////////////////////////////////////////////
    public static void saveInventory(ItemStack backpackStack, NonNullList<ItemStack> itemStacks) {
        CompoundTag tag = backpackStack.getOrCreateTag();
        ContainerHelper.saveAllItems(tag, itemStacks);
        backpackStack.setTag(tag);
    }

    public static NonNullList<ItemStack> loadInventory(ItemStack backpackStack) {
        if (!(backpackStack.getItem() instanceof BackpackItem backpackItem)) return NonNullList.create();
        NonNullList<ItemStack> list = NonNullList.withSize(backpackItem.rowsCount * backpackItem.rowsLength, ItemStack.EMPTY);
        CompoundTag tag = backpackStack.getOrCreateTag();
        ContainerHelper.loadAllItems(tag, list);
        return list;
    }

    private Component getStackName(ItemStack itemStack) {
        MutableComponent mutablecomponent = Component.empty().append(itemStack.getHoverName());
        if (itemStack.hasCustomHoverName()) {
            mutablecomponent.withStyle(ChatFormatting.ITALIC);
        }
        return mutablecomponent;
    }

    // Забороняє класти наплічник в шалкери та інші наплічники
    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        // Вимикання одягання у слот нагрудника якщо встановлено мод Aether зі слотом плаща
        if (SoftwindPlugin.IS_AETHER_LOADED) {
            return EquipmentSlot.MAINHAND;
        }
        return EquipmentSlot.CHEST;
    }
}
