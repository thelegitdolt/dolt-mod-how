package com.dolthhaven.dolt_mod_how.data.tag;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = DoltModHow.MOD_ID)
public class DMHDatamaps {
    public static final DataMapType<Block, Consts.ModResource> HOE_UNTILL_MAP = DataMapType
            .builder(DoltModHow.rl("hoe_untill_map"), Registries.BLOCK, Consts.ModResource.CODEC)
            .build();

    @SubscribeEvent
    public static void registerDataMaps(RegisterDataMapTypesEvent event) {
        event.register(HOE_UNTILL_MAP);
    }
}
