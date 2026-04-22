package ua.zeros.softwind.server;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.decoration.HorseLeashFenceKnotEntity;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.item.capability.HatItemCapabilityProvider;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.LivingEntityPathUpdatePacket.EntityPatch;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class ServerEvents {

    public static void onCreateServer(IEventBus modEventBus, IEventBus forgeEventBus) {
        modEventBus.addListener(ServerEvents::onEntityAttributeCreation);
        modEventBus.addListener(ServerEvents::onEntityAttributeModification);
        modEventBus.addListener(ModSpawnPlacements::onSpawnPlacementRegisterEvent);
    }

    ///  IModEventBus  /////////////////////////////////////////////////////////////////////////////////////////////////
    public static void onEntityAttributeCreation(EntityAttributeCreationEvent event) { ModEntityType.createDefaultAttribute(event); }

    public static void onEntityAttributeModification(EntityAttributeModificationEvent event) {
        event.add(EntityType.WANDERING_TRADER, Attributes.MAX_HEALTH, 666.13F);
        event.add(EntityType.WANDERING_TRADER, Attributes.ATTACK_DAMAGE, 2.0F);
//        event.add(EntityType.WANDERING_TRADER, Attributes.MOVEMENT_SPEED, 20.0F);
    }
    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @SubscribeEvent
    public static void onBlockClick(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) return;

        Player player = event.getEntity();
        BlockPos hitPos = event.getHitVec().getBlockPos();
        BlockState state = player.level().getBlockState(hitPos);
        boolean isOffHand = event.getHand() == InteractionHand.MAIN_HAND;
        if (isOffHand && state.is(BlockTags.FENCES) && player.getVehicle() instanceof Horse horse && !horse.isLeashed() && !horse.getArmor().isEmpty()) {
            horse.setLeashedTo(player, true);
            HorseLeashFenceKnotEntity.bindPlayerMobs(player, player.level(), hitPos);
        }
    }

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<ItemStack> event) {
        if (event.getObject().getItem() == ModItems.VILLAGER_HAT.get()) {
            event.addCapability(HatItemCapabilityProvider.HAT_CAPABILITY_ID, new HatItemCapabilityProvider());
        }
    }

    @SubscribeEvent
    public static void onServerStartingEvent(ServerStartingEvent event) {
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
