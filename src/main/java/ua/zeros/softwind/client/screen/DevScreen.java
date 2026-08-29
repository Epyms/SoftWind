package ua.zeros.softwind.client.screen;

import com.mojang.blaze3d.platform.NativeImage;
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
import ua.zeros.softwind.Config;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.client.render.GuiNearestTexture;
import ua.zeros.softwind.client.render.ModOverlayRenderer;
import ua.zeros.softwind.client.screen.widget.*;
import ua.zeros.softwind.mixin.minecraft.lighting.LightTextureAccessor;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.network.packet.devmenu.WeatherSetPacket;

import java.io.IOException;
import java.nio.file.Path;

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
        super(Component.literal("Dev screen"));
        this.initTimeCycleRule();

        LightTexture lightTexture = Minecraft.getInstance().gameRenderer.lightTexture();
        this.lightTextureId = lightTexture instanceof LightTextureAccessor accessor ? Minecraft.getInstance().getTextureManager().register("lightmap_debug", accessor.getLightTexture()) : null;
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
//        list.addWidgetEntry(smartButton(Component.literal("Beta fog color: "), Config.BETA_FOG_COLOR::get, (btn) -> Config.BETA_FOG_COLOR.set(!Config.BETA_FOG_COLOR.get())));

        list.addWidgetEntry(smartButton(Component.literal("Blood Moon color debug: "), Config.BLOOD_MOON_COLOR_DEBUG::get, (button) -> { Config.BLOOD_MOON_COLOR_DEBUG.set(!Config.BLOOD_MOON_COLOR_DEBUG.get()); this.rebuildWidgets(); }));
        if (Config.BLOOD_MOON_COLOR_DEBUG.get()) {
            ListWidget.NamedWidgetEntry bloodMoonColor = new ListWidget.NamedWidgetEntry(sliderWidth, (sliderWidth - 15) / 3 + 7);
            bloodMoonColor.setTitle(Component.literal("Колір Кривавого Місяця"));
            bloodMoonColor.addWidget(sliderColor(Component.literal("R: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF0000))), Config.BLOOD_MOON_COLOR.getR(), 0.01, (slider) -> Config.BLOOD_MOON_COLOR.setR(slider.getValue())));
            bloodMoonColor.addWidget(sliderColor(Component.literal("G: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x00FF00))), Config.BLOOD_MOON_COLOR.getG(), 0.01, (slider) -> Config.BLOOD_MOON_COLOR.setG(slider.getValue())));
            bloodMoonColor.addWidget(sliderColor(Component.literal("B: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x0000FF))), Config.BLOOD_MOON_COLOR.getB(), 0.01, (slider) -> Config.BLOOD_MOON_COLOR.setB(slider.getValue())));
            list.addWidgetEntry(bloodMoonColor);

            ListWidget.NamedWidgetEntry bloodMoonSkyColor = new ListWidget.NamedWidgetEntry(sliderWidth, (sliderWidth - 15) / 3 + 7);
            bloodMoonSkyColor.setTitle(Component.literal("Колір неба Кривавого Місяця"));
            bloodMoonSkyColor.addWidget(sliderColor(Component.literal("R: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF0000))), Config.BLOOD_MOON_SKY_COLOR.getR(), 0.01, (slider) -> Config.BLOOD_MOON_SKY_COLOR.setR(slider.getValue())));
            bloodMoonSkyColor.addWidget(sliderColor(Component.literal("G: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x00FF00))), Config.BLOOD_MOON_SKY_COLOR.getG(), 0.01, (slider) -> Config.BLOOD_MOON_SKY_COLOR.setG(slider.getValue())));
            bloodMoonSkyColor.addWidget(sliderColor(Component.literal("B: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x0000FF))), Config.BLOOD_MOON_SKY_COLOR.getB(), 0.01, (slider) -> Config.BLOOD_MOON_SKY_COLOR.setB(slider.getValue())));
            list.addWidgetEntry(bloodMoonSkyColor);
        }

        list.addWidgetEntry(smartButton(Component.literal("Власний колір неба: "), Config.ENABLE_CUSTOM_SKY_COLOR::get, (button) -> { Config.ENABLE_CUSTOM_SKY_COLOR.set(!Config.ENABLE_CUSTOM_SKY_COLOR.get()); this.rebuildWidgets(); }));
        if (Config.ENABLE_CUSTOM_SKY_COLOR.get()) {
            ListWidget.WidgetEntry sky = new ListWidget.WidgetEntry((sliderWidth - 15) / 3 + 7);
            sky.addWidget(sliderColor(Component.literal("R: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF0000))), Config.SKY_COLOR.getR(), 0.01, (slider) -> Config.SKY_COLOR.setR(slider.getValue())));
            sky.addWidget(sliderColor(Component.literal("G: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x00FF00))), Config.SKY_COLOR.getG(), 0.01, (slider) -> Config.SKY_COLOR.setG(slider.getValue())));
            sky.addWidget(sliderColor(Component.literal("B: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x0000FF))), Config.SKY_COLOR.getB(), 0.01, (slider) -> Config.SKY_COLOR.setB(slider.getValue())));
            list.addWidgetEntry(sky);
        }

        list.addWidgetEntry(smartButton(Component.literal("Власний колір нічного неба: "), Config.ENABLE_CUSTOM_NIGHT_SKY_COLOR::get, (button) -> { Config.ENABLE_CUSTOM_NIGHT_SKY_COLOR.set(!Config.ENABLE_CUSTOM_NIGHT_SKY_COLOR.get()); this.rebuildWidgets(); }));
        if (Config.ENABLE_CUSTOM_NIGHT_SKY_COLOR.get()) {
            ListWidget.WidgetEntry sky = new ListWidget.WidgetEntry((sliderWidth - 15) / 3 + 7);
            sky.addWidget(sliderColor(Component.literal("R: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF0000))), Config.NIGHT_SKY_COLOR.getR(), 0.01, (slider) -> Config.NIGHT_SKY_COLOR.setR(slider.getValue())));
            sky.addWidget(sliderColor(Component.literal("G: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x00FF00))), Config.NIGHT_SKY_COLOR.getG(), 0.01, (slider) -> Config.NIGHT_SKY_COLOR.setG(slider.getValue())));
            sky.addWidget(sliderColor(Component.literal("B: ").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x0000FF))), Config.NIGHT_SKY_COLOR.getB(), 0.01, (slider) -> Config.NIGHT_SKY_COLOR.setB(slider.getValue())));
            list.addWidgetEntry(sky);
        }

        list.addWidgetEntry(smartButton(Component.literal("Нова текстура освітлення: "), Config.CUSTOM_LIGHT_TEXTURE::get, (button) -> Config.CUSTOM_LIGHT_TEXTURE.set(!Config.CUSTOM_LIGHT_TEXTURE.get())));

        ListWidget.NamedWidgetEntry lightTextureSettings = new ListWidget.NamedWidgetEntry(sliderWidth, (sliderWidth - 15) / 3 + 7);
        lightTextureSettings.setTitle(Component.literal("Текстура освітлення"));
        lightTextureSettings.addWidget(miniSliderColor(Component.literal("X: "), Config.LIGHT_MAP_DARK_X_SIZE, 1, (slider) -> Config.LIGHT_MAP_DARK_X_SIZE.set(slider.getValueInt())));
        lightTextureSettings.addWidget(miniSliderColor(Component.literal("Y: "), Config.LIGHT_MAP_DARK_Y_SIZE, 1, (slider) -> Config.LIGHT_MAP_DARK_Y_SIZE.set(slider.getValueInt())));
        lightTextureSettings.addWidget(sliderColor(Component.literal("C: "), Config.LIGHT_MAP_DARK_COLOR.get(), 0.01, (slider) -> Config.LIGHT_MAP_DARK_COLOR.set(slider.getValue())));
        list.addWidgetEntry(lightTextureSettings);


        list.addWidgetEntry(slider(Component.literal("Cloud Height: "), Config.CLOUD_HEIGHT, 1, (slider) -> Config.CLOUD_HEIGHT.set(slider.getValueInt())));
        list.addWidgetEntry(slider(Component.literal("Leaves AO Shadow: "), Config.LEAVES_AMBIENT_OCCLUSION, 0.01, (slider) -> {
            Config.LEAVES_AMBIENT_OCCLUSION.set(slider.getValue());
            this.rerenderWorld();
        }));

        list.addWidgetEntry(slider(Component.literal("Minecart speed: "), Config.MINECART_MAX_SPEED, 0.01, (slider) -> Config.MINECART_MAX_SPEED.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("Third person turn speed: "), Config.THIRD_PERSON_TURN_SPEED, 0.01, (slider) -> Config.THIRD_PERSON_TURN_SPEED.set( (float) slider.getValue() )));

//        list.addWidgetEntry(slider(Component.literal("LightMaoDarkSize: "), Config.LIGHT_MAP_DARK_X_SIZE, 1, (slider) -> Config.LIGHT_MAP_DARK_X_SIZE.set(slider.getValueInt())));

        list.addWidgetEntry(simpleButton(Component.literal("Save light texture"), (button) -> {
            // зберігає текстуру освітлення до png зображення
            LightTexture lightTexture = Minecraft.getInstance().gameRenderer.lightTexture();
            if (lightTexture instanceof LightTextureAccessor accessor) {
                try {
                    NativeImage lightImage = accessor.getLightTexture().getPixels();
                    if(lightImage != null) lightImage.writeToFile(Path.of("lightTexture.png"));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }));

        list.addWidgetEntry(slider(Component.literal("INT_1 "), Config.INT_1, 1, (slider) -> Config.INT_1.set(slider.getValueInt())));
        list.addWidgetEntry(slider(Component.literal("INT_2 "), Config.INT_2, 1, (slider) -> Config.INT_2.set(slider.getValueInt())));
        list.addWidgetEntry(slider(Component.literal("INT_3 "), Config.INT_3, 1, (slider) -> Config.INT_3.set(slider.getValueInt())));

//        list.addWidgetEntry(slider(Component.literal("LENS_DISTANCE: "), Config.LENS_DISTANCE, 0.1, (slider) -> Config.LENS_DISTANCE.set(slider.getValue())));

        ListWidget.WidgetEntry bool = new ListWidget.WidgetEntry((sliderWidth - 15) / 3 + 7);
        bool.addWidget(smartButtonBool(Component.literal("B_1 "), Config.BOOL_1::get, (btn) -> Config.BOOL_1.set(!Config.BOOL_1.get())));
        bool.addWidget(smartButtonBool(Component.literal("B_2 "), Config.BOOL_2::get, (btn) -> Config.BOOL_2.set(!Config.BOOL_2.get())));
        bool.addWidget(smartButtonBool(Component.literal("B_3 "), Config.BOOL_3::get, (btn) -> Config.BOOL_3.set(!Config.BOOL_3.get())));
        list.addWidgetEntry(bool);

        list.addWidgetEntry(slider(Component.literal("Camera offset X: "), Config.THIRD_PERSON_CAMERA_OFFSET_X, 0.01, (slider) -> Config.THIRD_PERSON_CAMERA_OFFSET_X.set( (float) slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("Camera offset Y: "), Config.THIRD_PERSON_CAMERA_OFFSET_Y, 0.01, (slider) -> Config.THIRD_PERSON_CAMERA_OFFSET_Y.set( (float) slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("Camera offset Z: "), Config.THIRD_PERSON_CAMERA_OFFSET_Z, 0.01, (slider) -> Config.THIRD_PERSON_CAMERA_OFFSET_Z.set( (float) slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("DOUBLE_1 "), Config.DOUBLE_1, 0.01, (slider) -> Config.DOUBLE_1.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("DOUBLE_2 "), Config.DOUBLE_2, 0.01, (slider) -> Config.DOUBLE_2.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("DOUBLE_3 "), Config.DOUBLE_3, 0.01, (slider) -> Config.DOUBLE_3.set(slider.getValue())));
        list.addWidgetEntry(slider(Component.literal("DOUBLE_4 "), Config.DOUBLE_4, 0.01, (slider) -> Config.DOUBLE_4.set(slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("MINI_DOUBLE "), Config.MINI_DOUBLE, 0.001, (slider) -> Config.MINI_DOUBLE.set(slider.getValue())));

        list.addWidgetEntry(slider(Component.literal("FLOAT_1 "), Config.FLOAT_1, 0.01, (slider) -> Config.FLOAT_1.set( (float) slider.getValue() )));
        list.addWidgetEntry(slider(Component.literal("FLOAT_2 "), Config.FLOAT_2, 0.01, (slider) -> Config.FLOAT_2.set( (float) slider.getValue() )));
        list.addWidgetEntry(slider(Component.literal("FLOAT_3 "), Config.FLOAT_3, 0.01, (slider) -> Config.FLOAT_3.set( (float) slider.getValue() )));
        list.addWidgetEntry(slider(Component.literal("FLOAT_4 "), Config.FLOAT_4, 0.01, (slider) -> Config.FLOAT_4.set( (float) slider.getValue() )));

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

    public static SimpleButton simpleButton(Component component, Button.OnPress onPress) {
        return new SimpleButton(0, 0, sliderWidth, 20, component, () -> false, onPress);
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

    ///  Слайдери  /////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Slider slider(Component prefix, Config.FloatValue value, double stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, Component.empty(), value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }

    public static Slider slider(Component prefix, Config.DoubleValue value, double stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, Component.empty(), value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }

    public static Slider slider(Component prefix, Config.IntValue value, int stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, Component.empty(), value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }

    public static Slider miniSliderColor(Component prefix, Config.IntValue value, double stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, (sliderWidth - 5) / 3, 20, prefix, Component.empty(), value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }

    public static Slider sliderColor(Component prefix, double value, double stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, (sliderWidth - 5) / 3, 20, prefix, Component.empty(), 0, 1, value, stepSize, 0, true, onPress);
    }

    public static Slider slider(Component prefix, Component suffix, Config.IntValue value, int stepSize, Slider.OnPress onPress) {
        return new Slider(0, 0, sliderWidth, 20, prefix, suffix, value.getMinValue(), value.getMaxValue(), value.get(), stepSize, 0, true, onPress);
    }


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    public void tick() {
        ModOverlayRenderer.getInstance().climateRenderer.tick();
    }

    @Override
    protected void rebuildWidgets() {
        this.listScrollAmount = this.listWidget.getScrollAmount();
        super.rebuildWidgets();
    }

    @Override
    public void removed() {
        Config.save();
        if (Config.BLOOD_MOON_SKY_COLOR.isChanged()) System.out.println("blood moon sky color set to " + Config.BLOOD_MOON_SKY_COLOR.getPacked());
        if (Config.BLOOD_MOON_COLOR.isChanged())     System.out.println("blood moon color set to " + Config.BLOOD_MOON_COLOR.getPacked());
    }

    @Override
    public void render(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        // малюємо текстуру освітлення в лівому верхньому кутку
        GuiNearestTexture.draw(graphics, this.lightTextureId, 10, 10, 200, 200);

        graphics.fillGradient(this.width - panelWidth, 0, this.width, this.height, -1072689136, -804253680);
        ModOverlayRenderer.getInstance().climateRenderer.render(graphics, 15, graphics.guiHeight() - 70);
        super.render(graphics, mouseX, mouseY, partialTicks);
    }

    private void onDebugMode(Button button) {
        Config.DEBUG_MODE.set(!Config.DEBUG_MODE.get());
        this.rerenderWorld();
    }

    private void rerenderWorld() {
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
