package com.evandev.remi;

//? if forge {
/*import com.evandev.ReliableEmi;
import com.evandev.remi.config.ReliableEmiConfig;
import com.evandev.remi.config.ReliableEmiConfigScreen;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.resource.PathPackResources;

public class ReliableEmiClientForge {
    public static void register() {
        ReliableEmiConfig.load();

        ModLoadingContext.get().registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(
                        (minecraft, parent) -> ReliableEmiConfigScreen.createScreen(parent)));

        FMLJavaModLoadingContext.get().getModEventBus().addListener(ReliableEmiClientForge::onAddPackFinders);
        MinecraftForge.EVENT_BUS.addListener(ReliableEmiClientForge::onRegisterClientCommands);
    }

    private static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) return;

        var path = ModList.get().getModFileById(ReliableEmi.MOD_ID).getFile().findResource("resourcepacks/improved_vanilla_theme");
        Pack pack = Pack.readMetaAndCreate(
                "mod/" + ReliableEmi.res("resourcepacks/improved_vanilla_theme"),
                ReliableEmi.text("resourcepack.improved_vanilla_theme"),
                false,
                id -> new PathPackResources(id, true, path),
                PackType.CLIENT_RESOURCES,
                Pack.Position.TOP,
                PackSource.BUILT_IN
        );
        if (pack != null) {
            event.addRepositorySource(packs -> packs.accept(pack));
        }
    }

    private static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("remi")
                .then(Commands.literal("reload")
                        .executes(ReliableEmiClientForge::executeReload)
                )
                .executes(ReliableEmiClientForge::executeReload)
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
*///?}
