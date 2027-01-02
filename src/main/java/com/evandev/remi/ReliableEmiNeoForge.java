package com.evandev.remi;

//? if neoforge {
import com.evandev.ReliableEmi;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@Mod(ReliableEmi.MOD_ID)
public class ReliableEmiNeoForge {
    public ReliableEmiNeoForge(IEventBus eventBus, ModContainer container) {
        if (FMLEnvironment.dist.isClient()) {
            ReliableEmiClientNeoForge.register(container);
        }
        eventBus.register(PackFindersEventHandler.class);
    }


    private static class PackFindersEventHandler {
        @SubscribeEvent
        public static void onAddPackFinders(AddPackFindersEvent event) {
            if (event.getPackType() == PackType.CLIENT_RESOURCES) {
                event.addPackFinders(
                    ReliableEmi.res("resourcepacks/improved_vanilla_theme"),
                    PackType.CLIENT_RESOURCES,
                    Component.literal("REMI - Improved Vanilla Theme"),
                    PackSource.BUILT_IN,
                    false,
                    Pack.Position.TOP
                );
            }
        }

    }
}
//?}
