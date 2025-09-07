package ua.zeros.softwind.server;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.LivingEntityPathUpdatePacket.EntityPatch;

import java.util.ArrayList;
import java.util.List;

public class ServerEvents {

    @SubscribeEvent
    public static void onLoadLevel(ServerStartingEvent event) {
        new ServerData();
    }

    // Надсилає гравцю шляхи мобів навколо, тільки якщо гравець має рівень доступу 1 (може вмикати креатив) | рівень 0 це Operator
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (!event.player.level().isClientSide && event.phase == TickEvent.Phase.END && event.player.hasPermissions(1)) {
           sendNearbyMobsPaths((ServerPlayer) event.player, 128);
        }
    }

    // Отримує мобів навколо гравця в заданому радіусі й надсилають пакет з координатами клієнту
    public static void sendNearbyMobsPaths(ServerPlayer player, double radius) {
        List<Mob> mobs = player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(radius), mob -> mob.getNavigation().getPath() != null);

        List<EntityPatch> entityPatchList = new ArrayList<>();

        for (Mob mob : mobs) {
            List<BlockPos> pathPoints = new ArrayList<>();
            Path path = mob.getNavigation().getPath();
            if (path != null) {
                for (int i = 0; i < path.getNodeCount(); i++) {
                    Node node = path.getNode(i);
                    pathPoints.add(new BlockPos(node.x, node.y, node.z));
                }

                if (!pathPoints.isEmpty()) {
                    entityPatchList.add(new EntityPatch(pathPoints, path.getNextNodeIndex() - 1));
                }
            }
        }

        if (!entityPatchList.isEmpty()) {
            ModNetwork.sendEntityPathUpdatePacket(player, entityPatchList);
        }
    }
}
