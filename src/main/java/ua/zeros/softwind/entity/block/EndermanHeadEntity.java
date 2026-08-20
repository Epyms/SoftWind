package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.block.AbstractPoweredSkullBlock;
import ua.zeros.softwind.entity.SwBlockEntityType;

public class EndermanHeadEntity extends BlockEntity {
    public static BlockEntityTicker<EndermanHeadEntity> TICKER_CLIENT = (level, pos, state, entity) -> {};
    public static BlockEntityTicker<EndermanHeadEntity> TICKER_SERVER = (level, pos, state, entity) -> {
        if (level instanceof ServerLevel serverLevel) {
            for (ServerPlayer player : serverLevel.players()) {
                // 32 блоки у квадраті = 1024.0D. Використовуємо distanceToSqr для максимальної швидкості (без вирахування кореня)
                double distanceSq = player.distanceToSqr(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D);
                if (distanceSq <= 1024.0D) {
                    if (entity.isLookingAtMe(player)) {
                        if (!entity.powered) AbstractPoweredSkullBlock.powerSwitch(level, state, pos, true);
                        entity.setCreepy(true);
                        return;
                    }
                }
            }

            AbstractPoweredSkullBlock.powerSwitch(level, state, pos, false);
            entity.setCreepy(false);
        }
    };

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private boolean powered;
    private boolean creepy;

    public EndermanHeadEntity(BlockPos blockPos, BlockState blockState) {
        super(SwBlockEntityType.ENDERMAN_HEAD.get(), blockPos, blockState);
    }

    public boolean isCreepy() {
        return this.creepy;
    }

    public void setCreepy(boolean creepy) {
        if (this.creepy == creepy) return;
        this.powered = creepy;
        this.creepy = creepy;
        this.markUpdated();
    }

    public boolean isLookingAtMe(Player player) {
        ItemStack headStack = player.getInventory().armor.get(3);
        if (headStack.isEnderMask(player, null)) return false;

        // Позиція голови
        Vec3 eyePos = player.getEyePosition(1.0F);
        BlockPos pos = this.getBlockPos();
        Vec3 blockCenter = new Vec3(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D);

        Vec3 toBlock = blockCenter.subtract(eyePos);
        double distance = toBlock.length();
        Vec3 viewVec = player.getViewVector(1.0F);

        // Скалярний добуток
        toBlock = toBlock.normalize();
        double dotProduct = viewVec.dot(toBlock);

        // Розраховуємо широкий "конус" допуску (трохи ширший за ванільного Ендермена, щоб не промахнутися зблизька)
        // Чим ближче гравець, тим ширший конус. Чим далі — тим вужчий.
        double threshold = 1.0 - (0.5 / Math.max(distance, 1.0));
        if (dotProduct < threshold) return false; // коли погляд не в конусі

        // Raycast
        // Запас променя на 2 блоки, для гарантованого отримання блока
        Vec3 endPos = eyePos.add(viewVec.scale(distance + 2.0D));
        ClipContext context = new ClipContext(eyePos, endPos, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player);
        BlockHitResult hitResult = player.level().clip(context);
        return hitResult.getType() == HitResult.Type.BLOCK && hitResult.getBlockPos().equals(pos);
    }

    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("creepy")) {
            this.creepy = compoundTag.getBoolean("creepy");
        }
        if (compoundTag.contains("powered")) {
            this.powered =  compoundTag.getBoolean("powered");
        }
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        compoundTag.putBoolean("powered", this.powered);
        compoundTag.putBoolean("creepy", this.creepy);
    }

    ///  Для оновлення даних ентіті на клієнті  ////////////////////////////////////////////////////////////////////////
    @Override
    public @NotNull CompoundTag getUpdateTag() {
        CompoundTag nbt = new CompoundTag();
        nbt.putBoolean("creepy", this.creepy);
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
