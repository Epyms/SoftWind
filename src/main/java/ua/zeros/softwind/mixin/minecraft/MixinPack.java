package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.LockablePack;

/// Можливість блокувати ресурс пак від переміщення з правої колонки у ліву
@Mixin(Pack.class)
public class MixinPack implements LockablePack {
    @Unique private boolean sw$locked = false;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(String id, boolean required, Pack.ResourcesSupplier resources, Component title, Pack.Info info, PackCompatibility compatibility, Pack.Position defaultPosition, boolean fixedPosition, PackSource packSource, CallbackInfo ci) {
        this.sw$locked = required;
    }

    @Inject(method = "isRequired", at = @At("HEAD"), cancellable = true)
    public void isRequired(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(this.sw$locked);
    }

    @Override
    public void sw$lock(boolean flag) {
        this.sw$locked = flag;
    }
}
