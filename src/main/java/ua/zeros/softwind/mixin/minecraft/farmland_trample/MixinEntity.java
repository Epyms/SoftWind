package ua.zeros.softwind.mixin.minecraft.farmland_trample;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

// Механіка витоптування блоку поля
@SuppressWarnings("resource")
@Mixin(Entity.class)
public abstract class MixinEntity {

    @Shadow public abstract Level level();
    @Shadow public abstract Vec3 getDeltaMovement();
    @Shadow public abstract double getX();
    @Shadow public abstract double getY();
    @Shadow public abstract double getZ();
    @Shadow public abstract boolean isShiftKeyDown();

    @SuppressWarnings("ConstantValue")
    @Inject(method = "move", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;stepOn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;)V"), locals = LocalCapture.CAPTURE_FAILSOFT)
    public void move(MoverType p_19973_, Vec3 p_19974_, CallbackInfo ci, Vec3 vec3, double d0, boolean flag4, boolean flag, BlockPos blockpos, BlockState blockstate, Block block) {
        if ((Object)this instanceof LivingEntity && !this.level().isClientSide() && block.equals(Blocks.FARMLAND)) {

            float speed;
            if ((Object)this instanceof ServerPlayer serverPlayer) {
                Vec3 pos = serverPlayer.position();
                float x = (float)(serverPlayer.xCloak - pos.x());
                float z = (float)(serverPlayer.zCloak - pos.z());
                speed = Mth.abs((x + z) / 4);
                this.softwind$tryTurnToDirt(blockstate, blockpos, speed);
            } else {
                speed = Mth.sqrt( (float)((this.getDeltaMovement().x() * this.getDeltaMovement().x()) + (this.getDeltaMovement().z() * this.getDeltaMovement().z())) );
            }

            // поле не затоптуватиметься якщо це селянин з професією фермер
            if ((Object)this instanceof Villager villager) {
                if (villager.getVillagerData().getProfession().equals(VillagerProfession.FARMER)) speed = 0.0F;
            }

            this.softwind$tryTurnToDirt(blockstate, blockpos, speed);
        }
    }

    @Unique
    private void softwind$tryTurnToDirt(BlockState blockstate, BlockPos blockpos, float speed) {
        RandomSource randomSource= RandomSource.create();
        float f = randomSource.nextFloat();
        // зменшує ймовірність коли затиснений shift
        if (f < speed / (this.isShiftKeyDown() ? 15 : 5) && !this.level().getBlockState(blockpos.below()).is(BlockTags.FENCES)) {
            this.level().setBlock(blockpos, Blocks.DIRT.defaultBlockState(), 2);
            this.level().gameEvent(GameEvent.BLOCK_CHANGE, blockpos, GameEvent.Context.of(((Entity)(Object)this), blockstate));
        }
    }
}
