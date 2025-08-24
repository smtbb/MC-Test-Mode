package com.samet.smtbtryingsomething;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = ModConstants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class Config {
    @SubscribeEvent
    public static void onLoad(final ModConfigEvent.Loading e) {
        // ...
    }
    @SubscribeEvent
    public static void onReload(final ModConfigEvent.Reloading e) {
        // ...
    }
}