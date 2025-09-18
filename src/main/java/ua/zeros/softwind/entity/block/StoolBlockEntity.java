package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.entity.ModBlockEntityType;

import java.util.UUID;

public class StoolBlockEntity extends BlockEntity {
    private static final Logger LOGGER = LoggerFactory.getLogger(SoftWind.MODID + "/StoolBlockEntity");

    private UUID sittingEntityUUID;

    public StoolBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.STOOL.get(), blockPos, blockState);
    }

    public void setSittingUUID(LivingEntity livingEntity) {
        this.sittingEntityUUID = livingEntity != null ? livingEntity.getUUID() : null;
        this.markUpdated();
    }

    public boolean isOwner(LivingEntity livingEntity) {
        return this.sittingEntityUUID != null && this.sittingEntityUUID.equals(livingEntity.getUUID());
    }

    ///  Збереження/Завантаження даних BlockEntity  ////////////////////////////////////////////////////////////////////
    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("sitting_uuid")) this.sittingEntityUUID = compoundTag.getUUID("sitting_uuid");
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (this.sittingEntityUUID != null) compoundTag.putUUID("sitting_uuid", this.sittingEntityUUID);
    }

    ///  Методи які потрібні для синхронізації BlockEntity клієнта з сервером  /////////////////////////////////////////
    // Встановлює nbt теги для синхронізації BlockEntity у клієнта з сервером
//    @Override
//    public @NotNull CompoundTag getUpdateTag() {
//        CompoundTag nbt = new CompoundTag();
//        nbt.putString("connection_uuid", this.connectionUUID);
//        return nbt;
//    }
//
//    public ClientboundBlockEntityDataPacket getUpdatePacket() {
//        return ClientboundBlockEntityDataPacket.create(this);
//    }

    private void markUpdated() {
        this.setChanged();
        if (this.level == null) {
            LOGGER.error("Не вдалося відправити оновлення блока, level == null");
            return;
        }
        this.level.sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
    }
}
