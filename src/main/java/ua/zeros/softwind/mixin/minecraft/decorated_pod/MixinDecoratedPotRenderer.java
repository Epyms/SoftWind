package ua.zeros.softwind.mixin.minecraft.decorated_pod;

import net.minecraft.client.renderer.blockentity.DecoratedPotRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.client.renderer.Sheets.DECORATED_POT_SHEET;

// Виправляє рендер звичайного горщика з цегли
// рендер зламано, через те, що змінюється об'єкт для предмета цегли (підміна для того, щоб цегла могла кидатися)
// тому рендер більше не може отримувати матеріал по вже не дійсному посиланню на об'єкт як ключ масиву матеріалів
@Mixin(DecoratedPotRenderer.class)
public class MixinDecoratedPotRenderer {

    @Inject(method = "getMaterial", at = @At("RETURN"), cancellable = true)
    private static void getMaterial(Item item, CallbackInfoReturnable<Material> cir) {
        Material mat = cir.getReturnValue();
        if (mat == null) {
            cir.setReturnValue(EMPTY_MATERIAL);
        }
    }

    // Новий стандартний матеріал, якщо немає візерунка
    @Unique
    private static final Material EMPTY_MATERIAL = new Material(DECORATED_POT_SHEET, ResourceLocation.withDefaultNamespace("entity/decorated_pot/decorated_pot_side"));
}
