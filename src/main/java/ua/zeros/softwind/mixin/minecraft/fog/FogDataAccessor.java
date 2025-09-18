package ua.zeros.softwind.mixin.minecraft.fog;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "net/minecraft/client/renderer/FogRenderer$FogData")
public interface FogDataAccessor {
    @Accessor("start") void setStart(float start);
    @Accessor("end") void setEnd(float end);
}
