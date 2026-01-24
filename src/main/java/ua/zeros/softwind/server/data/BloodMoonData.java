package ua.zeros.softwind.server.data;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.server.ModGameRules;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.SWClientboundGameEventPacket;

// Дані Кривавого Місяця для кожного виміру (оновлюється тільки в Overworld)
// автоматично зберігаються в даних світу
@SuppressWarnings({"FieldCanBeLocal", "unused"})
public class BloodMoonData extends SavedData {
    private final RandomSource randomSource;
    private final ServerLevel level;
    private boolean enabled;

    private float bloodMoonLevel;
    private float oBloodMoonLevel;

    private final boolean isOverworld;

    public BloodMoonData(ServerLevel serverLevel) {
        this.isOverworld = serverLevel.dimension().equals(Level.OVERWORLD);
        this.randomSource = RandomSource.create();
        this.level = serverLevel;
        this.enabled = false;
        this.setDirty();
    }

    private boolean canSet = false; // щоб ймовірність Кривавого Місяця спрацьовувала тільки один раз за ніч
    public void tick() {
        if (!this.level.getGameRules().getRule(ModGameRules.BLOOD_MOON_CYCLE).get()) return;
        if (!this.isOverworld) return;

        if (this.level.isNight())  {
            if (this.canSet) {
                if (randomSource.nextFloat() < 0.5F) {
                    this.setBloodMoon(true);
                }
                this.canSet = false;
            }
        } else {
            if (!this.canSet) this.canSet = true;
            if (this.enabled) this.setBloodMoon(false);
        }

        this.oBloodMoonLevel = this.bloodMoonLevel;
        if (this.enabled) {
            this.bloodMoonLevel += 0.01F;
        } else {
            this.bloodMoonLevel -= 0.01F;
        }

        this.bloodMoonLevel = Mth.clamp(this.bloodMoonLevel, 0.0F, 1.0F);
        if (this.oBloodMoonLevel != this.bloodMoonLevel) {
            ModNetwork.sendModClientboundGameEventPacket(SWClientboundGameEventPacket.BLOOD_MOON_LEVEL_CHANGE, this.bloodMoonLevel, this.level.dimension());
        }
    }

    public void setBloodMoon(boolean enabled) {
        Component msg = enabled ? Component.translatable("event.softwind.blood_moon_rise").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)) : Component.translatable("event.softwind.blood_moon_end");
        for (ServerPlayer player : level.players()) {
            player.displayClientMessage(msg, true);
        }

        this.enabled = enabled;
        this.setDirty();

//        if (this.enabled) {
//            ModNetwork.sendModClientboundGameEventPacket(SWClientboundGameEventPacket.START_BLOOD_MOON, 0.0F, this.level.dimension());
//        } else {
//            ModNetwork.sendModClientboundGameEventPacket(SWClientboundGameEventPacket.STOP_BLOOD_MOON, 0.0F, this.level.dimension());
//        }
    }

    public boolean isBloodMoon() {
        return this.enabled;
    }

    // Надсилання пакетів до клієнта під час респавну
    public void sendLevelInfo(ServerPlayer serverPlayer) {
//        ModNetwork.sendModClientboundGameEventPacket(SWClientboundGameEventPacket.START_BLOOD_MOON, 0.0F, serverPlayer);
        ModNetwork.sendModClientboundGameEventPacket(SWClientboundGameEventPacket.BLOOD_MOON_LEVEL_CHANGE, this.bloodMoonLevel, serverPlayer);
    }

    public static BloodMoonData load(ServerLevel serverLevel, CompoundTag compoundTag) {
        BloodMoonData bloodMoonData = new BloodMoonData(serverLevel);
        if (compoundTag.contains("blood_moon")) {
            bloodMoonData.enabled = compoundTag.getBoolean("blood_moon");
            bloodMoonData.bloodMoonLevel = bloodMoonData.enabled ? 1.0F : 0.0F;
        }
        return bloodMoonData;
    }

    @Override
    public @NotNull CompoundTag save(CompoundTag compoundTag) {
        compoundTag.putBoolean("blood_moon", this.enabled);
        return compoundTag;
    }

    public static String getFileId(Holder<DimensionType> dimensionTypeHolder) {
        return "blood_moon";
    }
}
