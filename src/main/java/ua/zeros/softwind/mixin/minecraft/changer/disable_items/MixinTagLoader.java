package ua.zeros.softwind.mixin.minecraft.changer.disable_items;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.tags.TagLoader;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.changer.DisableItem;

import java.io.Reader;

// Видаляє id видалених предметів з тегів Minecraft, теги Forge залишаються не змінними
@Mixin(TagLoader.class)
public class MixinTagLoader {
    @Shadow @Final private String directory;

    @Redirect(method = "load", at = @At(value = "INVOKE", target = "Lcom/google/gson/JsonParser;parseReader(Ljava/io/Reader;)Lcom/google/gson/JsonElement;"))
    public JsonElement modifyLoad(Reader jsonReader) {
        return DisableItem.isItemTagDirectory(this.directory) ? this.softwind$deleteElements(JsonParser.parseReader(jsonReader)) : JsonParser.parseReader(jsonReader);
    }

    @Unique
    private JsonElement softwind$deleteElements(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject jsonObject) {
            JsonElement element = jsonObject.get("values");
            if (element != null) {
                JsonArray array = element.getAsJsonArray();
                for (int i = array.size() - 1; i > 0; i--) {
                    if (DisableItem.getInstance().isDisabled(array.get(i).getAsString())) {
                        array.remove(i);
                    }
                }
            }
        }
        return jsonElement;
    }
}
