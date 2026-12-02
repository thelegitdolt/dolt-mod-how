package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.loot.condition.TrichotomyLootCondition;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DMHLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS = DeferredRegister.create(BuiltInRegistries.LOOT_CONDITION_TYPE, DoltModHow.MOD_ID);

    public static final DeferredHolder<LootItemConditionType, ?> TRICHOTOMY = LOOT_CONDITIONS.register("trichotomy", () -> new LootItemConditionType(TrichotomyLootCondition.CODEC));
}
