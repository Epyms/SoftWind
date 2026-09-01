package ua.zeros.softwind.mixin.minecraft.gui.screens;

import com.mojang.serialization.Lifecycle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationContext;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.server.RegistryLayer;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraft.world.level.storage.WorldData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.screen.CustomWorldTab;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;
import ua.zeros.softwind.server.ServerUtils;

import java.util.Optional;

@SuppressWarnings("deprecation")
@Mixin(CreateWorldScreen.class)
public abstract class MixinCreateWorldScreen extends Screen implements CustomPrimaryLevelData  {
    protected MixinCreateWorldScreen(Component name) { super(name); }

    @Shadow @Final private TabManager tabManager;
    @Shadow @Final WorldCreationUiState uiState;
    @Shadow
    private static void queueLoadScreen(Minecraft p_232900_, Component p_232901_) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }
    @Shadow protected abstract void removeTempDataPackDir();
    @Shadow protected abstract Optional<LevelStorageSource.LevelStorageAccess> createNewWorldDirectory();
    @Shadow protected abstract LevelSettings createLevelSettings(boolean p_205448_);
    @Shadow @Final private static Component PREPARING_WORLD_DATA;

    @Unique
    private int sw$farlandsStart = ServerUtils.FARLANDS_START;

    // підміняє вкладку на мою кастомну
    @Redirect(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/tabs/TabNavigationBar$Builder;addTabs([Lnet/minecraft/client/gui/components/tabs/Tab;)Lnet/minecraft/client/gui/components/tabs/TabNavigationBar$Builder;"))
    protected TabNavigationBar.Builder init(TabNavigationBar.Builder instance, Tab[] tabs) {
        return TabNavigationBar.builder(this.tabManager, this.width).addTabs(tabs[0], new CustomWorldTab((CreateWorldScreen) (Object) this, this.uiState, this.minecraft), tabs[2]);
    }

    @Inject(method = "createNewWorld", at = @At("HEAD"), cancellable = true)
    private void createNewWorld(PrimaryLevelData.SpecialWorldProperty worldProperty, LayeredRegistryAccess<RegistryLayer> registryAccess, Lifecycle lifecycle, CallbackInfo ci) {
        queueLoadScreen(this.minecraft, PREPARING_WORLD_DATA);
        Optional<LevelStorageSource.LevelStorageAccess> optional = this.createNewWorldDirectory();
        if (optional.isPresent()) {
            this.removeTempDataPackDir();
            boolean flag = worldProperty == PrimaryLevelData.SpecialWorldProperty.DEBUG;
            WorldCreationContext worldcreationcontext = this.uiState.getSettings();
            LevelSettings levelsettings = this.createLevelSettings(flag);
            WorldData worlddata = new PrimaryLevelData(levelsettings, worldcreationcontext.options(), worldProperty, lifecycle);
            ((CustomPrimaryLevelData)worlddata).sw$setFarlandsStart(this.sw$farlandsStart); // передача даних про далекі землі
            this.minecraft.createWorldOpenFlows().createLevelFromExistingSettings(optional.get(), worldcreationcontext.dataPackResources(), registryAccess, worlddata);
        }
        ci.cancel();
    }

    @Override
    public void sw$setFarlandsStart(int farlandsStart) {
        this.sw$farlandsStart = farlandsStart;
    }

    @Override
    public int sw$getFarlandsStart() {
        return this.sw$farlandsStart;
    }
}
