package ua.zeros.softwind.entity.projectile;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

/// Копія ванільного класу, тільки для заміни наслідування, де змінена взаємодія з колізією
public abstract class CollisionThrowableItemProjectile extends CollisionThrowableProjectile implements ItemSupplier {
    private static final EntityDataAccessor<ItemStack> DATA_ITEM_STACK = SynchedEntityData.defineId(CollisionThrowableItemProjectile.class, EntityDataSerializers.ITEM_STACK);

    public CollisionThrowableItemProjectile(EntityType<? extends CollisionThrowableProjectile> entityType, Level level) {
        super(entityType, level);
    }

//    public CollisionThrowableItemProjectile(EntityType<? extends CollisionThrowableProjectile> entityType, double x, double y, double z, Level level) {
//        super(entityType, x, y, z, level);
//    }

    public CollisionThrowableItemProjectile(EntityType<? extends CollisionThrowableProjectile> entityType, LivingEntity livingEntity, Level level) {
        super(entityType, livingEntity, level);
    }

    public void setItem(ItemStack p_37447_) {
        if (!p_37447_.is(this.getDefaultItem()) || p_37447_.hasTag()) {
            this.getEntityData().set(DATA_ITEM_STACK, p_37447_.copyWithCount(1));
        }

    }

    protected abstract Item getDefaultItem();

    protected ItemStack getItemRaw() {
        return this.getEntityData().get(DATA_ITEM_STACK);
    }

    public @NotNull ItemStack getItem() {
        ItemStack itemstack = this.getItemRaw();
        return itemstack.isEmpty() ? new ItemStack(this.getDefaultItem()) : itemstack;
    }

    protected void defineSynchedData() {
        this.getEntityData().define(DATA_ITEM_STACK, ItemStack.EMPTY);
    }

    public void addAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        ItemStack itemstack = this.getItemRaw();
        if (!itemstack.isEmpty()) {
            compoundTag.put("Item", itemstack.save(new CompoundTag()));
        }

    }

    public void readAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        ItemStack itemstack = ItemStack.of(compoundTag.getCompound("Item"));
        this.setItem(itemstack);
    }
}
