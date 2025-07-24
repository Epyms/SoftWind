package ua.zeros.softwind.server.network.packet.devmenu;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraftforge.network.NetworkEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SpawnVillagerPacket {

    private static final Map<String, VillagerProfession> PROFESSION_MAP = new HashMap<>();

    static {
        PROFESSION_MAP.put("none", VillagerProfession.NONE);
        PROFESSION_MAP.put("armorer", VillagerProfession.ARMORER);
        PROFESSION_MAP.put("butcher", VillagerProfession.BUTCHER);
        PROFESSION_MAP.put("cartographer", VillagerProfession.CARTOGRAPHER);
        PROFESSION_MAP.put("cleric", VillagerProfession.CLERIC);
        PROFESSION_MAP.put("farmer", VillagerProfession.FARMER);
        PROFESSION_MAP.put("fisherman", VillagerProfession.FISHERMAN);
        PROFESSION_MAP.put("fletcher", VillagerProfession.FLETCHER);
        PROFESSION_MAP.put("leatherworker", VillagerProfession.LEATHERWORKER);
        PROFESSION_MAP.put("librarian", VillagerProfession.LIBRARIAN);
        PROFESSION_MAP.put("mason", VillagerProfession.MASON);
        PROFESSION_MAP.put("nitwit", VillagerProfession.NITWIT);
        PROFESSION_MAP.put("shepherd", VillagerProfession.SHEPHERD);
        PROFESSION_MAP.put("toolsmith", VillagerProfession.TOOLSMITH);
        PROFESSION_MAP.put("weaponsmith", VillagerProfession.WEAPONSMITH);
    }

    private final VillagerProfession profession;

    public SpawnVillagerPacket(VillagerProfession profession) {
        this.profession = profession;
    }

    public static void encode(SpawnVillagerPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.profession.name());
    }

    public static SpawnVillagerPacket decode(FriendlyByteBuf buf) {
        return new SpawnVillagerPacket(PROFESSION_MAP.get(buf.readUtf()));
    }

    public static void handle(SpawnVillagerPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (ctx.get().getDirection().getReceptionSide().isClient()) return;

            ServerPlayer serverPlayer = ctx.get().getSender();
            if (serverPlayer == null || !serverPlayer.isCreative()) return;
            ServerLevel serverLevel = serverPlayer.serverLevel();

            spawn(serverLevel, serverPlayer, msg.profession);
        });
        ctx.get().setPacketHandled(true);
    }

    // Спавнить селянина з усіма торговими пропозиціями
    public static void spawn(ServerLevel serverLevel, ServerPlayer serverPlayer, VillagerProfession profession) {
        Villager villager = EntityType.VILLAGER.create(serverLevel);
        if (villager != null) {
            villager.setVillagerData(
                    villager.getVillagerData()
                            .setProfession(profession)
                            .setLevel(5)
                            .setType(VillagerType.PLAINS)
            );

            Int2ObjectMap<VillagerTrades.ItemListing[]> trades = VillagerTrades.TRADES.get(profession);
            if (!trades.isEmpty()) {
                RandomSource randomSource = RandomSource.create();
                MerchantOffers offers = villager.getOffers();

                trades.forEach((i, items) -> {
                    for (VillagerTrades.ItemListing item : items) {
                        offers.add(item.getOffer(villager, randomSource));
                    }
                });

                villager.moveTo(serverPlayer.position());
                serverLevel.addFreshEntity(villager);
            }
        }
    }
}
