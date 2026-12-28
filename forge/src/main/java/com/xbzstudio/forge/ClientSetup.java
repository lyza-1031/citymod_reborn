package com.xbzstudio.forge;

import com.mojang.blaze3d.platform.InputConstants;
import com.xbzstudio.citymod.CityMod;
import com.xbzstudio.citymod.client.CityModClient;
import com.xbzstudio.citymod.client.SeatRenderer;
import com.xbzstudio.citymod.entity.ModEntities;
import com.xbzstudio.citymod.network.KillItemsPacket;
import dev.architectury.networking.NetworkManager;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = "citymod", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)

public class ClientSetup {

    public static final KeyMapping KILL_ITEMS_KEY = new KeyMapping(
            "key.citymod.kill_items_key",
            InputConstants.KEY_DELETE,
            "key.categories.citymod"
    );

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SEAT, SeatRenderer::new);
    }

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(KILL_ITEMS_KEY);
    }

    @Mod.EventBusSubscriber(modid = "citymod", value = Dist.CLIENT)
    public static class KeyEvents {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase == TickEvent.Phase.END) {
                CityModClient.initColors();
            }
        }

        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && KILL_ITEMS_KEY.consumeClick()) {
                CityMod.CHANNEL.sendToServer(new KillItemsPacket());
            }
        }
    }
}