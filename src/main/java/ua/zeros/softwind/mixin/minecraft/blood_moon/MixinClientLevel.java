package ua.zeros.softwind.mixin.minecraft.blood_moon;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.interfaces.SWClientLevel;

// Просто реалізація інтерфейсу для отримання рівня Кривавого Місяця
@Mixin(ClientLevel.class)
public class MixinClientLevel implements SWClientLevel {
    @Unique private float softwind$bloodMoonLevel = 0.0F;

    @Unique
    public float sw$getBloodMoonLevel() {
        return this.softwind$bloodMoonLevel;
    }

    @Unique
    public void sw$setBloodMoonLevel(float bloodMoonLevel) {
        this.softwind$bloodMoonLevel = Mth.clamp(bloodMoonLevel, 0.0F, 1.0F);
    }
}
