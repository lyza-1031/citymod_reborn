package com.xbzstudio.citymod.network;

import com.xbzstudio.citymod.KillItems;
import dev.architectury.networking.NetworkManager;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.function.Supplier;

public class KillItemsPacket {

    public KillItemsPacket() {
    }

    public KillItemsPacket(FriendlyByteBuf buf) {
    }

    public void encode(FriendlyByteBuf buf) {
    }

    public static void handle(KillItemsPacket message, Supplier<NetworkManager.PacketContext> ctxSupplier) {
        NetworkManager.PacketContext ctx = ctxSupplier.get();
        ctx.queue(() -> {
            Player player = ctx.getPlayer();
            if (player instanceof ServerPlayer serverPlayer) {
                if (!serverPlayer.hasPermissions(2)) {
                    serverPlayer.displayClientMessage(
                            Component.translatable("message.citymod.no_permission")
                                    .withStyle(ChatFormatting.RED), true);
                    return;
                }
                if (!KillItems.isEnabled(serverPlayer.server)) {
                    serverPlayer.displayClientMessage(
                            Component.translatable("message.citymod.kill_items_disabled")
                                    .withStyle(ChatFormatting.RED), true);
                    return;
                }
                KillItems.execute(serverPlayer.serverLevel(), player.getX(), player.getY(), player.getZ());
                serverPlayer.displayClientMessage(
                        Component.translatable("message.citymod.kill_items"), true);
            }
        });
    }
}