package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.enchantments.effects.RemoveMobEffect;
import com.dolthhaven.dolt_mod_how.common.enchantments.effects.SpawnManyParticlesEffect;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DMHEnchantmentEffects {
    public static final DeferredRegister<MapCodec<? extends EnchantmentEntityEffect>> ENTITY_EFFECTS = DeferredRegister
            .create(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE, DoltModHow.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends EnchantmentEntityEffect>, ?> REMOVE_EFFECT = ENTITY_EFFECTS
            .register("remove_effect", () -> RemoveMobEffect.REMOVE_MOB_EFFECT_CODEC);
    public static final DeferredHolder<MapCodec<? extends EnchantmentEntityEffect>, ?> SPAWN_MANY_PARTICLES = ENTITY_EFFECTS
            .register("spawn_many_particles", () -> SpawnManyParticlesEffect.CODEC);
}
