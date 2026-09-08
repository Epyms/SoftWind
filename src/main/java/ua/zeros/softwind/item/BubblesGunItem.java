package ua.zeros.softwind.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.client.SwParticleType;

public class BubblesGunItem extends Item {
    private static final int MAX_FUEL = 300; // Максимальна міцність

    public BubblesGunItem(Properties properties) {
        super(properties);
    }

    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        if (this.isEmpty(itemstack)) return InteractionResultHolder.pass(itemstack);
        player.startUsingItem(interactionHand);
        return InteractionResultHolder.consume(itemstack);
    }

    @Override
    public void onUseTick(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack itemStack, int p_41431_) {
        if (this.isEmpty(itemStack)) {
            livingEntity.stopUsingItem();
            return;
        }
        if (livingEntity instanceof Player player && !player.getAbilities().instabuild) {
            this.reduceFuel(itemStack, -1);
        }

        Vec3 look = livingEntity.getLookAngle();
        Vec3 eyePos = livingEntity.getEyePosition();

        // Десь на рівні очей, як і лук
        double spawnX = eyePos.x + look.x * 0.8D;
        double spawnY = eyePos.y - 0.2D + look.y * 0.8D;
        double spawnZ = eyePos.z + look.z * 0.8D;

        // базове прискорення частинки
        Vec3 entityMotion = livingEntity.getDeltaMovement();
        double vx = look.x * (livingEntity.getRandom().nextFloat() * 2) + entityMotion.x;
        double vy = look.y * (livingEntity.getRandom().nextFloat() * 2) + entityMotion.y;
        double vz = look.z * (livingEntity.getRandom().nextFloat() * 2) + entityMotion.z;

        level.addParticle(SwParticleType.SOAP_BUBBLE.get(), spawnX, spawnY, spawnZ, vx, vy, vz);
    }

    public void reduceFuel(ItemStack stack, int amount) {
        CompoundTag tag = stack.getOrCreateTag();
        int current = this.bubbleFuel(stack);
        tag.putInt("bubble_fuel", Math.max(0, current + amount));
        stack.setTag(tag);
    }

    public int bubbleFuel(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.contains("bubble_fuel") ? tag.getInt("bubble_fuel") : MAX_FUEL;
    }

    public boolean isEmpty(ItemStack stack) {
        return this.bubbleFuel(stack) <= 0;
    }

    /// Щоб зміна nbt у предмета не перезапускало анімацію
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    /// Час анімації
    @Override
    public int getUseDuration(@NotNull ItemStack itemStack) {
        return 72000;
    }

    @Override
    public @NotNull UseAnim getUseAnimation(@NotNull ItemStack p_43105_) {
        return UseAnim.BLOCK;
    }

    @Override
    public boolean canPerformAction(ItemStack stack, net.minecraftforge.common.ToolAction toolAction) {
        return net.minecraftforge.common.ToolActions.DEFAULT_SHIELD_ACTIONS.contains(toolAction);
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        return bubbleFuel(stack) < MAX_FUEL; // Показувати смужку, якщо є знос
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        return Math.round((float) this.bubbleFuel(stack) / MAX_FUEL * 13.0F);
    }

    @Override
    public int getBarColor(@Nullable ItemStack stack) {
        return 5000447;
    }
}
