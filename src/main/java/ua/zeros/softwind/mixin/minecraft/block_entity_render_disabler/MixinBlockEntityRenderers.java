package ua.zeros.softwind.mixin.minecraft.block_entity_render_disabler;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.changer.DisableBlockEntityRender;

// Пропускає реєстрацію рендеру ентіті, потрібно для того, щоб блок брав модель з blockstate, а не пропускав через рендер ентіті
@Mixin(BlockEntityRenderers.class)
public class MixinBlockEntityRenderers {
    @Inject(method = "register", at = @At("HEAD"), cancellable = true)
    private static <T extends BlockEntity> void register(BlockEntityType<? extends T> blockEntityType, BlockEntityRendererProvider<T> blockEntityRendererProvider, CallbackInfo ci) {
        if (DisableBlockEntityRender.isDisabled(blockEntityType)) ci.cancel();
    }
}
