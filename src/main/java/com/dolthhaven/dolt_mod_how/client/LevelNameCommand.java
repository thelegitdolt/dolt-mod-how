package com.dolthhaven.dolt_mod_how.client;

import com.dolthhaven.dolt_mod_how.data.client.splash.AltverzSplash;
import com.dolthhaven.dolt_mod_how.data.client.splash.WMWSplash;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.Util;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class LevelNameCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("levelname")
                .then(nameCommand("wmw", "Where's My Water", WMWSplash.LEVEL_NAMES))
                .then(nameCommand("altverz", "altverz", AltverzSplash.LEVEL_NAMES)));
    }

    public static LiteralArgumentBuilder<CommandSourceStack> nameCommand(String game, String readableName, String[] names) {
        return Commands.literal(game).executes(command -> getRandomName(command, readableName, names));
    }

    private static int getRandomName(CommandContext<CommandSourceStack> sourceStack, String readableName, String[] names) {
        Component resultComponent = Component.literal("Your random %s level name is: %s".formatted(readableName, Util.getRandom(names, sourceStack.getSource().getLevel().random)));

        sourceStack.getSource().sendSuccess(() -> resultComponent, false);
        return 1;
    }


}
