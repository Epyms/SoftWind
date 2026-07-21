package ua.zeros.softwind.mixin;

import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class SoftwindPlugin implements IMixinConfigPlugin {
    public static int MODIFIED_SCREENS_TEXT_HEIGHT_OFFSET = 30;

    public static boolean IS_EMBEDDIUM_LOADED;
    public static boolean IS_AETHER_LOADED;

    @Override
    public void onLoad(String mixinPackage) {
        // Перевіряємо, чи є Embeddium у списку завантажених модів
        // ID моду embeddium зазвичай "embeddium"
        IS_EMBEDDIUM_LOADED = LoadingModList.get().getModFileById("embeddium") != null;
        IS_AETHER_LOADED = LoadingModList.get().getModFileById("aether") != null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        // перевірка, чи mixin знаходиться в пакеті embeddium
        if (mixinClassName.contains("embeddium")) return IS_EMBEDDIUM_LOADED;
        if (mixinClassName.contains("aether")) return IS_AETHER_LOADED;
        return true; // Всі інші mixin
    }

    // Решту методів інтерфейсу залишаємо пустими або повертаємо значення за замовчуванням:
    @Override public String getRefMapperConfig() { return null; }
    @Override public List<String> getMixins() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
