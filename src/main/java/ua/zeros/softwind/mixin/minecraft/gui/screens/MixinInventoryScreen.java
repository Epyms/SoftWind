package ua.zeros.softwind.mixin.minecraft.gui.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.screen.ExperienceComponent;

@Mixin(InventoryScreen.class)
public abstract class MixinInventoryScreen extends EffectRenderingInventoryScreen<InventoryMenu> {

    @Shadow private float xMouse;
    @Shadow private float yMouse;

    @Unique
    private final ExperienceComponent sw$experienceComponent = new ExperienceComponent();

    public MixinInventoryScreen(InventoryMenu inventoryMenu, Inventory inventory, Component component) {
        super(inventoryMenu, inventory, component);
        this.titleLabelY += 1;
    }

    @Redirect(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/InventoryScreen;addRenderableWidget(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;"))
    protected GuiEventListener initCancelRecipeBook(InventoryScreen instance, GuiEventListener guiEventListener) {
        return null;
    }

    @SuppressWarnings("DataFlowIssue")
    @Inject(method = "init", at = @At(value = "RETURN"))
    protected void init(CallbackInfo ci) {
        this.sw$experienceComponent.init(this.leftPos + 169, this.topPos + 72, this.minecraft);
    }


    @Inject(method = "render", at = @At(value = "HEAD"), cancellable = true)
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float deltaTime, CallbackInfo ci) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, deltaTime);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        this.xMouse = (float) mouseX;
        this.yMouse = (float) mouseY;

        this.sw$experienceComponent.render(guiGraphics, mouseX, mouseY, deltaTime);
        ci.cancel();
    }
}
