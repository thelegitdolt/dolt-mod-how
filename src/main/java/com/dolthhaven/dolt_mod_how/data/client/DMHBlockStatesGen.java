package com.dolthhaven.dolt_mod_how.data.client;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;

public class DMHBlockStatesGen extends BlueprintBlockStateProvider {
    public DMHBlockStatesGen(GatherDataEvent e) {
        super(e.getGenerator().getPackOutput(), DoltModHow.MOD_ID, e.getExistingFileHelper());
    }

    @Override
    protected void registerStatesAndModels() {
        block(WAX_BLOCK);
    }
}
