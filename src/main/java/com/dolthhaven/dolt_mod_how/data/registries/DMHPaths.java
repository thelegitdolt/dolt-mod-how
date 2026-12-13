package com.dolthhaven.dolt_mod_how.data.registries;

import com.dolthhaven.dolt_mod_how.common.PathInDir;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

import java.nio.file.Path;

public class DMHPaths {
    public static final ResourceKey<PathInDir> CONFIG = PathInDir.key(DoltModHow.rl("config"));
    public static final ResourceKey<PathInDir> LOG = PathInDir.key(DoltModHow.rl("log"));
    public static final ResourceKey<PathInDir> LATEST_LOG = PathInDir.key(DoltModHow.rl("latest_log"));
    public static final ResourceKey<PathInDir> RESOURCE_PACKS = PathInDir.key(DoltModHow.rl("resourcepacks"));

    public static void buildPaths(BootstrapContext<PathInDir> context) {
        context.register(CONFIG, new PathInDir(Path.of("config")));
        context.register(LOG, new PathInDir(Path.of("log")));
        context.register(LATEST_LOG, new PathInDir(Path.of("log/latest.log")));
        context.register(RESOURCE_PACKS, new PathInDir(Path.of("resourcepacks")));
    }
}
