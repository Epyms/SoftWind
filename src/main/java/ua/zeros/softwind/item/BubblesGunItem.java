package ua.zeros.softwind.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.client.ClientAnimations;
import ua.zeros.softwind.client.SwParticleType;
import ua.zeros.softwind.client.SwSoundEvents;
import ua.zeros.softwind.item.capability.BubbleGunCapability;
import ua.zeros.softwind.item.capability.BubbleGunCapabilityProvider;

import java.util.function.Consumer;

public class BubblesGunItem extends Item {
    public static final int MAX_FUEL = 300; // Максимальна міцність

    public BubblesGunItem(Properties properties) {
        super(properties);
    }

    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        if (isEmpty(itemstack)) {
            return InteractionResultHolder.pass(itemstack);
        }
        player.startUsingItem(interactionHand);
        return InteractionResultHolder.consume(itemstack);
    }

    @Override
    public void onUseTick(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack itemStack, int useTime) {
        if (isEmpty(itemStack)) {
            livingEntity.stopUsingItem();
            return;
        }

        // Виконується як на клієнті, так і на сервері, з періодичною синхронізацією
        if (livingEntity instanceof ServerPlayer player && !player.getAbilities().instabuild) {
            reduceFuel(itemStack, -1);
        }



        if (level.isClientSide() && livingEntity.getUseItemRemainingTicks() % 2 == 0) {
            Vec3 look = livingEntity.getLookAngle();
            Vec3 eyePos = livingEntity.getEyePosition();

            // Десь на рівні очей, як і лук
            double spawnX = eyePos.x + look.x * 0.8D;
            double spawnY = eyePos.y - 0.2D + look.y * 0.8D;
            double spawnZ = eyePos.z + look.z * 0.8D;

            RandomSource random = livingEntity.getRandom();
            // базове прискорення частинки
            Vec3 entityMotion = livingEntity.getDeltaMovement();
            double vx = look.x * (random.nextFloat() * 2) + entityMotion.x;
            double vy = look.y * (random.nextFloat() * 2) + entityMotion.y;
            double vz = look.z * (random.nextFloat() * 2) + entityMotion.z;

            level.addParticle(SwParticleType.SOAP_BUBBLE.get(), spawnX, spawnY, spawnZ, vx, vy, vz);
            float pitch = (0.75F + random.nextFloat() / 4) + random.nextFloat() / 3;
            level.playLocalSound(spawnX, spawnY, spawnZ, SwSoundEvents.BUBBLE_GUN_SHOOT.get(), SoundSource.PLAYERS, 1.0F, pitch, false);
        }
    }

    /// Змінює кількість палива і повертає поточну
    public static void reduceFuel(ItemStack stack, int amount) {
        getCapability(stack).reduceFuel(amount);
    }

    public static int getFuel(ItemStack stack) {
        return getCapability(stack).getFuel();
    }

    public static boolean isEmpty(ItemStack stack) {
        return getCapability(stack).isEmpty();
    }

    public static BubbleGunCapability getCapability(@NotNull ItemStack bubbleGun) {
        return bubbleGun.getCapability(BubbleGunCapabilityProvider.DATA).resolve().orElse(null);
    }

    /// Щоб зміна nbt у предмета не перезапускало анімацію
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    /// Підміна анімації використання предмета для руки,
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(ClientAnimations.getAnimationBubbleGun());
    }

    /// Час анімації
    @Override
    public int getUseDuration(@NotNull ItemStack itemStack) {
        return 72000;
    }

    @Override
    public @NotNull UseAnim getUseAnimation(@NotNull ItemStack p_43105_) {
        return UseAnim.NONE;
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
        return ToolActions.DEFAULT_SHIELD_ACTIONS.contains(toolAction);
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        return getFuel(stack) < MAX_FUEL; // Показувати смужку, якщо є витрата палива
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        return Math.round((float) getFuel(stack) / MAX_FUEL * 13.0F);
    }

    @Override
    public int getBarColor(@Nullable ItemStack stack) {
        return 5000447;
    }

    /// Чи потрібно продовжувати анімацію руки/(використання предмета) кили у нього змінюється nbt тег
//    @Override
//    public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack) {
//        System.out.println((oldStack.getItem() == newStack.getItem()) + " | " + super.canContinueUsing(oldStack, newStack));
//        return oldStack.getItem() == newStack.getItem();
//    }

    @Override
    public CompoundTag getShareTag(ItemStack stack) {
        CompoundTag tag = super.getShareTag(stack);
        if (tag == null) tag = new CompoundTag();
        BubbleGunCapabilityProvider.serializeFromData(getCapability(stack), tag);
        return tag;
    }

    /// Для синхронізації Capabilit з клієнтом
    @Override
    public void readShareTag(ItemStack itemStack, @Nullable CompoundTag nbt) {
        super.readShareTag(itemStack, nbt);
        if (nbt == null) return;
        BubbleGunCapabilityProvider.deserializeToData(getCapability(itemStack), nbt);
    }
}
