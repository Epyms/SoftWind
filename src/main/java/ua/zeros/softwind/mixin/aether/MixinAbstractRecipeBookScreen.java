package ua.zeros.softwind.mixin.aether;

import com.aetherteam.aether.client.gui.screen.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.components.events.GuiEventListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// Скасовує додавання книги рецептів до рендера
@Mixin(AbstractRecipeBookScreen.class)
public abstract class MixinAbstractRecipeBookScreen  {
    @Redirect(method = "initScreen", at = @At(value = "INVOKE", target = "Lcom/aetherteam/aether/client/gui/screen/inventory/AbstractRecipeBookScreen;addRenderableWidget(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;"))
    protected GuiEventListener initScreen(AbstractRecipeBookScreen instance, GuiEventListener guiEventListener) {
        return null;
    }
}
