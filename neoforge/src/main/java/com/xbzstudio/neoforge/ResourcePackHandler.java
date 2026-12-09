package com.xbzstudio.neoforge;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@EventBusSubscriber(modid = "citymod", bus = EventBusSubscriber.Bus.MOD)
public final class ResourcePackHandler {

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        event.addPackFinders(
                ResourceLocation.fromNamespaceAndPath("citymod", "resourcepacks/hd_resources"),
                PackType.CLIENT_RESOURCES,
                Component.translatable("resourcepack.citymod.hd_resources"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP);
    }
}
