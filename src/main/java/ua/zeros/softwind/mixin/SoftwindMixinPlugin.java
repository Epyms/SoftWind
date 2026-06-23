package ua.zeros.softwind.mixin;

import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class SoftwindMixinPlugin implements IMixinConfigPlugin {

    private boolean isEmbeddiumLoaded;

    @Override
    public void onLoad(String mixinPackage) {
        // Перевіряємо, чи є Embeddium у списку завантажених модів
        // ID моду embeddium зазвичай "embeddium"
        this.isEmbeddiumLoaded = LoadingModList.get().getModFileById("embeddium") != null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        // перевірка, чи mixin знаходиться в пакеті embeddium
        if (mixinClassName.contains("embeddium")) {
            return this.isEmbeddiumLoaded;
        }
        return true; // Всі інші mixin
    }

    // Решту методів інтерфейсу залишаємо пустими або повертаємо значення за замовчуванням:
    @Override public String getRefMapperConfig() { return null; }
    @Override public List<String> getMixins() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
