package com.xbzstudio.citymod.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.xbzstudio.citymod.AllowPower;
import com.xbzstudio.citymod.CityModSettings;
import com.xbzstudio.citymod.KillItems;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class CityModCommands {
    private CityModCommands() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("citymod")
                .requires(source -> source.hasPermission(0))
                .executes(context -> showAll(context.getSource()))
                .then(Commands.literal("killitemkey")
                        .requires(source -> source.hasPermission(2))
                        .executes(context -> showKillItems(context.getSource()))
                        .then(Commands.literal("true")
                                .executes(context -> setKillItems(context.getSource(), true)))
                        .then(Commands.literal("false")
                                .executes(context -> setKillItems(context.getSource(), false))))
                .then(Commands.literal("allowpower")
                        .requires(source -> source.hasPermission(2))
                        .executes(context -> showAllowPower(context.getSource()))
                        .then(Commands.literal("true")
                                .executes(context -> setAllowPower(context.getSource(), true)))
                        .then(Commands.literal("false")
                                .executes(context -> setAllowPower(context.getSource(), false))))
                .then(Commands.literal("trafficlight")
                        .executes(context -> showTrafficLight(context.getSource()))
                        .then(Commands.literal("default")
                                .executes(context -> setTrafficLight(context.getSource(), 600)))
                        .then(Commands.argument("seconds", DoubleArgumentType.doubleArg(0.05D, 3600.0D))
                                .executes(context -> setTrafficLight(
                                        context.getSource(),
                                        (int) Math.round(DoubleArgumentType.getDouble(context, "seconds") * 20.0D))))));
    }

    private static int showAll(CommandSourceStack source) {
        showKillItems(source);
        showAllowPower(source);
        showTrafficLight(source);
        return 1;
    }

    private static int showKillItems(CommandSourceStack source) {
        boolean enabled = KillItems.isEnabled(source.getServer());
        source.sendSuccess(() -> Component.translatable(
                enabled ? "command.citymod.killitemkey.current.enabled" : "command.citymod.killitemkey.current.disabled"), false);
        return 1;
    }

    private static int showAllowPower(CommandSourceStack source) {
        boolean enabled = AllowPower.isEnabled(source.getServer());
        source.sendSuccess(() -> Component.translatable(
                enabled ? "command.citymod.allowpower.current.enabled" : "command.citymod.allowpower.current.disabled"), false);
        return 1;
    }

    private static int setKillItems(CommandSourceStack source, boolean enabled) {
        KillItems.setEnabled(source.getServer(), enabled);
        source.sendSuccess(() -> Component.translatable(
                enabled ? "command.citymod.killitemkey.enabled" : "command.citymod.killitemkey.disabled"), true);
        return 1;
    }

    private static int setAllowPower(CommandSourceStack source, boolean enabled) {
        AllowPower.setEnabled(source.getServer(), enabled);
        source.sendSuccess(() -> Component.translatable(
                enabled ? "command.citymod.allowpower.enabled" : "command.citymod.allowpower.disabled"), true);
        return 1;
    }

    private static int showTrafficLight(CommandSourceStack source) {
        int ticks = CityModSettings.get(source.getServer()).getTrafficLightTicks();
        source.sendSuccess(() -> Component.translatable(
                "command.citymod.trafficlight.current", ticks / 20.0D, ticks), false);
        return 1;
    }

    private static int setTrafficLight(CommandSourceStack source, int ticks) {
        int value = Math.max(1, ticks);
        CityModSettings.get(source.getServer()).setTrafficLightTicks(value);
        source.sendSuccess(() -> Component.translatable(
                "command.citymod.trafficlight.set", value / 20.0D, value), true);
        return 1;
    }
}
