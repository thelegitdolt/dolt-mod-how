package com.dolthhaven.dolt_mod_how.core;

import com.dolthhaven.dolt_mod_how.client.other.DMHClientCompat;
import com.dolthhaven.dolt_mod_how.core.network.DMHPacketHandler;
import com.dolthhaven.dolt_mod_how.core.other.DMHTrackedData;
import com.dolthhaven.dolt_mod_how.core.other.DoltModHowDataUtil;
import com.dolthhaven.dolt_mod_how.core.other.dispensers.DoltModHowDispensers;
import com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks;
import com.dolthhaven.dolt_mod_how.core.registry.DMHItems;
import com.dolthhaven.dolt_mod_how.core.registry.DMHLoot;
import com.dolthhaven.dolt_mod_how.core.registry.DMHMobEffects;
import com.dolthhaven.dolt_mod_how.core.util.DMHUtils;
import com.dolthhaven.dolt_mod_how.data.DMHRecipes;
import com.dolthhaven.dolt_mod_how.data.DoltModHowLootTables;
import com.dolthhaven.dolt_mod_how.data.client.DMHBlockStatesGen;
import com.dolthhaven.dolt_mod_how.data.client.DMHItemModelsGen;
import com.dolthhaven.dolt_mod_how.data.client.DMHSplash;
import com.dolthhaven.dolt_mod_how.data.client.splash.AltverzSplash;
import com.dolthhaven.dolt_mod_how.data.client.splash.WMWSplash;
import com.dolthhaven.dolt_mod_how.data.tag.DMHBlockTags;
import com.dolthhaven.dolt_mod_how.data.tag.DMHEntityTags;
import com.dolthhaven.dolt_mod_how.data.tag.DMHItemTags;
import com.dolthhaven.dolt_mod_how.data.tag.DMHMobEffectTags;
import com.mojang.logging.LogUtils;
import com.teamabnormals.blueprint.client.screen.splash.SplashSerializers;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

@Mod(DoltModHow.MOD_ID)
public class DoltModHow {
    public static final String MOD_ID = "dolt_mod_how";
    public static final String GIT_URL = "https://github.com/thelegitdolt/dolt-mod-how";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);


    public DoltModHow(IEventBus bus, ModLoadingContext context, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, DMHConfig.COMMON_SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, DMHConfig.CLIENT_SPEC);

        bus.addListener(this::dataSetup);
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);

        DMHLoot.CONDITIONS.register(bus);
        DMHLoot.LOOT_MODIFIERS.register(bus);

        DMHMobEffects.MOB_EFFECTS.register(bus);
        DMHMobEffects.POTIONS.register(bus);
        DMHItems.ITEMS.register(bus);
        DMHBlocks.BLOCKS.register(bus);

        REGISTRY_HELPER.register(bus);

        DMHTrackedData.registerTrackedData();

        NeoForge.EVENT_BUS.register(this);
        SplashSerializers.register(rl("wmw"), WMWSplash.CODEC);
        SplashSerializers.register(rl("altverz"), AltverzSplash.CODEC);

        NeoForgeMod.enableMilkFluid();
    }

    private void dataSetup(GatherDataEvent event) {
        if (!DMHUtils.Constants.runData()) {
            return;
        }

        DataGenerator dataGen = event.getGenerator();
        PackOutput packOutput = dataGen.getPackOutput();
        boolean includeServer = event.includeServer();

        DMHBlockTags taggies = new DMHBlockTags(event);
        dataGen.addProvider(includeServer, taggies);
        dataGen.addProvider(includeServer, new DMHItemTags(event, taggies));
        dataGen.addProvider(includeServer, new DMHEntityTags(event));
        dataGen.addProvider(includeServer, new DMHMobEffectTags(event));
        dataGen.addProvider(includeServer, new DoltModHowLootTables(event));
        dataGen.addProvider(includeServer, new DMHRecipes(event));

        boolean includeClient = event.includeClient();
        dataGen.addProvider(includeClient, new DMHBlockStatesGen(event));
        dataGen.addProvider(includeClient, new DMHItemModelsGen(event));
        dataGen.addProvider(includeClient, new DMHSplash(event));
    }

    public void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DoltModHowDispensers.registerDispenseBehavior();
            DoltModHowDataUtil.registerData();
            DMHPacketHandler.register();
        });
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            DMHClientCompat.doCompat();
            DMHItems.setUpTabEditors();
        });
    }

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
