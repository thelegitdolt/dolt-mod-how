package com.dolthhaven.dolt_mod_how.client;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;

@EventBusSubscriber
public class DMHClientEvent {
    @SubscribeEvent
    public static void sex(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(LangReplacerManager.INSTANCE);
    }
}
