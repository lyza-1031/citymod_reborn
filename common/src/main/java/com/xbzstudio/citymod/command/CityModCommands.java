package com.xbzstudio.citymod.command;

import com.mojang.brigadier.CommandDispatcher;
import com.xbzstudio.citymod.AllowPower;
import com.xbzstudio.citymod.KillItems;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class CityModCommands {
    private CityModCommands() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("citymod")
                .requires(source -> source.hasPermission(2))
                .executes(context -> showAll(context.getSource()))
                .then(Commands.literal("killitemkey")
                        .executes(context -> showKillItems(context.getSource()))
                        .then(Commands.literal("true")
                                .executes(context -> setKillItems(context.getSource(), true)))
                        .then(Commands.literal("false")
                                .executes(context -> setKillItems(context.getSource(), false))))
                .then(Commands.literal("allowpower")
                        .executes(context -> showAllowPower(context.getSource()))
                        .then(Commands.literal("true")
                                .executes(context -> setAllowPower(context.getSource(), true)))
                        .then(Commands.literal("false")
                                .executes(context -> setAllowPower(context.getSource(), false)))));
    }

    private static int showAll(CommandSourceStack source) {
        showKillItems(source);
        showAllowPower(source);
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
}
