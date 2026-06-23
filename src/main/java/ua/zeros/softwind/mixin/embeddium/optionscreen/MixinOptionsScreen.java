package ua.zeros.softwind.mixin.embeddium.optionscreen;

import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.OptionsScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Supplier;

// Вимикає меню відео налаштувань embeddium за замовчуванням на ванільне меню
@SuppressWarnings({"DataFlowIssue", "ParameterCanBeLocal"})
@Mixin(value = OptionsScreen.class)
public class MixinOptionsScreen extends Screen {

    @Shadow @Final private static Component VIDEO;
    @Shadow @Final private Options options;

    protected MixinOptionsScreen(Component component) {super(component);}

    @Inject(method = "openScreenButton", at = @At("HEAD"), cancellable = true)
    private void openScreenButton(Component component, Supplier<Screen> screenSupplier, CallbackInfoReturnable<Button> cir) {
        if (component.equals(VIDEO)) {
            screenSupplier = () -> new VideoSettingsScreen(this, this.options);

            Supplier<Screen> finalScreenSupplier = screenSupplier;
            cir.setReturnValue(
                    Button.builder(component, (p_280808_) -> this.minecraft.setScreen(finalScreenSupplier.get())).build()
            );
        }
    }
}
