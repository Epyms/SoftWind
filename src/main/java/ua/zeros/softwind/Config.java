package ua.zeros.softwind;

import net.minecraft.util.Mth;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;


@SuppressWarnings("unused")
@Mod.EventBusSubscriber(modid = SoftWind.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final Logger LOGGER = LoggerFactory.getLogger(SoftWind.MODID + "/Config");

    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    ///  Поля конфігу  /////////////////////////////////////////////////////////////////////////////////////////////////

    ///  Налаштування примусових параметрів, такий як застосування класичного пакету ресурсів моду Aether  /////////////
    // первинне налаштування пакетів ресурсів, з їхнім порядком у пріоритета
    static { BUILDER.push("GAME"); }
    static { BUILDER.push("CLIENT"); }
    public static final BooleanValue FORCE_APPLY_RESOURCE_PACKS = new BooleanValue("force_apply_resource_pack", true,
            " Each time the client is launched, it automatically applies the mod's resource packages in the correct order");
    public static final BooleanValue FLAT_ITEM_ON_PEDESTAL = new BooleanValue("flat_item_on_pedestal", false,
            " Render flat items on pedestals");
    public static final BooleanValue CUSTOM_STARS = new BooleanValue("custom_stars", true,
            " Custom stars on night sky");
    public static final BooleanValue CUSTOM_LIGHT_TEXTURE = new BooleanValue("custom_light_texture", true,
            " Custom world light texture on grayscale colors");
    public static final BooleanValue CUSTOM_HAND_ANIM = new BooleanValue("custom_hand_anim", true,
            " Custom player first person hand animation");
    public static final DoubleValue LEAVES_AMBIENT_OCCLUSION = new DoubleValue("leaves_ambient_occlusion", 1, 0, 1,
            " Shadow inside leaves blocks");
    public static final BooleanValue PAINT_ARMOR_RED_WHEN_ENTITY_HURT = new BooleanValue("paint_armor_red_when_entity_hurt", true,
            " Paint the armor red when taking damage");
    public static final BooleanValue CUSTOM_NETHER_PORTAL_PARTICLE = new BooleanValue("custom_nether_portal_particle", true,
            " Custom nether portal particles");


    static { BUILDER.pop(); BUILDER.push("SERVER"); }
    public static final BooleanValue CAN_SET_RESPAWN_POINT_WITHOUT_SLEEPING = new BooleanValue("can_set_respawn_point_without_sleeping", false,
            " Can set a respawn point on a bed without sleeping");
    public static final BooleanValue CAN_BLOCK_WITH_SWORD = new BooleanValue("can_block_with_sword", true,
            " Can block damage with sword");
    public static final BooleanValue CAN_DOUBLE_FLOWER_WITH_BONE_MEAL = new BooleanValue("can_double_flower_with_bone_meal", true,
            " Can grow double block flowers with bone meal");
    // Можливість пересідати з пуфіка на пуфік нескінченно
    public static final BooleanValue ENABLE_INFINITY_STOOL_RESIT = new BooleanValue("enable_infinity_stool_resit", true,
            " The ability to move from one pouf to another endlessly");
    public static final BooleanValue AETHER_INTEGRATION = new BooleanValue("aether_integration", true,
            " Configuration of The Aether mod for SoftWind (disabling certain items, modifying the inventory, mobs, and other elements)");
    public static final DoubleValue MINECART_MAX_SPEED = new DoubleValue("minecart_max_speed", 0.6F, 0.0F, 2.0F,
            " Setup Minecart max speed on rails");


    static { BUILDER.pop();  BUILDER.pop(); BUILDER.push("DEV"); }
    ///  Інші параметри  ///////////////////////////////////////////////////////////////////////////////////////////////
    public static final BooleanValue DEBUG_MODE = new BooleanValue("debug", false);
    public static final DoubleValue FOG_START = new DoubleValue("fog_start", 0, -1000, 1000);
    public static final DoubleValue FOG_END = new DoubleValue("fog_end", 0, -1000, 1000);

    public static final BooleanValue BLOOD_MOON_COLOR_DEBUG = new BooleanValue("blood_color_debug", false);
    public static final ColorValue BLOOD_MOON_SKY_COLOR = new ColorValue("blood_moon_sky_color", new Vector3f(0.15F, 0.0F, 0.0F), 1);
    public static final ColorValue BLOOD_MOON_CLOUD_COLOR = new ColorValue("blood_moon_cloud_color", new Vector3f(SoftwindPlugin.IS_EMBEDDIUM_LOADED ? 0.15F : 1.0F, 0.0F, 0.0F), 1);
    public static final ColorValue BLOOD_MOON_COLOR = new ColorValue("blood_moon_color", new Vector3f(0.4F, 0.0F, 0.0F), 1);

    public static final IntValue LIGHT_MAP_DARK_X_SIZE = new IntValue("light_map_dark_x_size", 0, 0, 15);
    public static final IntValue LIGHT_MAP_DARK_Y_SIZE = new IntValue("light_map_dark_y_size", 10, 0, 15);
    public static final DoubleValue LIGHT_MAP_DARK_COLOR = new DoubleValue("light_map_dark_color", 0.05F, 0.0F, 1.0F); // 0.117647F

    public static final BooleanValue ENABLE_CUSTOM_SKY_COLOR = new BooleanValue("enableCustomSkyColor", false);
    public static final BooleanValue ENABLE_CUSTOM_NIGHT_SKY_COLOR = new BooleanValue("enableCustomNightSkyColor", false);
    public static final ColorValue SKY_COLOR = new ColorValue("skyColor", new Vector3f(111 / 255F, 192 / 255F, 1.0F)); // Колір неба з бета 1.7.3
    public static final ColorValue NIGHT_SKY_COLOR = new ColorValue("nightSkyColor", new Vector3f(0, 0, 0.0F));

    // Чи показувати сповіщення зі звуком у правому верхньому кутку, коли розблоковується новий рецепт
    public static final BooleanValue ENABLE_NEW_RECIPE_UNLOCK_NOTIFICATION = new BooleanValue("enableNewRecipeUnlockNotification", false);

    // регулювання висоти хмар працює
    public static final IntValue CLOUD_HEIGHT = new IntValue("cloudHeight", -70, -400, 400);

    public static final FloatValue THIRD_PERSON_TURN_SPEED = new FloatValue("third_person_turn_speed", 24F, 0, 100);
    public static final FloatValue THIRD_PERSON_CAMERA_OFFSET_X = new FloatValue("third_person_camera_offset_x",  3.0F, -50, 50);
    public static final FloatValue THIRD_PERSON_CAMERA_OFFSET_Y = new FloatValue("third_person_camera_offset_y",  0.0F, -50, 50);
    public static final FloatValue THIRD_PERSON_CAMERA_OFFSET_Z = new FloatValue("third_person_camera_offset_z", -1.0F, -50, 50);

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final IntValue INT_1 = new IntValue("int1", 0, -1000, 1000);
    public static final IntValue INT_2 = new IntValue("int2", 0, -1000, 1000);
    public static final IntValue INT_3 = new IntValue("int3", 0, 14777111, 17777111);

    public static final DoubleValue DOUBLE_1 = new DoubleValue("double1", 0, -100, 100);
    public static final DoubleValue DOUBLE_2 = new DoubleValue("double2", 0, -100, 100);
    public static final DoubleValue DOUBLE_3 = new DoubleValue("double3", 0, -100, 100);
    public static final DoubleValue DOUBLE_4 = new DoubleValue("double4", 0, -100, 100);

    public static final DoubleValue MINI_DOUBLE = new DoubleValue("mini_double", 0, -1, 1);

    public static final BooleanValue BOOL_1 = new BooleanValue("bool1", true);
    public static final BooleanValue BOOL_2 = new BooleanValue("bool2", true);
    public static final BooleanValue BOOL_3 = new BooleanValue("bool3", true);

    public static final FloatValue FLOAT_1 = new FloatValue("float1", 0, -10, 10);
    public static final FloatValue FLOAT_2 = new FloatValue("float2", 0, -10, 10);
    public static final FloatValue FLOAT_3 = new FloatValue("float3", 0, -10, 10);
    public static final FloatValue FLOAT_4 = new FloatValue("float4", 0, -10, 10);

    public static final ColorValue COLOR_1 = new ColorValue("color1", new Vector3f(1));
    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////


    @SubscribeEvent
    static void onLoad(ModConfigEvent.Loading event) {
        // CLIENT
        FORCE_APPLY_RESOURCE_PACKS.load();
        FLAT_ITEM_ON_PEDESTAL.load();
        CUSTOM_STARS.load();
        CUSTOM_LIGHT_TEXTURE.load();
        CUSTOM_HAND_ANIM.load();
//        BLOOD_MOON_SKY_COLOR.load();
//        BLOOD_MOON_COLOR.load();
        LEAVES_AMBIENT_OCCLUSION.load();
        PAINT_ARMOR_RED_WHEN_ENTITY_HURT.load();
        CUSTOM_NETHER_PORTAL_PARTICLE.load();


        // SERVER
        CAN_SET_RESPAWN_POINT_WITHOUT_SLEEPING.load();
        CAN_BLOCK_WITH_SWORD.load();
        CAN_DOUBLE_FLOWER_WITH_BONE_MEAL.load();
        ENABLE_INFINITY_STOOL_RESIT.load();
//        AETHER_INTEGRATION.load();
        MINECART_MAX_SPEED.load();



        DEBUG_MODE.load();
//        DOUBLE_1.load();
//        DOUBLE_2.load();
//        DOUBLE_3.load();
//        DOUBLE_4.load();
    }

    public static void save() {
        try {
            RandomAccessFile file = new RandomAccessFile(String.format("config/%s.toml", SoftWind.MODID), "rw");

            FileChannel channel = file.getChannel();
            FileLock lock = channel.tryLock();

            DEBUG_MODE.saveSafe();
//            BLOOD_MOON_COLOR.saveSafe();
//            DOUBLE_1.saveSafe();
//            DOUBLE_2.saveSafe();
//            DOUBLE_3.saveSafe();
//            DOUBLE_4.saveSafe();

            lock.close();
            file.close();
            Config.SPEC.save();

        } catch (IOException e) {
            LOGGER.error(e.toString());
        }
    }

    static final ForgeConfigSpec SPEC = BUILDER.build();

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static class IntValue extends ValueRange<Integer> {
        public IntValue(String path, int defaultValue, int min, int max, String comment) {
            super(path, defaultValue, min, max, Integer.class, comment);
        }

        public IntValue(String path, int defaultValue, int min, int max) {
            super(path, defaultValue, min, max, Integer.class);
        }
    }

    public static class DoubleValue extends ValueRange<Double> {
        public DoubleValue(String path, double defaultValue, double min, double max, String comment) {
            super(path, defaultValue, min, max, Double.class, comment);
        }

        public DoubleValue(String path, double defaultValue, double min, double max) {
            super(path, defaultValue, min, max, Double.class);
        }
    }

    public static class FloatValue extends ValueRange<Float> {
        public FloatValue(String path, float defaultValue, float min, float max, String comment) {
            super(path, defaultValue, min, max, Float.class, comment);
        }

        public FloatValue(String path, float defaultValue, float min, float max) {
            super(path, defaultValue, min, max, Float.class);
        }
    }

    public static class BooleanValue extends Value<Boolean> {
        public BooleanValue(String path, boolean defaultValue, String comment) {
            super(path, defaultValue, comment);
        }

        public BooleanValue(String path, boolean defaultValue) {
            super(path, defaultValue);
        }
    }

    @SuppressWarnings("unused")
    public static class ColorValue {

        private final DoubleValue r;
        private final DoubleValue g;
        private final DoubleValue b;
        private final DoubleValue a;

        private final Vector3f defaultColor;

        protected Vector3f currentValue;
        protected boolean changed = false;

        public ColorValue(String path, Vector3f defaultColor) {
            this(path, defaultColor, 1.0F);
        }

        public ColorValue(String path, Vector3f defaultColor, float defaultAlpha) {
            this(path, defaultColor, 1.0F, null);
        }

        public ColorValue(String path, Vector3f defaultColor, float defaultAlpha, String comment) {
            if (comment != null) BUILDER.comment(comment);

            this.r = new DoubleValue(path + "_R", defaultColor.x, 0, 1);
            this.g = new DoubleValue(path + "_G", defaultColor.y, 0, 1);
            this.b = new DoubleValue(path + "_B", defaultColor.z, 0, 1);
            this.a = new DoubleValue(path + "_A", defaultAlpha,   0, 1);

            this.currentValue = defaultColor;
            this.defaultColor = defaultColor;
        }

        public void load() {

            this.r.load();
            this.g.load();
            this.b.load();
            this.a.load();

            float r = this.r.get().floatValue();
            float g = this.g.get().floatValue();
            float b = this.b.get().floatValue();
            float a = this.a.get().floatValue();

            this.currentValue = new Vector3f(r, g, b);
        }

        public boolean isChanged() {
            return this.changed;
        }

        public void saveSafe() {
            if (this.changed) {
                this.r.saveSafe();
                this.g.saveSafe();
                this.b.saveSafe();
                this.a.saveSafe();
                this.changed = false;
            }
        }

        public Vector3f getDefaultValue() {
            return this.defaultColor;
        }

        public void setR(float r) { this.set(r, this.currentValue.y, this.currentValue.z); }
        public void setG(float g) { this.set(this.currentValue.x, g, this.currentValue.z); }
        public void setB(float b) { this.set(this.currentValue.x, this.currentValue.y, b); }
        public void setA(float a) { this.a.set(Mth.clamp(a, 0.0D, 1.0D)); }
        public void setR(double r) { this.set(r, this.currentValue.y, this.currentValue.z); }
        public void setG(double g) { this.set(this.currentValue.x, g, this.currentValue.z); }
        public void setB(double b) { this.set(this.currentValue.x, this.currentValue.y, b); }
        public void setA(double a) { this.a.set(Mth.clamp(a, 0.0D, 1.0D)); }
        public void set(double r, double g, double b) { this.set((float) r, (float) g, (float) b, this.a.get()); }
        public void set(int r, int g, int b) {
            this.set((float) Mth.clamp(r, 0, 255) / 255, (float) Mth.clamp(g, 0, 255) / 255, (float) Mth.clamp(b, 0, 255) / 255, this.a.get());
        }
        public void set(double r, double g, double b, double a) { this.set((float) r, (float) g, (float) b, (float) a); }
        public void set(float r, float g, float b, float a) {
            r = Mth.clamp(r, 0, 1);
            g = Mth.clamp(g, 0, 1);
            b = Mth.clamp(b, 0, 1);
            this.r.set( (double)r );
            this.g.set( (double)g );
            this.b.set( (double)b );
            this.currentValue = new Vector3f(r, g, b);
            this.changed = true;
        }

        private float checkRange(float value) {
            return Mth.clamp(value, 0, 1);
        }

        public float getR() { return this.get().x; }
        public float getG() { return this.get().y; }
        public float getB() { return this.get().z; }
        public float getA() { return this.a.get().floatValue(); }

        public int getIntR() { return Mth.clamp((int)(255 * this.get().x), 0, 255); }
        public int getIntG() { return Mth.clamp((int)(255 * this.get().y), 0, 255); }
        public int getIntB() { return Mth.clamp((int)(255 * this.get().z), 0, 255); }
        public int getIntA() { return Mth.clamp((int)(255 * this.a.get()), 0, 255); }

        public int getPacked() { return this.getIntR() << 16 | this.getIntG() << 8 | this.getIntB(); }
        public int getPackedWindAlpha() { return this.getIntA() << 24 | this.getIntR() << 16 | this.getIntG() << 8 | this.getIntB(); }

        public Vector3f get() { return this.currentValue == null ? this.defaultColor : this.currentValue; }
    }


    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SuppressWarnings("unused")
    public static class Value<T> {
        protected ForgeConfigSpec.ConfigValue<T> value;
        protected final T defaultValue;

        protected T currentValue;

        protected boolean changed = false;

        public Value(String path, T defaultValue, String comment) {
            if (comment != null) BUILDER.comment(comment);
            this.value = BUILDER.define(path, defaultValue);
            this.defaultValue = defaultValue;
        }

        public Value(String path, T defaultValue) {
            this(path, defaultValue, null);
        }

        public void load() {
            this.currentValue = this.value.get();
        }

        public void saveSafe() {
            if (this.changed) {
                try { this.value.set(this.currentValue); } catch (Exception ignored) {}
                this.changed = false;
            }
        }

        public T getDefaultValue() {
            return this.defaultValue;
        }

        public void set(T value) {
            this.currentValue = value;
            this.changed = true;
        }

        public T get() {
            if (this.currentValue == null) {
                return this.defaultValue;
            }
            return this.currentValue;
        }
    }

    @SuppressWarnings("unchecked")
    public static class ValueRange<T extends Comparable<? super T>> extends Value<T> {
        private final T maxValue;
        private final T minValue;

        public ValueRange(String path, T defaultValue, T min, T max, Class<T> clazz) {
            this(path, defaultValue, min, max, clazz, null);
        }

        public ValueRange(String path, T defaultValue, T min, T max, Class<T> clazz, String comment) {
            super(path, defaultValue);
            if (comment != null) BUILDER.comment(comment);

            if (clazz == Integer.class) {
                this.value = (ForgeConfigSpec.ConfigValue<T>)BUILDER.defineInRange(path, (Integer) defaultValue, (Integer) min, (Integer) max, Integer.class);
            } else if (clazz == Double.class) {
                this.value = (ForgeConfigSpec.ConfigValue<T>)BUILDER.defineInRange(path, (Double) defaultValue, (Double) min, (Double) max, Double.class);
            } else if (clazz == Float.class) {
                this.value = (ForgeConfigSpec.ConfigValue<T>)BUILDER.defineInRange(path, (Float) defaultValue, (Float) min, (Float) max, Float.class);
            } else {
                throw new IllegalArgumentException("Unsupported type: " + clazz.getName());
            }

            this.maxValue = max;
            this.minValue = min;
        }

        public T getMinValue() {
            return this.minValue;
        }
        public T getMaxValue() {
            return this.maxValue;
        }
    }
}
