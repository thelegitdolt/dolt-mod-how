package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.effect.GenerosityMobEffect;
import com.dolthhaven.dolt_mod_how.common.effect.MimingMobEffect;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.util.DMHUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DMHMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, DoltModHow.MOD_ID);
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(BuiltInRegistries.POTION, DoltModHow.MOD_ID);

    public static final DeferredHolder<MobEffect, MobEffect> MIMING = MOB_EFFECTS.register("miming", () ->
            new MimingMobEffect(MobEffectCategory.NEUTRAL));
    public static final DeferredHolder<MobEffect, MobEffect> GENEROSITY = MOB_EFFECTS.register("generosity", () ->
            new GenerosityMobEffect(MobEffectCategory.NEUTRAL));

    public static final DeferredHolder<Potion, Potion> NORMAL_MIMING = POTIONS.register("miming",
            () -> new Potion("miming", new MobEffectInstance(MIMING)));
    public static final DeferredHolder<Potion, Potion> NORMAL_GENEROSITY = POTIONS.register("generosity",
            () -> new Potion("generosity", new MobEffectInstance(GENEROSITY)));

    public static void registerBrewingRecipes() {
        Item item = DMHUtils.getPotentialItem(DMHUtils.Constants.ZIRCONIA);
        if (item == null) {
            item = Items.SCULK;
        }

//        DataUtil.addMix(Potions.AWKWARD, item, NORMAL_MIMING.get());
//        DataUtil.addMix(NORMAL_MIMING.get(), Items.GLOWSTONE_DUST, MIMING_STRONG.get());
//
//        DataUtil.addMix(NORMAL_MIMING.get(), Items.FERMENTED_SPIDER_EYE, NORMAL_GENEROSITY.get());
//        DataUtil.addMix(MIMING_STRONG.get(), Items.FERMENTED_SPIDER_EYE, STRONG_GENEROSITY.get());
    }
}
