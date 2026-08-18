package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModBlockEntityType;
import ua.zeros.softwind.server.data.PipeManagerData;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public class PipeBlockEntity extends BlockEntity {
    private final List<ItemStack> items = new ArrayList<>();
    private UUID networkId;

    public PipeBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.PIPE.get(), blockPos, blockState);
    }

    public void setNetworkId(UUID networkId) {
        this.networkId = networkId;
    }

    public UUID getNetworkId() {
        return this.networkId;
    }

    // Викликається коли блок завантажено або розміщено у світі
    @Override
    public void onLoad() {
        super.onLoad();
        this.getPipeManager((pipeManagerData) -> {
            pipeManagerData.addPipe(this, this.worldPosition);
            System.out.println("PipeBlockEntity onLoad");
        });
    }

    // Викликається коли блок вивантажується з чанку
    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        this.getPipeManager((pipeManagerData) -> {
            pipeManagerData.removePipe(this, this.worldPosition);
            System.out.println("PipeBlockEntity unLoad");
        });
    }

    // Викликається коли блок зламано
    @Override
    public void setRemoved() {
        super.setRemoved();
        this.getPipeManager((pipeManagerData) -> {
            pipeManagerData.removePipe(this, this.worldPosition);
            System.out.println("PipeBlockEntity setRemoved");
        });
    }

    private void getPipeManager(Consumer<PipeManagerData> consumer) {
        if (this.level instanceof ServerLevel serverLevel) {
            PipeManagerData pipeManagerData = PipeManagerData.get(serverLevel);
            if (pipeManagerData != null) consumer.accept(PipeManagerData.get(serverLevel));
        }
    }
}
