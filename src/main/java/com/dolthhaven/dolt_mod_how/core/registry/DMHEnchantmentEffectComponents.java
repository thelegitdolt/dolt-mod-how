package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.TargetedConditionalEffect;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class DMHEnchantmentEffectComponents {
    public static final DeferredRegister.DataComponents ENCHANTMENT_COMPONENT_TYPES = DeferredRegister.createDataComponents(
            Registries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, DoltModHow.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<TargetedConditionalEffect<EnchantmentEntityEffect>>>> KILLED_MOB = ENCHANTMENT_COMPONENT_TYPES
            .registerComponentType("knife_bonus_damage", builder ->
                    builder.persistent(TargetedConditionalEffect.codec(EnchantmentEntityEffect.CODEC, LootContextParamSets.ENCHANTED_DAMAGE).listOf()));
}
