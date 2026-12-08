package com.dolthhaven.dolt_mod_how.client;

import com.dolthhaven.dolt_mod_how.core.util.Consts;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.Util;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.server.command.EnumArgument;

import java.io.File;
import java.nio.file.Path;

public class OpenFolderCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("open")
                .requires(cs -> cs.hasPermission(0))
                .then(Commands.argument("folder", EnumArgument.enumArgument(Paths.class)).executes(OpenFolderCommand::openFile)));
    }

    private static int openFile(CommandContext<CommandSourceStack> context) {
        final Paths path = context.getArgument("folder", Paths.class);

        if (path.reqOpenLoad && !Consts.OPENLOADER.loaded()) return 1;

        File file = FMLPaths.GAMEDIR.get().resolve(path.toOpen).toFile();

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
