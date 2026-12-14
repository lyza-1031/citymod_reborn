package com.xbzstudio.citymod;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class KillItems {
    public static boolean isEnabled(MinecraftServer server) {
        return CityModSettings.get(server).isKillItemsEnabled();
    }

    public static void setEnabled(MinecraftServer server, boolean value) {
        CityModSettings.get(server).setKillItemsEnabled(value);
    }

    public static void execute(ServerLevel level, double x, double y, double z) {
        level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(
                        CommandSource.NULL,
                        new Vec3(x, y, z),
                        Vec2.ZERO,
                        level,
                        4,
                        "",
                        Component.literal(""),
                        level.getServer(),
                        null
                ).withSuppressedOutput(),
                "kill @e[type=item]"
        );
    }
}