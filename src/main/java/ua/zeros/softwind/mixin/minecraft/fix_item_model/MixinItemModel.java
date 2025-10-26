package ua.zeros.softwind.mixin.minecraft.fix_item_model;

import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.utils.FixItemModel;

import java.util.List;

@Mixin(ItemModelGenerator.class)
public abstract class MixinItemModel {
    @Inject(method = "createSideElements", at = @At("HEAD"), cancellable = true)
    public void increaseSide(SpriteContents spriteContents, String name, int p_111664_, CallbackInfoReturnable<List<BlockElement>> cir) {
        cir.setReturnValue(FixItemModel.createSideElements(spriteContents, name, p_111664_));
    }
}
