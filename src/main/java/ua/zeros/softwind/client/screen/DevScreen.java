package ua.zeros.softwind.client.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.GameRules;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.client.screen.widget.*;
import ua.zeros.softwind.mixin.LightTextureAccessor;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.devmenu.WeatherSetPacket;


@SuppressWarnings("unused")
public class DevScreen extends Screen {

    public static boolean DISABLE_TICK = false;
    public static boolean TIME_CYCLE = false;
    public static boolean WEATHER_CYCLE = false;

    private static final int panelWidth = 240;
    private static final int columFirst = panelWidth / 10;
    private static final int buttonSpacing = columFirst / 4;
    private static final int buttonWidth = (panelWidth - columFirst * 2 - buttonSpacing / 2) / 2;
    private static final int sliderWidth = buttonSpacing + buttonWidth * 2;

    private double listScrollAmount = 0.0D;
    private ListWidget listWidget;
    private Button weatherLockButton;

    private final ResourceLocation lightTextureId;

    public DevScreen() {
        super(Component.literal("Dev screen")); this.initTimeCycleRule();

        LightTexture lightTexture = Minecraft.getInstance().gameRenderer.lightTexture();
        this.lightTextureId = lightTexture instanceof LightTextureAccessor accessor ? Minecraft.getInstance().getTextureManager().register("lightmap_debug", accessor.getLightTexture()) : null;

        // зберігає текстуру освітлення до png зображення
//        if (lightTexture instanceof LightTextureAccessor accessor) {
//            try {
//                accessor.getLightTexture().getPixels().writeToFile(Path.of("lightTexture.png"));
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        }

    }

    @Override
    public boolean isPauseScreen() {
        return false; // Дозволяє грі працювати у фоні, поки меню відкрите
    }

    @Override
    protected void init() {

        ListWidget list = new ListWidget(Minecraft.getInstance(), this.width * 2 - (panelWidth - 15), 0, 0, this.height, 25);
        this.listWidget = list;

        ///  DAY TIME  ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ListWidget.WidgetEntry dayTime = new ListWidget.WidgetEntry(25);
        dayTime.addWidget(imageButton("textures/gui/button/day.png", (btn) -> ModNetwork.sendTimeSetPacket(1000)));
        dayTime.addWidget(imageButton("textures/gui/button/noon.png", (btn) -> ModNetwork.sendTimeSetPacket(6000)));
        dayTime.addWidget(imageButton("textures/gui/button/night.png", (btn) -> ModNetwork.sendTimeSetPacket(13000)));
        dayTime.addWidget(imageButton("textures/gui/button/midnight.png", (btn) -> ModNetwork.sendTimeSetPacket(18000)));
        dayTime.addWidget(new TextWidget(0, 0, 20, 20, Component.literal(""), 0, 0, 0.0F));
        dayTime.addWidget(imageButton("textures/gui/button/clear.png", (btn) -> ModNetwork.sendWeatherSetPacket(WeatherSetPacket.Weather.CLEAR)));
        dayTime.addWidget(imageButton("textures/gui/button/rain.png",   (btn) -> ModNetwork.sendWeatherSetPacket(WeatherSetPacket.Weather.RAIN)));
        dayTime.addWidget(imageButton("textures/gui/button/thunder.png", (btn) -> ModNetwork.sendWeatherSetPacket(WeatherSetPacket.Weather.THUNDER)));

        ListWidget.WidgetEntry gameruleDayAndWeather = new ListWidget.WidgetEntry(buttonWidth + 5);
        gameruleDayAndWeather.addWidget(smartButtonSmall(Component.literal("Час: "), () -> TIME_CYCLE, (button) -> { TIME_CYCLE = !TIME_CYCLE; ModNetwork.sendTimeLockPacket(); }));
        this.weatherLockButton = smartButtonSmall(Component.literal("Погода: "), () -> WEATHER_CYCLE, (button) -> {  WEATHER_CYCLE = !WEATHER_CYCLE; ModNetwork.sendWeatherLockPacket(); });
        gameruleDayAndWeather.addWidget(weatherLockButton);

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        ListWidget.WidgetEntry debug = new ListWidget.WidgetEntry(buttonWidth + 5);
        debug.addWidget(smartButtonSmall(Component.literal("debug mode: "), Config.DEBUG_MODE::get, this::onDebugMode));
        debug.addWidget(smartButtonSmall(Component.literal("Заморозити мобів: "), () -> DISABLE_TICK, (button) -> {
            DISABLE_TICK = !DISABLE_TICK;
            ModNetwork.sendLivingEntityTickFreezePacket(DISABLE_TICK);
        }));

        list.addWidgetEntry(new TextWidget(0, 0, 0, 0, Component.literal("SoftWind pro max limited Edition MENU \n                            Version: " + SoftWind.MOD_VERSION), 50, 5, 0.7F));
        list.addWidgetEntry(dayTime);
        list.addWidgetEntry(gameruleDayAndWeather);
        list.addWidgetEntry(debug);

        list.addWidgetEntry(slider(Component.literal("Fog start: "), Config.FOG_START, 1, (slider) -> Config.FOG_START.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("Fog end: "), Config.FOG_END, 1, (slider) -> Config.FOG_END.set(slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("INT_1 "), Config.INT_1, 1, (slider) -> Config.INT_1.set(slider.getValueInt())));
        list.addWidgetEntry(slider(Component.literal("INT_2 "), Config.INT_2, 1, (slider) -> Config.INT_2.set(slider.getValueInt())));
        list.addWidgetEntry(slider(Component.literal("INT_3 "), Config.INT_3, 1, (slider) -> Config.INT_3.set(slider.getValueInt())));

//        list.addWidgetEntry(slider(Component.literal("LENS_DISTANCE: "), Config.LENS_DISTANCE, 0.1, (slider) -> Config.LENS_DISTANCE.set(slider.getValue())));

        ListWidget.WidgetEntry bool = new ListWidget.WidgetEntry((sliderWidth - 15) / 3 + 7);
        bool.addWidget(smartButtonBool(Component.literal("B_1 "), Config.BOOL_1::get, (btn) -> Config.BOOL_1.set(!Config.BOOL_1.get())));
        bool.addWidget(smartButtonBool(Component.literal("B_2 "), Config.BOOL_2::get, (btn) -> Config.BOOL_2.set(!Config.BOOL_2.get())));
        bool.addWidget(smartButtonBool(Component.literal("B_3 "), Config.BOOL_3::get, (btn) -> Config.BOOL_3.set(!Config.BOOL_3.get())));
        list.addWidgetEntry(bool);

        list.addWidgetEntry(slider(Component.literal("Camera offset X: "), Config.THIRD_CAMERA_OFFSET_X, 0.01, (slider) -> Config.THIRD_CAMERA_OFFSET_X.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("Camera offset Y: "), Config.THIRD_CAMERA_OFFSET_Y, 0.01, (slider) -> Config.THIRD_CAMERA_OFFSET_Y.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("Camera offset Z: "), Config.THIRD_CAMERA_OFFSET_Z, 0.01, (slider) -> Config.THIRD_CAMERA_OFFSET_Z.set(slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("DOUBLE_1 "), Config.DOUBLE_1, 0.01, (slider) -> Config.DOUBLE_1.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("DOUBLE_2 "), Config.DOUBLE_2, 0.01, (slider) -> Config.DOUBLE_2.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("DOUBLE_3 "), Config.DOUBLE_3, 0.01, (slider) -> Config.DOUBLE_3.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("DOUBLE_4 "), Config.DOUBLE_4, 0.01, (slider) -> Config.DOUBLE_4.set(slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("MINI_DOUBLE "), Config.MINI_DOUBLE, 0.001, (slider) -> Config.MINI_DOUBLE.set(slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("FLOAT_1 "), Config.FLOAT_1, 0.01, (slider) -> Config.FLOAT_1.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("FLOAT_2 "), Config.FLOAT_2, 0.01, (slider) -> Config.FLOAT_2.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("FLOAT_3 "), Config.FLOAT_3, 0.01, (slider) -> Config.FLOAT_3.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("FLOAT_4 "), Config.FLOAT_4, 0.01, (slider) -> Config.FLOAT_4.set(slider.getValue())));

        ListWidget.WidgetEntry sky = new ListWidget.WidgetEntry((sliderWidth - 15) / 3 + 7);
        sky.addWidget(sliderColor(Component.literal("R: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF0000))), Config.COLOR_1.getR(), 0.01, (slider) -> Config.COLOR_1.setR(slider.getValue())));
        sky.addWidget(sliderColor(Component.literal("G: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x00FF00))), Config.COLOR_1.getG(), 0.01, (slider) -> Config.COLOR_1.setG(slider.getValue())));
        sky.addWidget(sliderColor(Component.literal("B: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x0000FF))), Config.COLOR_1.getB(), 0.01, (slider) -> Config.COLOR_1.setB(slider.getValue())));
        list.addWidgetEntry(sky);

        list.setScrollAmount(this.listScrollAmount);
        this.addRenderableWidget(list);
    }

    ///  Presets  //////////////////////////////////////////////////////////////////////////////////////////////////////
    public static ImageButton imageButton(String imagePath, ImageButton.OnPress onPress) {
        return new SimpleImageButton(0, 0, 20, 20, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, imagePath), onPress);
    }

    public static SmartButton smartButton(Component component, SmartButton.OnCondition onCondition, Button.OnPress onPress) {
        return new SmartButton(0, 0, sliderWidth, 20, component, onCondition, onPress);
    }

    public static SmartButton smartButtonSmall(Component component, SmartButton.OnCondition onCondition, Button.OnPress onPress) {
        return new SmartButton(0, 0, buttonWidth, 20, component, onCondition, onPress);
    }

    public static SmartButton smartButtonBool(Component component, SmartButton.OnCondition onCondition, Button.OnPress onPress) {
        return new SmartButton(0, 0, (sliderWidth - 5) / 3, 20, component, onCondition, onPress);
    }

    public static Slider slider(Component prefix, Config.DoubleValue value, double stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, Component.empty(), value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }

    public static Slider slider(Component prefix, Config.IntValue value, int stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, Component.empty(), value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }

    public static Slider sliderColor(Component prefix, double value, double stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, (sliderWidth - 5) / 3, 20, prefix, Component.empty(), 0, 1, value, stepSize, 0, true, onPress);
    }

    public static Slider slider(Component prefix, Component suffix, Config.IntValue value, int stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, suffix, value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    protected void rebuildWidgets() {
        this.listScrollAmount = this.listWidget.getScrollAmount();
        super.rebuildWidgets();
    }

    @Override
    public void removed() {
        Config.save();
    }

    @Override
    public void render(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {

        // малюємо текстуру освітлення в лівому верхньому кутку
        if (this.lightTextureId != null) {
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
            RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
            RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);

            //graphics.blit(lightTextureId, 10, 10, 0, 0, 100, 100, 100, 100);
            graphics.blitInscribed(lightTextureId, 10, 10, 100, 100, 100, 100);
        }


        graphics.fillGradient(this.width - panelWidth, 0, this.width, this.height, -1072689136, -804253680);
        super.render(graphics, mouseX, mouseY, partialTicks);
    }

    private void onDebugMode(Button button) {
        Config.DEBUG_MODE.set(!Config.DEBUG_MODE.get());

        Minecraft.getInstance().execute(() -> {
            Minecraft client = Minecraft.getInstance();
            if (client.level != null) {
                client.levelRenderer.allChanged();
            }
        });
    }

    public void updateWeatherLockButton(boolean state) {
        WEATHER_CYCLE = state;
        this.weatherLockButton.setMessage(Component.literal("Погода: " + (WEATHER_CYCLE ? "on" : "off")));
    }

    private void initTimeCycleRule() {
        ClientLevel clientLevel = Minecraft.getInstance().level;
        if (clientLevel == null) return;
        TIME_CYCLE = clientLevel.getGameRules().getRule(GameRules.RULE_DAYLIGHT).get();
        ModNetwork.sendGetWeatherCycleStatePacket();
    }
}
