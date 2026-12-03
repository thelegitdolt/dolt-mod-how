package com.dolthhaven.dolt_mod_how.common.enchantments.effects;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

public record RemoveMobEffect(Holder<MobEffect> effect) implements EnchantmentEntityEffect {
    public static final MapCodec<RemoveMobEffect> REMOVE_MOB_EFFECT_CODEC = RecordCodecBuilder.mapCodec(inst -> inst
            .group(RegistryFixedCodec.create(Registries.MOB_EFFECT).fieldOf("toRemove").forGetter(RemoveMobEffect::effect)).apply(inst, RemoveMobEffect::new)
    );

    @Override
    public void apply(ServerLevel serverLevel, int i, EnchantedItemInUse enchantedItemInUse, Entity entity, Vec3 vec3) {
        LivingEntity owner = enchantedItemInUse.owner();
        if (owner != null) {
            owner.removeEffect(effect());
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> codec() {
        return REMOVE_MOB_EFFECT_CODEC;
    }
}
