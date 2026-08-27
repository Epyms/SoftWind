package ua.zeros.softwind.client.screen;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.PresetEditor;
import net.minecraft.client.gui.screens.worldselection.SwitchGrid;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;
import ua.zeros.softwind.server.ServerUtils;

import java.util.List;

@SuppressWarnings("CodeBlock2Expr")
public class CustomWorldTab extends GridLayoutTab {
    private static final Component TITLE = Component.translatable("createWorld.tab.world.title");
    private static final Component AMPLIFIED_HELP_TEXT = Component.translatable("generator.minecraft.amplified.info");
    private static final Component GENERATE_STRUCTURES = Component.translatable("selectWorld.mapFeatures");
    private static final Component GENERATE_STRUCTURES_INFO = Component.translatable("selectWorld.mapFeatures.info");
    private static final Component BONUS_CHEST = Component.translatable("selectWorld.bonusItems");
    private static final Component SEED_LABEL = Component.translatable("selectWorld.enterSeed");

    private static final Component FARLANDS_LABEL = Component.translatable("screen.softwind.farlands_stard_distance");
    private static final Component HEROBRINE = Component.translatable("screen.softwind.herobrine");

    static final Component SEED_EMPTY_HINT = Component.translatable("selectWorld.seedInfo").withStyle(ChatFormatting.DARK_GRAY);
    private final EditBox seedEdit;
    private final Button customizeTypeButton;

    final WorldCreationUiState uiState;
    final CreateWorldScreen createWorldScreen;
    final Minecraft minecraft;

    public CustomWorldTab(CreateWorldScreen createWorldScreen, WorldCreationUiState uiState, Minecraft minecraft) {
        super(TITLE);
        this.uiState = uiState;
        this.minecraft = minecraft;
        this.createWorldScreen = createWorldScreen;

        GridLayout.RowHelper mainLayout = this.layout.columnSpacing(10).rowSpacing(8).createRowHelper(2);
        CycleButton<WorldCreationUiState.WorldTypeEntry> cyclebutton = mainLayout.addChild(CycleButton.builder(WorldCreationUiState.WorldTypeEntry::describePreset).withValues(this.createWorldTypeValueSupplier()).withCustomNarration(CustomWorldTab::createTypeButtonNarration).create(0, 0, 150, 20, Component.translatable("selectWorld.mapType"), (cycleButton, worldTypeEntry) -> {
            this.uiState.setWorldType(worldTypeEntry);
        }));
        cyclebutton.setValue(uiState.getWorldType());
        this.uiState.addListener((p_280909_) -> {
            WorldCreationUiState.WorldTypeEntry worldcreationuistate$worldtypeentry = p_280909_.getWorldType();
            cyclebutton.setValue(worldcreationuistate$worldtypeentry);
            if (worldcreationuistate$worldtypeentry.isAmplified()) {
                cyclebutton.setTooltip(Tooltip.create(AMPLIFIED_HELP_TEXT));
            } else {
                cyclebutton.setTooltip(null);
            }

            cyclebutton.active = this.uiState.getWorldType().preset() != null;
        });
        this.customizeTypeButton = mainLayout.addChild(Button.builder(Component.translatable("selectWorld.customizeType"), (p_268355_) -> {
            this.openPresetEditor();
        }).build());
        this.uiState.addListener((p_280910_) -> {
            this.customizeTypeButton.active = !p_280910_.isDebug() && p_280910_.getPresetEditor() != null;
        });
        GridLayout.RowHelper seedLayout = (new GridLayout()).rowSpacing(4).createRowHelper(1);
        seedLayout.addChild((new StringWidget(SEED_LABEL, minecraft.font)).alignLeft());
        this.seedEdit = seedLayout.addChild(new EditBox(minecraft.font, 0, 0, 308, 20, Component.translatable("selectWorld.enterSeed")) {
            protected @NotNull MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(CustomWorldTab.SEED_EMPTY_HINT);
            }
        }, mainLayout.newCellSettings().padding(1));
        this.seedEdit.setHint(SEED_EMPTY_HINT);
        this.seedEdit.setValue(this.uiState.getSeed());
        this.seedEdit.setResponder((p_268342_) -> {
            this.uiState.setSeed(this.seedEdit.getValue());
        });

        GridLayout.RowHelper farlandsLayout = (new GridLayout()).rowSpacing(4).createRowHelper(1);
        farlandsLayout.addChild((new StringWidget(FARLANDS_LABEL, minecraft.font)).alignLeft());
        EditBox farlandsEdit = farlandsLayout.addChild(new EditBox(minecraft.font, 0, 0, 308, 20, Component.translatable("selectWorld.enterSeed")) {
            protected @NotNull MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(CustomWorldTab.SEED_EMPTY_HINT);
            }
        }, mainLayout.newCellSettings().padding(1));
        farlandsEdit.setHint(SEED_EMPTY_HINT);
        farlandsEdit.setFilter(text -> {
            if (text.isEmpty()) return true;
            try {
                return Math.abs(Integer.parseInt(text)) <= Math.max(0, ServerUtils.FARLANDS_START);
            } catch (NumberFormatException e) {
                return false;
            }
        });
        farlandsEdit.setValue("" + ServerUtils.FARLANDS_START);
        farlandsEdit.setResponder((text) -> {
            int value = 0;
            if (!text.isEmpty()) {
                try { value = Integer.parseInt(text);
                } catch (NumberFormatException ignored) {}
            }
            ((CustomPrimaryLevelData)createWorldScreen).sw$setFarlandsStart(value);
        });


        mainLayout.addChild(seedLayout.getGrid(), 2);
        mainLayout.addChild(farlandsLayout.getGrid(), 2);
        SwitchGrid.Builder switchgrid$builder = SwitchGrid.builder(310).withPaddingLeft(1);
        switchgrid$builder.addSwitch(GENERATE_STRUCTURES, this.uiState::isGenerateStructures, this.uiState::setGenerateStructures).withIsActiveCondition(() -> {
            return !this.uiState.isDebug();
        }).withInfo(GENERATE_STRUCTURES_INFO);
        switchgrid$builder.addSwitch(BONUS_CHEST, this.uiState::isBonusChest, this.uiState::setBonusChest).withIsActiveCondition(() -> {
            return !this.uiState.isHardcore() && !this.uiState.isDebug();
        });

        switchgrid$builder.addSwitch(HEROBRINE, () -> true, (a) -> {}).withIsActiveCondition(() -> false);

        SwitchGrid switchgrid = switchgrid$builder.build((p_267961_) -> {
            mainLayout.addChild(p_267961_, 2);
        });
        this.uiState.addListener((p_268209_) -> {
            switchgrid.refreshStates();
        });
    }

    private void openPresetEditor() {
        PresetEditor preseteditor = uiState.getPresetEditor();
        if (preseteditor != null) {
            this.minecraft.setScreen(preseteditor.createEditScreen(this.createWorldScreen, this.uiState.getSettings()));
        }

    }

    private CycleButton.ValueListSupplier<WorldCreationUiState.WorldTypeEntry> createWorldTypeValueSupplier() {
        return new CycleButton.ValueListSupplier<>() {
            public @NotNull List<WorldCreationUiState.WorldTypeEntry> getSelectedList() {
                return CycleButton.DEFAULT_ALT_LIST_SELECTOR.getAsBoolean() ? uiState.getAltPresetList() : uiState.getNormalPresetList();
            }

            public @NotNull List<WorldCreationUiState.WorldTypeEntry> getDefaultList() {
                return uiState.getNormalPresetList();
            }
        };
    }

    private static MutableComponent createTypeButtonNarration(CycleButton<WorldCreationUiState.WorldTypeEntry> p_268292_) {
        return p_268292_.getValue().isAmplified() ? CommonComponents.joinForNarration(p_268292_.createDefaultNarrationMessage(), AMPLIFIED_HELP_TEXT) : p_268292_.createDefaultNarrationMessage();
    }

    public void tick() {
        this.seedEdit.tick();
    }
}