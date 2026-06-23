package ua.zeros.softwind.server.level;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

// Кастомний вибух з розміщенням каменю Енду
public class EndStarExplosion extends Explosion {
    private final RandomSource random = RandomSource.create();
    private final boolean placeEndstone;
    private final Level level;

    public EndStarExplosion(Level level, double x, double y, double z, float radius, boolean placeEndstone, Explosion.BlockInteraction blockInteraction) {
        this(level, null, x, y, z, radius, false, placeEndstone, blockInteraction);
    }

    public EndStarExplosion(Level level, @Nullable Entity entity, double x, double y, double z, float radius, boolean isFire, boolean placeEndstone, Explosion.BlockInteraction blockInteraction) {
        super(level, entity, null, null, x, y, z, radius, isFire, blockInteraction);
        this.placeEndstone = placeEndstone;
        this.level = level;
    }

    @Override
    public void finalizeExplosion(boolean p_46076_) {
        super.finalizeExplosion(p_46076_);

        if (!this.placeEndstone) return;
        for(BlockPos blockPos : this.getToBlow()) {
            for (int i = 0; i < 4; i++) {
                BlockPos rndBlockPos = blockPos.relative(Direction.getRandom(this.random));
                if (this.level.getBlockState(blockPos).isAir() && this.level.getBlockState(rndBlockPos).isSolidRender(this.level, rndBlockPos)) {
                    this.level.setBlockAndUpdate(rndBlockPos, Blocks.END_STONE.defaultBlockState());
                    break;
                }
            }
        }
    }

    public static void createAndExplode(Level level, double x, double y, double z, float radius, boolean placeEndstone, Level.ExplosionInteraction explosionInteraction) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        Explosion.BlockInteraction interaction = switch (explosionInteraction) {
            case NONE -> BlockInteraction.KEEP;
            case BLOCK -> getDestroyType(level, GameRules.RULE_BLOCK_EXPLOSION_DROP_DECAY);
            case MOB -> ForgeEventFactory.getMobGriefingEvent(level, null) ? getDestroyType(level, GameRules.RULE_MOB_EXPLOSION_DROP_DECAY) : BlockInteraction.KEEP;
            case TNT -> getDestroyType(level, GameRules.RULE_TNT_EXPLOSION_DROP_DECAY);
        };

        EndStarExplosion explosion = new EndStarExplosion(level, x, y, z, radius, placeEndstone, interaction);
        if (net.minecraftforge.event.ForgeEventFactory.onExplosionStart(level, explosion)) return;
        explosion.explode();
        explosion.finalizeExplosion(true);

        // код з server level explode для відправки пакету
        if (!explosion.interactsWithBlocks()) {
            explosion.clearToBlow();
        }

        for(ServerPlayer serverplayer : serverLevel.players()) {
            if (serverplayer.distanceToSqr(x, y, z) < 4096.0D) {
                serverplayer.connection.send(new ClientboundExplodePacket(x, y, z, radius, explosion.getToBlow(), explosion.getHitPlayers().get(serverplayer)));
            }
        }
    }

    private static Explosion.BlockInteraction getDestroyType(Level level, GameRules.Key<GameRules.BooleanValue> valueKey) {
        return level.getGameRules().getBoolean(valueKey) ? Explosion.BlockInteraction.DESTROY_WITH_DECAY : Explosion.BlockInteraction.DESTROY;
    }
}
