package ua.zeros.softwind.client.screen.sign;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import ua.zeros.softwind.SoftWind;

@SuppressWarnings("NullableProblems")
public class ModHangingSignEditScreen extends AbstractSignEditScreen {
    private static final Vector3f TEXT_SCALE = new Vector3f(1.0F, 1.0F, 1.0F);

    private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, this.woodType.name() + ".png").withPrefix("textures/gui/hanging_signs/");

    public ModHangingSignEditScreen(SignBlockEntity signBlockEntity, boolean p_277942_, boolean p_277778_) {
        super(signBlockEntity, p_277942_, p_277778_);
    }

//    HangingSignEditScreen

    protected void offsetSign(GuiGraphics p_282472_, BlockState p_282359_) {
        p_282472_.pose().translate((float)this.width / 2.0F, 125.0F, 50.0F);
    }

    protected void renderSignBackground(GuiGraphics guiGraphics, BlockState blockState) {
        guiGraphics.pose().translate(0.0F, -13.0F, 0.0F);
        guiGraphics.pose().scale(4.5F, 4.5F, 1.0F);
        guiGraphics.blit(this.texture, -8, -8, 0.0F, 0.0F, 16, 16, 16, 16);
    }

    protected Vector3f getSignTextScale() {
        return TEXT_SCALE;
    }
}
