package ua.zeros.softwind.mixin.minecraft.custom_level_data;

import net.minecraft.server.dedicated.DedicatedServerProperties;
import net.minecraft.server.dedicated.Settings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.interfaces.minecraft.CustomDedicatedServerProperties;
import ua.zeros.softwind.server.ServerUtils;

import java.util.Properties;

/// Додано поле з початком Далеких Земель
@Mixin(DedicatedServerProperties.class)
public abstract class MixinDedicatedServerProperties extends Settings<DedicatedServerProperties> implements CustomDedicatedServerProperties {
    public MixinDedicatedServerProperties(Properties properties) { super(properties); }

    @Unique
    public final int sw$farlandsStart = this.get("farlands-start", ServerUtils.FARLANDS_START);

    @Override
    public int sw$getFarlandsStart() {
        return this.sw$farlandsStart;
    }
}
