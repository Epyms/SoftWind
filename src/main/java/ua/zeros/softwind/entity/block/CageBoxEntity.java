package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModBlockEntityType;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashMap;
import java.util.Map;

@ParametersAreNonnullByDefault
public class CageBoxEntity extends BlockEntity {

    private CompoundTag entityData;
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
            this.ambient = AMBIENT_MAP.get(this.entityData.getString("id"));
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (this.entityData != null && this.entityName != null) {
            CompoundTag entityData = new CompoundTag();
            entityData.put("data", this.entityData);
            entityData.putString("name", this.entityName);
            compoundTag.put("entityData", entityData);
        }
    }

    public void playEntityAmbient() {
        if (this.ambient == null || this.level == null) return;
        this.level.playSound(null, this.getBlockPos(), this.ambient, SoundSource.BLOCKS, 0.3F, 1.0F);
        System.out.println("playEntityAmbient");
    }

    private static final Map<String, SoundEvent> AMBIENT_MAP = new HashMap<>();
    static {
        AMBIENT_MAP.put("minecraft:pig", SoundEvents.PIG_AMBIENT);
        AMBIENT_MAP.put("minecraft:chicken", SoundEvents.CHICKEN_AMBIENT);
    }
}
