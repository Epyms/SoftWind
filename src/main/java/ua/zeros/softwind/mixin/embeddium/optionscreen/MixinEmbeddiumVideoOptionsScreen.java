package ua.zeros.softwind.mixin.embeddium.optionscreen;

import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import net.minecraft.client.gui.screens.Screen;
import org.embeddedt.embeddium.gui.EmbeddiumVideoOptionsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// Вимикає firstInit для того, щоб не було фокусування на полі пошуку, через що туди водилася літера P при ініціації
@Mixin(value = EmbeddiumVideoOptionsScreen.class, remap = false)
public class MixinEmbeddiumVideoOptionsScreen {

    @Shadow private boolean firstInit;

    @Inject(method = "<init>", at = @At("TAIL"))
    public void EmbeddiumVideoOptionsScreen(Screen prev, List<OptionPage> pages, CallbackInfo ci) {
        this.firstInit = false;
    }
}
