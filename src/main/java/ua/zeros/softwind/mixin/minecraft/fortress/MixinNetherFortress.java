package ua.zeros.softwind.mixin.minecraft.fortress;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.block.ModBlocks;

// Замінює у всіх підкласах незерський паркан на золоті ґрати, крім балкона
@Mixin(value = {
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.BridgeStraight.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleCorridorStairsPiece.class,
//        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleCorridorTBalcony.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleEntrance.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleSmallCorridorLeftTurnPiece.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleSmallCorridorPiece.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleSmallCorridorRightTurnPiece.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.CastleStalkRoom.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.MonsterThrone.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.RoomCrossing.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.StairsRoom.class,
        net.minecraft.world.level.levelgen.structure.structures.NetherFortressPieces.BridgeCrossing.class,
})
public class MixinNetherFortress {
    @Redirect(method = "postProcess", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;defaultBlockState()Lnet/minecraft/world/level/block/state/BlockState;"))
    public BlockState postProcess(Block instance) {
        return instance.equals(Blocks.NETHER_BRICK_FENCE) ? ModBlocks.GOLDEN_BARS.get().defaultBlockState() : instance.defaultBlockState();
    }
}
