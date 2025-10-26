package ua.zeros.softwind.server.data;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.server.ModGameRules;

// Дані Кривавого Місяця для кожного виміру (оновлюється тільки в Overworld)
// автоматично зберігаються в даних світу
@SuppressWarnings("unused")
public class BloodMoonData extends SavedData {
    private final RandomSource randomSource;
    private final ServerLevel level;
    private boolean enabled;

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
        if (!this.level.getGameRules().getRule(ModGameRules.BLOOD_MOON).get()) return;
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

//        System.out.println("DayTime: " + this.level.getDayTime() + " isBloodMoon: " + this.isBloodMoon());
    }

    public void setBloodMoon(boolean enabled) {
        // TODO відправити додатково пакет синхронізації на клієнти, плюс відправляти пакет при завантаженні світу
        Component msg = enabled ? Component.literal("Кривавий Місяць з'являється на горизонті!").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)) : Component.literal("Кривавий Місяць розчинився у світлі сонця!");
        for (ServerPlayer player : level.players()) {
            player.displayClientMessage(msg, true);
        }

        this.enabled = enabled;
        this.setDirty();
    }

    public boolean isBloodMoon() {
        return this.enabled;
    }

    public static BloodMoonData load(ServerLevel serverLevel, CompoundTag compoundTag) {
        BloodMoonData bloodMoonData = new BloodMoonData(serverLevel);
        if (compoundTag.contains("blood_moon")) {
            bloodMoonData.enabled = compoundTag.getBoolean("blood_moon");
        }
        return bloodMoonData;
    }

    @Override
    public @NotNull CompoundTag save(CompoundTag compoundTag) {
        compoundTag.putBoolean("blood_moon", this.enabled);
        return compoundTag;
    }

    public static String getFileId(Holder<DimensionType> dimensionTypeHolder) {
//        return dimensionTypeHolder.is(BuiltinDimensionTypes.END) ? "raids_end" : "raids";
        return "blood_moon";
    }
}
