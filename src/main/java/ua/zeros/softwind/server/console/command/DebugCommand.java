package ua.zeros.softwind.server.console.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.RegisterCommandsEvent;

import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("unused")
public class DebugCommand {

    private static final Map<Integer, RenderLevelStageEvent.Stage> RENDER_STAGE_MAP = new HashMap<>();
    static {
        RENDER_STAGE_MAP.put(0, RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES);
        RENDER_STAGE_MAP.put(1, RenderLevelStageEvent.Stage.AFTER_CUTOUT_BLOCKS);
        RENDER_STAGE_MAP.put(2, RenderLevelStageEvent.Stage.AFTER_LEVEL);
        RENDER_STAGE_MAP.put(3, RenderLevelStageEvent.Stage.AFTER_ENTITIES);
        RENDER_STAGE_MAP.put(4, RenderLevelStageEvent.Stage.AFTER_CUTOUT_MIPPED_BLOCKS_BLOCKS);
        RENDER_STAGE_MAP.put(5, RenderLevelStageEvent.Stage.AFTER_PARTICLES);
        RENDER_STAGE_MAP.put(6, RenderLevelStageEvent.Stage.AFTER_SKY);
        RENDER_STAGE_MAP.put(7, RenderLevelStageEvent.Stage.AFTER_SOLID_BLOCKS);
        RENDER_STAGE_MAP.put(8, RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS);
        RENDER_STAGE_MAP.put(9, RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS);
        RENDER_STAGE_MAP.put(10, RenderLevelStageEvent.Stage.AFTER_WEATHER);
    }

    public static RenderLevelStageEvent.Stage getRenderStage() {
        if (!RENDER_STAGE_MAP.containsKey(MODE)) return RenderLevelStageEvent.Stage.AFTER_LEVEL;
        return RENDER_STAGE_MAP.get(MODE);
    }

    public static int MODE = 10;
    public static float VAR2 = 0;

    public static int NORMAL_MUL_X = 1;
    public static int NORMAL_MUL_Z = 1;

    public static boolean BOOL_1 = false;
    public static boolean BOOL_2 = false;
    public static boolean BOOL_3 = false;


    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static int INT_1 = -1;
    public static int INT_2 = -1;
    public static int INT_3 = -1;
    public static int INT_4 = -1;
    public static float FLOAT_1 = -1.0F;
    public static float FLOAT_2 = -1.0F;
    public static boolean BOOL = false;

    public static void register(RegisterCommandsEvent event) {
        command(event.getDispatcher(), event.getBuildContext());
    }

    @SuppressWarnings({"unused"})
    private static void command(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ctx) {

        dispatcher.register(
                Commands.literal("debugCommandMODE")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("mode", IntegerArgumentType.integer(-1000000, 1000000))
                                .executes(context -> {
                                    MODE = IntegerArgumentType.getInteger(context,"mode");
                                    return 0;
                                })));

        dispatcher.register(
                Commands.literal("debugCommand3")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("mode", FloatArgumentType.floatArg(-1000000, 1000000))
                                .executes(context -> {
                                    VAR2 = FloatArgumentType.getFloat(context,"mode");
                                    return 0;
                                })));

        dispatcher.register(
                Commands.literal("debugCommand2")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("normal_mul_x", IntegerArgumentType.integer())
                                .then(Commands.argument("normal_mul_z", IntegerArgumentType.integer())
                                        .executes(context -> {
                                            NORMAL_MUL_X = IntegerArgumentType.getInteger(context,"normal_mul_x");
                                            NORMAL_MUL_Z = IntegerArgumentType.getInteger(context,"normal_mul_z");
                                            return 0;
                                        })))
        );

        dispatcher.register(
                Commands.literal("debugCommand4")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("val1", BoolArgumentType.bool())
                                .then(Commands.argument("val2", BoolArgumentType.bool())
                                        .then(Commands.argument("val3", BoolArgumentType.bool())
                                            .executes(context -> {
                                                BOOL_1 = BoolArgumentType.getBool(context,"val1");
                                                BOOL_2 = BoolArgumentType.getBool(context,"val2");
                                                BOOL_3 = BoolArgumentType.getBool(context,"val3");
                                                return 0;
                                            }))))
        );

        /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////
        dispatcher.register(
                Commands.literal("debugCommandBool1")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("bool", BoolArgumentType.bool())
                                .executes(context -> {
                                    BOOL_1 = BoolArgumentType.getBool(context,"bool");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandBool2")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("bool", BoolArgumentType.bool())
                                .executes(context -> {
                                    BOOL_2 = BoolArgumentType.getBool(context,"bool");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandBool3")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("bool", BoolArgumentType.bool())
                                .executes(context -> {
                                    BOOL_3 = BoolArgumentType.getBool(context,"bool");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandInt_1")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("int", IntegerArgumentType.integer())
                                .executes(context -> {
                                    INT_1 = IntegerArgumentType.getInteger(context,"int");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandInt_2")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("int", IntegerArgumentType.integer())
                                .executes(context -> {
                                    INT_2 = IntegerArgumentType.getInteger(context,"int");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandInt_3")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("int", IntegerArgumentType.integer())
                                .executes(context -> {
                                    INT_3 = IntegerArgumentType.getInteger(context,"int");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandInt_4")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("int", IntegerArgumentType.integer())
                                .executes(context -> {
                                    INT_4 = IntegerArgumentType.getInteger(context,"int");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandFloat_1")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("float", FloatArgumentType.floatArg())
                                .executes(context -> {
                                    FLOAT_1 = FloatArgumentType.getFloat(context,"float");
                                    return 0;
                                }))
        );
        dispatcher.register(
                Commands.literal("debugCommandFloat_2")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("float", FloatArgumentType.floatArg())
                                .executes(context -> {
                                    FLOAT_2 = FloatArgumentType.getFloat(context,"float");
                                    return 0;
                                }))
        );
    }
}
