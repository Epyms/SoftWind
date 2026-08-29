package ua.zeros.softwind.server.console.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.RegisterCommandsEvent;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.interfaces.SWLevelData;

@SuppressWarnings("unused")
public class BloodMoonCommand {

    public static void register(RegisterCommandsEvent event) {
        command(event.getDispatcher(), event.getBuildContext());
    }

    private static void command(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ctx) {
        dispatcher.register(
                Commands.literal(SoftWind.MODID).then(
                        BloodMoonCommand.bloodMoon()
                )
        );
    }

    private static LiteralArgumentBuilder<CommandSourceStack> bloodMoon() {
        return Commands.literal("bloodmoon")
                .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                .then(Commands.literal("set")
                        // Вмикає/Вимикає Кривавий Місяць для усіх вимірів
                        .then(Commands.literal("all")
                                .then(Commands.argument("enable", BoolArgumentType.bool())
                                        .executes(context -> {
                                            boolean enable = BoolArgumentType.getBool(context,"enable");
                                            int applyCount = 0;

                                            for(ServerLevel serverLevel : context.getSource().getServer().getAllLevels()) {
                                                if (serverLevel instanceof SWLevelData swBloodMoon) {
                                                    if (enable == swBloodMoon.sw$isBloodMoon()) {
                                                        Component state = enable ? Component.translatable("command.softwind.bloodmoon.err_enable_equals_state") : Component.translatable("command.softwind.bloodmoon.err_disable_equals_state");
                                                        context.getSource().sendFailure(Component.translatable("command.softwind.bloodmoon.equals_togle_state", state, serverLevel.dimension().location()));
                                                        continue;
                                                    }
                                                    swBloodMoon.sw$setBloodMoon(enable);
                                                    applyCount++;
                                                }
                                            }

                                            if (applyCount > 0) {
                                                Component state = enable ? Component.translatable("command.softwind.bloodmoon.enable_for_all") : Component.translatable("command.softwind.bloodmoon.disable_for_all");
                                                context.getSource().sendSuccess(() -> Component.translatable("command.softwind.bloodmoon.togle_for_all_msg", state), true);
                                            } else {
                                                Component state = enable ? Component.translatable("command.softwind.bloodmoon.err_enable_for_all") : Component.translatable("command.softwind.bloodmoon.err_disable_for_all");
                                                context.getSource().sendFailure(Component.translatable("command.softwind.bloodmoon.err_togle_for_all_msg", state));
                                            }

                                            return 0;
                                        })))

                        // Вмикає/Вимикає Кривавий Місяць для обраного виміру
                        .then(Commands.argument("dimension", DimensionArgument.dimension())
                                .then(Commands.argument("enable", BoolArgumentType.bool())
                                        .executes(context -> {
                                            ServerLevel serverLevel = DimensionArgument.getDimension(context, "dimension");
                                            boolean enable = BoolArgumentType.getBool(context,"enable");

                                            if (serverLevel instanceof SWLevelData swBloodMoon) {

                                                if (enable == swBloodMoon.sw$isBloodMoon()) {
                                                    Component state = enable ? Component.translatable("command.softwind.bloodmoon.err_enable_equals_state") : Component.translatable("command.softwind.bloodmoon.err_disable_equals_state");
                                                    context.getSource().sendFailure(Component.translatable("command.softwind.bloodmoon.equals_togle_state", state, serverLevel.dimension().location()));
                                                    return 0;
                                                }

                                                swBloodMoon.sw$setBloodMoon(enable);
                                                Component state = enable ? Component.translatable("command.softwind.bloodmoon.enable_for_all") : Component.translatable("command.softwind.bloodmoon.disable_for_all");
                                                context.getSource().sendSuccess(() -> Component.translatable("command.softwind.bloodmoon.togle_for_one", state, serverLevel.dimension().location()), true);
                                            } else {
                                                context.getSource().sendFailure(Component.translatable("command.softwind.bloodmoon.err_togle_for_one"));
                                            }

                                            return 0;
                                        }))
                ))

                .then(Commands.literal("disable")
                        .executes( context -> {
                            for(ServerLevel serverLevel : context.getSource().getServer().getAllLevels()) {
                                if (serverLevel instanceof SWLevelData swBloodMoon) {
                                    swBloodMoon.sw$setBloodMoon(false);
                                }
                            }
                            context.getSource().sendSuccess(() -> Component.translatable("command.softwind.bloodmoon.togle_for_all_msg", Component.translatable("command.softwind.bloodmoon.err_disable_equals_state")), true);
                            return 1;
                        })
                );

    }
}
