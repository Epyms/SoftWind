package ua.zeros.softwind.server.console.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.RegisterCommandsEvent;
import ua.zeros.softwind.interfaces.IBloodMoon;

@SuppressWarnings("unused")
public class BloodMoonCommand {

    public static void register(RegisterCommandsEvent event) {
        command(event.getDispatcher(), event.getBuildContext());
    }

    private static void command(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ctx) {
        dispatcher.register(
                Commands.literal("setBloodMoon")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(Commands.argument("enable", BoolArgumentType.bool())
                                .executes(context -> {
                                    boolean enable = BoolArgumentType.getBool(context,"enable");

                                    for(ServerLevel serverlevel : context.getSource().getServer().getAllLevels()) {
                                        if (serverlevel instanceof IBloodMoon iBloodMoon) {
                                            iBloodMoon.softwind$setBloodMoon(enable);
                                        }
                                    }

                                    return 0;
                                })));
    }
}
