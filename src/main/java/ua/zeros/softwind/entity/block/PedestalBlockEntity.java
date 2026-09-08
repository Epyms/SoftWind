package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.SwBlockEntityType;

public class PedestalBlockEntity extends BlockEntity {
    private ItemStack pedestalItem = ItemStack.EMPTY;
    private AABB cachedRenderBoundingBox;

    public PedestalBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SwBlockEntityType.PEDESTAL.get(), blockPos, blockState);
    }

    public boolean haveItem() {
        return !this.pedestalItem.isEmpty();
    }

    public ItemStack getItem() {
        return this.pedestalItem;
    }

    private void setItem(ItemStack newItem) {
        this.pedestalItem = newItem;
        this.markUpdated();
    }

    public void placeItem(ItemStack newItem) {
        this.setItem(newItem);
        this.playSound(this.getPlaceItemSound(), 1.0F, 0.8F);
    }

    public void clearItem() {
        this.setItem(ItemStack.EMPTY);
        this.playSound(this.getRemoveItemSound(), 1.0F, 1.0F);
    }

    public void dropItem() {
        assert this.getLevel() != null;
        BlockPos pos = this.getBlockPos();
        ItemEntity itemEntity = new ItemEntity(this.getLevel(), pos.getX() + 0.5F, pos.getY() + 1.01F, pos.getZ() + 0.5F, this.getItem());
        this.getLevel().addFreshEntity(itemEntity);
        this.setItem(ItemStack.EMPTY);
    }

    public void playSound(SoundEvent soundEvent, float pitch, float volume) {
        assert this.getLevel() != null;
        BlockPos pos = this.getBlockPos();
        this.getLevel().playSound(null, pos.getX(), pos.getY(), pos.getZ(), soundEvent, SoundSource.PLAYERS, pitch, volume);
    }

    public SoundEvent getPlaceItemSound() {
        return SoundEvents.ITEM_FRAME_REMOVE_ITEM;
    }

    public SoundEvent getRemoveItemSound() {
        return SoundEvents.ITEM_FRAME_REMOVE_ITEM;
    }

    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("pedestal_item")) {
            this.pedestalItem = ItemStack.of(compoundTag.getCompound("pedestal_item"));
        }
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (this.pedestalItem != null) {
            CompoundTag persistentTag = new CompoundTag();
            this.pedestalItem.save(persistentTag);
            compoundTag.put("pedestal_item", persistentTag);
            System.out.println(compoundTag);
        }
    }

    /// Повертає розмір AABB для відсікання Frustum при рендері
    /// Позиція ніколи не буде змінюватися тому не меє сенсу кожного кадру створювати новий AABB і засмічувати пам'ять
    @Override
    public @NotNull AABB getRenderBoundingBox() {
        if (this.cachedRenderBoundingBox == null) {
            this.cachedRenderBoundingBox = super.getRenderBoundingBox().inflate(0.0D, 1.0D, 0.0D);
        }
        return this.cachedRenderBoundingBox;
    }

    ///  Для оновлення даних ентіті на клієнті  ////////////////////////////////////////////////////////////////////////
    @Override
    public @NotNull CompoundTag getUpdateTag() {
        CompoundTag nbt = new CompoundTag();
        this.saveAdditional(nbt);
        return nbt;
    }

    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @SuppressWarnings("DataFlowIssue")
    private void markUpdated() {
        this.setChanged();
        this.level.sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
    }
}
