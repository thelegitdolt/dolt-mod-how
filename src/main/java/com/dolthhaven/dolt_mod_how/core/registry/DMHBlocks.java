package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;

public class DMHBlocks {
    public static final BlockSubRegistryHelper BLOCKS = DoltModHow.REGISTRY_HELPER.getBlockSubHelper();


    public static final DeferredBlock<Block> WAX_BLOCK = BLOCKS.createBlock("wax_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.HONEYCOMB_BLOCK)));


    public static class DMHBlockProps {

    }

}
