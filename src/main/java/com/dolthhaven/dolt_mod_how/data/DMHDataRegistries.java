package com.dolthhaven.dolt_mod_how.data;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHRegistryRegistry;
import com.dolthhaven.dolt_mod_how.data.registries.DMHPaths;
import net.minecraft.core.RegistrySetBuilder;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;

public class DMHDataRegistries extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder REGISTRIES = new RegistrySetBuilder()
            .add(DMHRegistryRegistry.PATHS, DMHPaths::buildPaths);

    public DMHDataRegistries(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), REGISTRIES, Set.of(DoltModHow.MOD_ID));
    }
}