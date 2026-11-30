package com.xbzstudio.fabric.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.xbzstudio.citymod.CityMod;
import com.xbzstudio.citymod.block.BlockRegistry;
import com.xbzstudio.citymod.block.SchoolnextRegistry;
import com.xbzstudio.citymod.client.CityModClient;
import com.xbzstudio.citymod.network.KillItemsPacket;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class citymodFabricClient implements ClientModInitializer {

    private static KeyMapping killItemsKey;

    @Override
    public void onInitializeClient() {
        CityModClient.init();
        //资源包
        try {
            var modContainer = FabricLoader.getInstance().getModContainer("citymod").orElseThrow();
            ResourceManagerHelper.registerBuiltinResourcePack(
                    new ResourceLocation("citymod", "hd_resources"),
                    modContainer,
                    Component.translatable("resourcepack.citymod.hd_resources"),
                    ResourcePackActivationType.NORMAL
            );
            System.out.println("[CityMod] RESOURCEPACK LOAD SUCCESSFUL");
        } catch (Exception e) {
            System.out.println("[CityMod] RESOURCEPACK LOAD FAIL! STOPCODE:" + e.getMessage());
        }
        // 渲染层
        for (var def : BlockRegistry.BLOCKS) {
            Block block = BuiltInRegistries.BLOCK.get(new ResourceLocation("citymod", def.id()));
            if (block == Blocks.AIR) continue;

            String id = def.id();
            if (id.contains("window") || id.contains("glass")|| id.contains("office")) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.translucent());
            } else {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout());
            }
        }
        for (var def : SchoolnextRegistry.BLOCKS) {
            Block block = BuiltInRegistries.BLOCK.get(new ResourceLocation("schoolnext", def.id()));
            if (block == Blocks.AIR) continue;

            String id = def.id();
            if (!id.contains("tile")) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout());
            }
            if (!id.contains("air")) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.translucent());
            }
        }
        // 按键绑定
        killItemsKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.citymod.kill_items_key",
                InputConstants.KEY_DELETE,
                "key.categories.citymod"
        ));

        // 按键事件
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (killItemsKey.consumeClick() && client.player != null) {
                CityMod.CHANNEL.sendToServer(new KillItemsPacket());
                client.player.displayClientMessage(
                        Component.translatable("message.citymod.kill_items"), true);
            }
        });
    }
}