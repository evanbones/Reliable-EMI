package com.evandev.remi;

//? if fabric {
/*import com.evandev.ReliableEmi;
import com.evandev.remi.config.ReliableEmiConfig;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;

public class ReliableEmiClientFabric implements ClientModInitializer {
    private static int executeReload(CommandContext<FabricClientCommandSource> context) {
        try {
            ReliableEmiConfig.reload();
            context.getSource().sendFeedback(ReliableEmi.text("command.reload.success"));
        } catch (Exception e) {
            ReliableEmi.LOGGER.error("Failed to reload Reliable EMI configs", e);
            context.getSource().sendError(ReliableEmi.text("command.reload.failure", e.getMessage()));
        }
        return Command.SINGLE_SUCCESS;
    }

    @Override
    public void onInitializeClient() {
        ReliableEmiConfig.load();

        ResourceManagerHelper.registerBuiltinResourcePack(
                ReliableEmi.res("improved_vanilla_theme"),
                FabricLoader.getInstance().getModContainer(ReliableEmi.MOD_ID).orElseThrow(),
                ReliableEmi.text("resourcepack.improved_vanilla_theme"),
                ResourcePackActivationType.NORMAL
        );

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("remi")
                    .then(ClientCommandManager.literal("reload")
                            .executes(ReliableEmiClientFabric::executeReload)
                    )
                    .executes(ReliableEmiClientFabric::executeReload)
            );
        });
    }
}
*///?}
