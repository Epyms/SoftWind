package ua.zeros.softwind.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.settings.KeyConflictContext;

public class SwKeyMapping {
    public static final KeyMapping OPEN_BACKPACK = new KeyMapping("key.softwind.open_backpack", InputConstants.KEY_B, "key.categories.softwind");
    public static final KeyMapping RENDER_DISTANCE = new KeyMapping("key.softwind.render_distance", InputConstants.KEY_C, "key.categories.softwind");
    public static final KeyMapping SHOW_ITEM_DESCRIPTION = new KeyMapping("key.softwind.show_item_description", InputConstants.KEY_LSHIFT, "key.categories.softwind");

    static {
        OPEN_BACKPACK.setKeyConflictContext(KeyConflictContext.IN_GAME);
        RENDER_DISTANCE.setKeyConflictContext(KeyConflictContext.IN_GAME);
        SHOW_ITEM_DESCRIPTION.setKeyConflictContext(KeyConflictContext.GUI);
    }

    public static boolean isKeyDown(int keyCode) {
        return InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), keyCode);
    }

    public static boolean isKeybindDown(KeyMapping keyMapping) {
        return isKeyDown(keyMapping.getKey().getValue());
    }
}
