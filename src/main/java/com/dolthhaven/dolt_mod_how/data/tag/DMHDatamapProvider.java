package com.dolthhaven.dolt_mod_how.data.tag;

import com.dolthhaven.dolt_mod_how.core.util.Consts;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static com.dolthhaven.dolt_mod_how.core.util.RegUtil.blockId;

public class DMHDatamapProvider extends DataMapProvider {
    public DMHDatamapProvider(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(DMHDatamaps.HOE_UNTILL_MAP)
                .add(key(Blocks.FARMLAND), id(Blocks.DIRT), false)
                .add(key(Consts.RICH_SOIL_FARMLAND), Consts.RICH_SOIL, false, Consts.FARMERS_DELIGHT.requiresLoaded())
                .add(key(Consts.RAKED_GRAVEL), id(Blocks.GRAVEL), false, Consts.SUPPLEMENTARIES.requiresLoaded());
    }

    private static ResourceKey<Block> key(Block block) {
        return ResourceKey.create(Registries.BLOCK, blockId(block));
    }

    private static ResourceKey<Block> key(Consts.ModResource block) {
        return ResourceKey.create(Registries.BLOCK, block.loc());
    }

    private static Consts.ModResource id(Block block) {
        return new Consts.ModResource(blockId(block));
    }
}