package ua.zeros.softwind.item.capability;

import net.minecraft.resources.ResourceLocation;
import ua.zeros.softwind.registries.ProfessionVisualsType;

public class HatItemCapability {
    private ProfessionVisualsType visuals = ProfessionVisualsType.EMPTY.get();

    public ResourceLocation getTexture() {
        return visuals.texture;
    }

    public ProfessionVisualsType getVisualsType() {
        return visuals;
    }

    public void setVisualsType(ProfessionVisualsType visuals) {
        this.visuals = visuals;
    }
}
