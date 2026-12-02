package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DMHCriteriaTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, DoltModHow.MOD_ID);

    public static final DeferredHolder<CriterionTrigger<?>, PlayerTrigger> GENERATE_LOOT_WITH_BAD_LUCK = TRIGGERS.register("generate_loot_with_bad_luck", PlayerTrigger::new);
}
