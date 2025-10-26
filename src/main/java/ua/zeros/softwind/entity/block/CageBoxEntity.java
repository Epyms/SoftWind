package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModBlockEntityType;
import ua.zeros.softwind.utils.CompoundTagUtil;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class CageBoxEntity extends BlockEntity {

    private CompoundTag entityData;
    private float ambientVolume;
    private float ambientPitch;
    private SoundEvent ambient;
    private String entityName;

    public CageBoxEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.CAGE_BOX.get(), blockPos, blockState);
    }

    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("entityData")) {
            CompoundTag entityData = compoundTag.getCompound("entityData");
            this.entityData = entityData.getCompound("data");
            this.entityName = entityData.getString("name");
            CompoundTag ambientSound = entityData.getCompound("ambientSound");
            this.ambient = CompoundTagUtil.readSoundEventFromNbt(ambientSound);
            this.ambientVolume = ambientSound.getFloat("volume");
            this.ambientPitch = ambientSound.getFloat("pitch");
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (this.entityData != null && this.entityName != null) {
            CompoundTag entityData = new CompoundTag();
            entityData.put("data", this.entityData);
            entityData.putString("name", this.entityName);
            CompoundTag ambientSound = CompoundTagUtil.createNbtFromSoundEvent(this.ambient);
            ambientSound.putFloat("volume", this.ambientVolume);
            ambientSound.putFloat("pitch", this.ambientPitch);
            entityData.put("ambientSound", ambientSound);
            compoundTag.put("entityData", entityData);
        }
    }

    public void playEntityAmbient() {
        if (this.ambient != null && this.level != null) this.level.playSound(null, this.getBlockPos(), this.ambient, SoundSource.BLOCKS, this.ambientVolume, this.ambientPitch);
    }
}
