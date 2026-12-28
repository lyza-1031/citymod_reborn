package com.xbzstudio.citymod;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public class CityModSettings extends SavedData {
    private static final String DATA_NAME = "citymod_settings";
    private static final String KILL_ITEMS_ENABLED = "KillItemsEnabled";
    private static final String ALLOW_POWER_ENABLED = "AllowPowerEnabled";
    private static final String TRAFFIC_LIGHT_TICKS = "TrafficLightTicks";
    private static final int DEFAULT_TRAFFIC_LIGHT_TICKS = 600;

    private boolean killItemsEnabled = true;
    private boolean allowPowerEnabled = true;
    private int trafficLightTicks = DEFAULT_TRAFFIC_LIGHT_TICKS;

    public static CityModSettings get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                CityModSettings::load, CityModSettings::new, DATA_NAME);
    }

    private static CityModSettings load(CompoundTag tag) {
        CityModSettings data = new CityModSettings();
        data.killItemsEnabled = !tag.contains(KILL_ITEMS_ENABLED) || tag.getBoolean(KILL_ITEMS_ENABLED);
        data.allowPowerEnabled = !tag.contains(ALLOW_POWER_ENABLED) || tag.getBoolean(ALLOW_POWER_ENABLED);
        data.trafficLightTicks = tag.contains(TRAFFIC_LIGHT_TICKS)
                ? Math.max(1, tag.getInt(TRAFFIC_LIGHT_TICKS))
                : DEFAULT_TRAFFIC_LIGHT_TICKS;
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putBoolean(KILL_ITEMS_ENABLED, killItemsEnabled);
        tag.putBoolean(ALLOW_POWER_ENABLED, allowPowerEnabled);
        tag.putInt(TRAFFIC_LIGHT_TICKS, trafficLightTicks);
        return tag;
    }

    public boolean isKillItemsEnabled() {
        return killItemsEnabled;
    }

    public void setKillItemsEnabled(boolean value) {
        if (killItemsEnabled != value) {
            killItemsEnabled = value;
            setDirty();
        }
    }

    public boolean isAllowPowerEnabled() {
        return allowPowerEnabled;
    }

    public void setAllowPowerEnabled(boolean value) {
        if (allowPowerEnabled != value) {
            allowPowerEnabled = value;
            setDirty();
        }
    }

    public int getTrafficLightTicks() {
        return trafficLightTicks;
    }

    public void setTrafficLightTicks(int ticks) {
        int value = Math.max(1, ticks);
        if (trafficLightTicks != value) {
            trafficLightTicks = value;
            setDirty();
        }
    }
}
