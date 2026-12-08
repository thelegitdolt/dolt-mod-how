package com.dolthhaven.dolt_mod_how.client;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.server.commands.GiveCommand;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

public class ICommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context) {
        dispatcher.register(Commands.literal("i")
                .requires((p_137777_) -> p_137777_.hasPermission(2))
                .then(Commands.argument("item", ItemArgument.item(context))
                        .executes(command -> i(command, 1))
                        .then(Commands.argument("count", IntegerArgumentType.integer(1))
                                .executes((command) -> i(command, IntegerArgumentType.getInteger(command, "count"))

                ))));

    }

    private static int i(CommandContext<CommandSourceStack> command, int count) throws CommandSyntaxException {
        CommandSourceStack source = command.getSource();
        ServerPlayer player = command.getSource().getPlayer();
        if (player == null) return 1;

        return GiveCommand.giveItem(source, ItemArgument.getItem(command, "item"), List.of(player), count);
    }


}
