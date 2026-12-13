package com.dolthhaven.dolt_mod_how.client;

import com.dolthhaven.dolt_mod_how.common.PathInDir;
import com.dolthhaven.dolt_mod_how.core.registry.DMHRegistryRegistry;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.Util;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.server.command.EnumArgument;

import java.io.File;
import java.nio.file.Path;

public class OpenFolderCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context) {
        dispatcher.register(Commands.literal("open")
                .requires(cs -> cs.hasPermission(0))
                .then(Commands.argument("path", ResourceArgument.resource(context, DMHRegistryRegistry.PATHS)).executes(OpenFolderCommand::openFile)));
    }

    private static int openFile(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        final Holder.Reference<PathInDir> path = ResourceArgument.getResource(context, "path", DMHRegistryRegistry.PATHS);

        File file = FMLPaths.GAMEDIR.get().resolve(path.value().path()).toFile();

        Util.getPlatform().openFile(file);
        return 0;
    }

    enum Paths {
        DATA(Path.of("config", "openloader", "data"), true),
        RESOURCE(Path.of("config", "openloader", "resources"), true),
        CONFIG(Path.of("config")),
        LOGS(Path.of("logs")),
        LATEST_LOG(Path.of("logs", "latest.log")),
        MODS(Path.of("mods")),
        RESOURCE_PACK(Path.of("resourcepacks"));

        final Path toOpen;
        final boolean reqOpenLoad;

        Paths(Path toOpen, boolean reqOpenLoad) {
            this.toOpen = toOpen;
            this.reqOpenLoad = reqOpenLoad;
        }

        Paths(Path toOpen) {
            this(toOpen, false);
        }
    }
}
