package com.evandev.remi;

//? if neoforge {
import com.evandev.ReliableEmi;
import com.evandev.remi.config.ReliableEmiConfig;
import com.evandev.remi.config.ReliableEmiConfigScreen;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;

public class ReliableEmiClientNeoForge {
    public static void register(IEventBus eventBus, ModContainer container) {
        ReliableEmiConfig.load();

        container.registerExtensionPoint(IConfigScreenFactory.class,
                (minecraft, parent) -> ReliableEmiConfigScreen.createScreen(parent));

        eventBus.addListener(ReliableEmiClientNeoForge::onAddPackFinders);
        NeoForge.EVENT_BUS.addListener(ReliableEmiClientNeoForge::onRegisterClientCommands);
    }

    private static void onAddPackFinders(AddPackFindersEvent event) {
        event.addPackFinders(
                ReliableEmi.res("resourcepacks/improved_vanilla_theme"),
                PackType.CLIENT_RESOURCES,
                ReliableEmi.text("resourcepack.improved_vanilla_theme"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP
        );
    }

    private static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("remi")
                .then(Commands.literal("reload")
                        .executes(ReliableEmiClientNeoForge::executeReload)
                )
                .executes(ReliableEmiClientNeoForge::executeReload)
        );
    }

    private static int executeReload(CommandContext<CommandSourceStack> context) {
        try {
            ReliableEmiConfig.reload();
            context.getSource().sendSuccess(() -> ReliableEmi.text("command.reload.success"), false);
        } catch (Exception e) {
            ReliableEmi.LOGGER.error("Failed to reload Reliable EMI configs", e);
            context.getSource().sendFailure(ReliableEmi.text("command.reload.failure", e.getMessage()));
        }
        return Command.SINGLE_SUCCESS;
    }
}
//?}
