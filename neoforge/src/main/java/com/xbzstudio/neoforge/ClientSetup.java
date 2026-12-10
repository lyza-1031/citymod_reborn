package com.xbzstudio.citymod.neoforge;

import com.mojang.blaze3d.platform.InputConstants;
import com.xbzstudio.citymod.CityMod;
import com.xbzstudio.citymod.client.SeatRenderer;
import com.xbzstudio.citymod.network.KillItemsPacket;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.bus.api.SubscribeEvent;

@EventBusSubscriber(modid = "citymod", value = Dist.CLIENT)

public class ClientSetup {

    public static final KeyMapping KILL_ITEMS_KEY = new KeyMapping(
            "key.citymod.kill_items_key",
            InputConstants.KEY_DELETE,
            KeyMapping.Category.GAMEPLAY
    );

    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(CityMod.MODID);

    public static void registerRenderers(IEventBus modBus) {
        ENTITY_RENDERERS.register(modBus);
        ENTITY_RENDERERS.registerRenderer(ModRegistry.SEAT_TYPE, SeatRenderer::new);
    }

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(KILL_ITEMS_KEY);
    }

    @EventBusSubscriber(modid = "citymod", value = Dist.CLIENT)
    public static class KeyEvents {
        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && KILL_ITEMS_KEY.consumeClick()) {
                ClientPacketDistributor.sendToServer(new KillItemsPacket());
            }
        }
    }
}
