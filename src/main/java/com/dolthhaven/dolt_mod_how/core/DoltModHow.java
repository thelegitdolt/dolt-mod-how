package com.dolthhaven.dolt_mod_how.core;

import com.dolthhaven.dolt_mod_how.core.other.DMHTrackedData;
import com.dolthhaven.dolt_mod_how.core.other.DoltModHowDataUtil;
import com.dolthhaven.dolt_mod_how.core.other.dispensers.DoltModHowDispensers;
import com.dolthhaven.dolt_mod_how.core.registry.*;
import com.dolthhaven.dolt_mod_how.data.*;
import com.dolthhaven.dolt_mod_how.data.client.DMHBlockStatesGen;
import com.dolthhaven.dolt_mod_how.data.client.DMHItemModelsGen;
import com.dolthhaven.dolt_mod_how.data.client.DMHLangProvider;
import com.dolthhaven.dolt_mod_how.data.client.DMHSplash;
import com.dolthhaven.dolt_mod_how.data.client.splash.AltverzSplash;
import com.dolthhaven.dolt_mod_how.data.client.splash.WMWSplash;
import com.dolthhaven.dolt_mod_how.data.registries.DMHPaths;
import com.dolthhaven.dolt_mod_how.data.tag.*;
import com.mojang.logging.LogUtils;
import com.teamabnormals.blueprint.client.screen.splash.SplashSerializers;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

@Mod(DoltModHow.MOD_ID)
public class DoltModHow {
    public static final String MOD_ID = "dolt_mod_how";
    public static final String GIT_URL = "https://github.com/thelegitdolt/dolt-mod-how";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);


    public DoltModHow(IEventBus bus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, DMHConfig.COMMON_SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, DMHConfig.CLIENT_SPEC);

        bus.addListener(this::dataSetup);
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);

        bus.addListener(DMHRegistryRegistry::registerDatapackRegistries);

        DMHConditions.CONDITIONS.register(bus);
        DMHLootConditions.LOOT_CONDITIONS.register(bus);
        DMHEnchantmentEffectComponents.ENCHANTMENT_COMPONENT_TYPES.register(bus);
        DMHEnchantmentEffects.ENTITY_EFFECTS.register(bus);

        DMHLootModifiers.LOOT_MODIFIERS.register(bus);
        DMHDataComponents.DATA_COMPONENTS.register(bus);

        DMHMobEffects.MOB_EFFECTS.register(bus);
        DMHParticles.PARTICLES.register(bus);
        DMHCriteriaTriggers.TRIGGERS.register(bus);
        DMHMobEffects.POTIONS.register(bus);
        DMHSounds.HELPER.register(bus);
        DMHItems.ITEMS.register(bus);
        DMHBlocks.BLOCKS.register(bus);

        DMHTrackedData.registerTrackedData();

        SplashSerializers.register(rl("wmw"), WMWSplash.CODEC);
        SplashSerializers.register(rl("altverz"), AltverzSplash.CODEC);

        NeoForgeMod.enableMilkFluid();
    }

    public static Component translatable(String s) {
        return Component.translatable(s.formatted(MOD_ID));
    }

    private void dataSetup(GatherDataEvent event) {
        DataGenerator dataGen = event.getGenerator();
        boolean includeServer = event.includeServer();

        DMHBlockTags taggies = new DMHBlockTags(event);
        dataGen.addProvider(includeServer, taggies);
        dataGen.addProvider(includeServer, new DMHItemTags(event, taggies));
        dataGen.addProvider(includeServer, new DMHDataRegistries(event));
        dataGen.addProvider(includeServer, new DMHEntityTags(event));
        dataGen.addProvider(includeServer, new DMHDataRemolders(event));
        dataGen.addProvider(includeServer, new DMHMobEffectTags(event));
        dataGen.addProvider(includeServer, new DMHDatamapProvider(event));
        dataGen.addProvider(includeServer, new DoltModHowLootTables(event));
        dataGen.addProvider(includeServer, DMHAdvancements.create(event, event.getLookupProvider()));
        dataGen.addProvider(includeServer, new DMHRecipes(event));

        boolean includeClient = event.includeClient();
        dataGen.addProvider(includeClient, new DMHBlockStatesGen(event));
        dataGen.addProvider(includeClient, new DMHLangProvider(event));
        dataGen.addProvider(includeClient, new DMHItemModelsGen(event));
        dataGen.addProvider(includeClient, new DMHSplash(event));
    }

    public void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DoltModHowDispensers.registerDispenseBehavior();
            DoltModHowDataUtil.registerData();
        });
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            DMHItems.setUpTabEditors();
        });
    }

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
