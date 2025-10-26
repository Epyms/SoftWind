package ua.zeros.softwind.server.console;

import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.console.command.BloodMoonCommand;
import ua.zeros.softwind.server.console.command.DebugCommand;

@SuppressWarnings({"unused"})
@Mod.EventBusSubscriber()
public class ModCommand {

    public static final DeferredRegister<ArgumentTypeInfo<?, ?>> COMMAND_ARGUMENT_TYPES = DeferredRegister.create(Registries.COMMAND_ARGUMENT_TYPE, SoftWind.MODID);

    @SubscribeEvent
    public static void onRegisterCommand(RegisterCommandsEvent event) {
        BloodMoonCommand.register(event);
        DebugCommand.register(event);
    }
}
