package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.PathInDir;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

public class DMHRegistryRegistry {
    public static final ResourceKey<Registry<PathInDir>> PATHS = ResourceKey.createRegistryKey(
            DoltModHow.rl("path_in_dir"));

    public static void registerDatapackRegistries(DataPackRegistryEvent.NewRegistry event) {
        event.dataPackRegistry(
                DMHRegistryRegistry.PATHS,
                PathInDir.DIRECT_CODEC,
                PathInDir.DIRECT_CODEC,
                RegistryBuilder::create
        );
    }
}
