package ua.zeros.softwind.mixin.minecraft.gui;

import com.mojang.serialization.Lifecycle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldOpenFlows;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Прибирає попередження про експериментальні функції
@Mixin(WorldOpenFlows.class)
public class MixinWorldOpenFlows {
    @Inject(method = "confirmWorldCreation", at = @At("HEAD"), cancellable = true)
    private static void confirmWorldCreation(Minecraft minecraft, CreateWorldScreen createWorldScreen, Lifecycle lifecycle, Runnable runnable, boolean p_270709_, CallbackInfo ci) {
        runnable.run();
        ci.cancel();
    }
}
