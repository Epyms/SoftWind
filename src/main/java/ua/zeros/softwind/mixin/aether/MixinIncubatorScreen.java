package ua.zeros.softwind.mixin.aether;

import com.aetherteam.aether.client.gui.screen.inventory.AbstractRecipeBookScreen;
import com.aetherteam.aether.client.gui.screen.inventory.AccessoriesScreen;
import com.aetherteam.aether.client.gui.screen.inventory.IncubatorScreen;
import com.aetherteam.aether.client.gui.screen.inventory.recipebook.IncubatorRecipeBookComponent;
import com.aetherteam.aether.client.gui.screen.perks.MoaSkinsScreen;
import com.aetherteam.aether.inventory.menu.IncubatorMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Додає кнопку з вибором скінів Моа в екран інкубатора
@Mixin(IncubatorScreen.class)
public abstract class MixinIncubatorScreen extends AbstractRecipeBookScreen<IncubatorMenu, IncubatorRecipeBookComponent> {
    public MixinIncubatorScreen(IncubatorMenu menu, IncubatorRecipeBookComponent recipeBook, Inventory playerInventory, Component title) {
        super(menu, recipeBook, playerInventory, title);
    }

    @Inject(method = "init", at = @At("RETURN"))
    public void init(CallbackInfo ci) {
        int left = this.getGuiLeft();
        int top = this.getGuiTop();

        ImageButton skinsButton = new ImageButton(left - 25, top + 5, 20, 20, 0, 0, 20, AccessoriesScreen.SKINS_BUTTON, 20, 40, (pressed) -> Minecraft.getInstance().setScreen(new MoaSkinsScreen(this)), Component.translatable("gui.aether.accessories.skins_button"));
        skinsButton.setTooltip(Tooltip.create(Component.translatable("gui.aether.accessories.skins_button")));

        this.addRenderableWidget(skinsButton);
    }
}
