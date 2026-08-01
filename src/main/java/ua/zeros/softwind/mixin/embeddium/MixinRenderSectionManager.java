package ua.zeros.softwind.mixin.embeddium;

import me.jellysquid.mods.sodium.client.render.chunk.RenderSectionManager;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.List;

/// Вимикає відображення інформації якщо гравець не у креативі
@Mixin(value = RenderSectionManager.class, remap = false)
public class MixinRenderSectionManager {
    @Inject(method = "getDebugStrings", at = @At("HEAD"), cancellable = true)
    public void getDebugStrings(CallbackInfoReturnable<Collection<String>> cir) {
        Player player = Minecraft.getInstance().player;
        if (player != null && !player.getAbilities().instabuild) {
            cir.setReturnValue(List.of());
        }
    }
}
