package ua.zeros.softwind.mixin.minecraft.custom_level_data;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.Main;
import net.minecraft.server.WorldStem;
import net.minecraft.server.dedicated.DedicatedServerSettings;
import net.minecraft.world.level.storage.WorldData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.interfaces.minecraft.CustomDedicatedServerProperties;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;

/// Додано зчитування значення з початком Далеких Земель
@Mixin(Main.class)
public class MixinMain {
    @Redirect(method = "main", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/WorldStem;worldData()Lnet/minecraft/world/level/storage/WorldData;"))
    private static WorldData setupWorldData(WorldStem instance, @Local DedicatedServerSettings dedicatedserversettings) {
        int farlandsStart = ((CustomDedicatedServerProperties)dedicatedserversettings.getProperties()).sw$getFarlandsStart();
        ((CustomPrimaryLevelData)instance.worldData()).sw$setFarlandsStart(farlandsStart);
        return instance.worldData();
    }
}
