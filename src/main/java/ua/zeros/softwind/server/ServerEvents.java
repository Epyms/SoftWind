package ua.zeros.softwind.server;

import com.google.common.hash.Hashing;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraftforge.registries.RegisterEvent;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.data.worldgen.structure.SwBuiltinStructureSets;
import ua.zeros.softwind.data.worldgen.structure.SwStructurePoolElementType;
import ua.zeros.softwind.data.worldgen.structure.SwStructureType;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.animal.Duck;
import ua.zeros.softwind.entity.decoration.HorseLeashFenceKnotEntity;
import ua.zeros.softwind.interfaces.minecraft.IMobGoalDebug;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.item.capability.BubbleGunCapabilityProvider;
import ua.zeros.softwind.item.capability.HatItemCapabilityProvider;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.LivingEntityPathUpdatePacket.EntityPatch;
import ua.zeros.softwind.server.network.packet.SWClientboundGameEventPacket;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class ServerEvents {

    public static void onCreateServer(IEventBus modEventBus, IEventBus forgeEventBus) {
        modEventBus.addListener(ServerEvents::onEntityAttributeCreation);
        modEventBus.addListener(ServerEvents::onEntityAttributeModification);
        modEventBus.addListener(ModSpawnPlacements::onSpawnPlacementRegisterEvent);
        modEventBus.addListener(ServerEvents::onRegister);
    }

    ///  IModEventBus  /////////////////////////////////////////////////////////////////////////////////////////////////
    public static void onEntityAttributeCreation(EntityAttributeCreationEvent event) { ModEntityType.createDefaultAttribute(event); }
    public static void onEntityAttributeModification(EntityAttributeModificationEvent event) { ModEntityType.modifyAttributes(event); }

    public static void onRegister(RegisterEvent event) {
        ResourceKey<? extends Registry<?>> registryKey = event.getRegistryKey();

        if (registryKey.equals(Registries.STRUCTURE_POOL_ELEMENT)) {
            SwStructurePoolElementType.register();
            return;
        }

        if (registryKey.equals(Registries.STRUCTURE_SET)) {
            SwBuiltinStructureSets.register();
            return;
        }

        if (registryKey.equals(Registries.STRUCTURE_TYPE)) {
            SwStructureType.register();
        }
    }

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private static boolean isSulfurBlockNearby(LevelAccessor level, BlockPos pos) {
        for (int i = 0; i < 4; i++) {
            BlockState state = level.getBlockState(pos.below(i));
            if (state.is(SwBlocks.POTENT_SULFUR.get())) {
                return true;
//                PotentSulfurState sulfurState = state.getValue(PotentSulfurBlock.STATE);
//                if (sulfurState ==  PotentSulfurState.DORMANT || sulfurState ==  PotentSulfurState.WET) {
//                    return true;
//                }
            }
        }
        return false;
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!event.getEntity().level().isClientSide() && event.getTarget() instanceof IMobGoalDebug iMobGoalDebug) {
            if (!event.getEntity().getMainHandItem().is(ModItems.MAGIC_STICK.get())) return;
            iMobGoalDebug.sw$goalDebugSwitch(event.getEntity());
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer serverPlayer && event.getEntity().level() instanceof ServerLevel serverLevel) {
            // Відправка хешованого сіду світу, для, щоб не можна було на клієнті дізнатися сід, але й при цьому мати унікальне число для генерації зірок
            ModNetwork.sendWorldSeedPacket(serverPlayer, Hashing.sha256().hashLong(serverLevel.getSeed()).asLong());

            /// Синхронізація ігрових правил з клієнтом  ///////////////////////////////////////////////////////////////
            GameRules gameRules = serverLevel.getGameRules();
            int bloodMoonSkyColor = gameRules.getRule(ModGameRules.BLOOD_MOON_SKY_COLOR).get();
            int bloodMoonFogColor = gameRules.getRule(ModGameRules.BLOOD_MOON_CLOUD_COLOR).get();
            int bloodMoonColor = gameRules.getRule(ModGameRules.BLOOD_MOON_COLOR).get();
            ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BLOOD_MOON_SKY_COLOR, bloodMoonSkyColor);
            ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BLOOD_MOON_CLOUD_COLOR, bloodMoonFogColor);
            ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BLOOD_MOON_COLOR, bloodMoonColor);

            boolean betaKnockback = gameRules.getRule(ModGameRules.BETA_KNOCKBACK).get();
            ModNetwork.sendModClientboundGameEventPacketToAllPlayers(SWClientboundGameEventPacket.BETA_KNOCKBACK, betaKnockback ? 1.0F : 0.0F);
        }
    }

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
        Item item = event.getObject().getItem();
        if (item == ModItems.VILLAGER_HAT.get()) {
            event.addCapability(HatItemCapabilityProvider.HAT_CAPABILITY_ID, new HatItemCapabilityProvider());
        } else if (item == ModItems.BUBBLE_GUN.get()) {
            event.addCapability(BubbleGunCapabilityProvider.CAPABILITY_ID, new BubbleGunCapabilityProvider());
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
