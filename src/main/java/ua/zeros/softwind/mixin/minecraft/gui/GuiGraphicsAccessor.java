package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GuiGraphics.class)
public interface GuiGraphicsAccessor {
    @Invoker("innerBlit") void innerBlitAccessor(ResourceLocation resourceLocation, int x, int x2, int y, int y2, int z, float u1, float u2, float v1, float v2);
}
