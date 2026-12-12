package com.dolthhaven.dolt_mod_how.data.registries;

import com.dolthhaven.dolt_mod_how.common.PathInDir;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

import java.nio.file.Path;

public class DMHPaths {
    public static final ResourceKey<PathInDir> CONFIG = PathInDir.key(DoltModHow.rl("config"));

    public static void buildPaths(BootstrapContext<PathInDir> context) {
        context.register(CONFIG, new PathInDir(Path.of("config")));
    }
}
