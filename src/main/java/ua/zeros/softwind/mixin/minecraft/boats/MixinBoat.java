package ua.zeros.softwind.mixin.minecraft.boats;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Вимикає прискорення човна на льоду
@Mixin(Boat.class)
public class MixinBoat {
    @Redirect(method = "getGroundFriction", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getFriction(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;)F"))
    public float modifyGroundFriction(BlockState instance, LevelReader levelReader, BlockPos blockPos, Entity entity) {
        return instance.getBlock() instanceof IceBlock ? 0.6F : instance.getFriction(levelReader, blockPos, entity);
    }
}
