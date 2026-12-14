package com.xbzstudio.citymod;

import net.minecraft.server.MinecraftServer;

public class AllowPower {
    public static boolean isEnabled(MinecraftServer server) {
        return CityModSettings.get(server).isAllowPowerEnabled();
    }

    public static void setEnabled(MinecraftServer server, boolean value) {
        CityModSettings.get(server).setAllowPowerEnabled(value);
    }
}
