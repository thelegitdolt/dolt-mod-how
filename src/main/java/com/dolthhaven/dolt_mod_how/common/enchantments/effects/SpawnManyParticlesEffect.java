package com.dolthhaven.dolt_mod_how.common.enchantments.effects;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.item.enchantment.effects.SpawnParticlesEffect;
import net.minecraft.world.phys.Vec3;

public record SpawnManyParticlesEffect(SpawnParticlesEffect particles, LevelBasedValue value) implements EnchantmentEntityEffect {
    public static final MapCodec<SpawnManyParticlesEffect> CODEC = RecordCodecBuilder.mapCodec(inst ->
        inst.group(SpawnParticlesEffect.CODEC.fieldOf("particle").forGetter(SpawnManyParticlesEffect::particles),
                LevelBasedValue.CODEC.fieldOf("repeat").forGetter(SpawnManyParticlesEffect::value))
                .apply(inst, SpawnManyParticlesEffect::new));

    @Override
    public void apply(ServerLevel serverLevel, int enchantLevel, EnchantedItemInUse enchantedItemInUse, Entity entity, Vec3 vec3) {
        for (int i = 0; i < this.value.calculate(enchantLevel); i++) {
            this.particles().apply(serverLevel, enchantLevel, enchantedItemInUse, entity, vec3);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> codec() {
        return CODEC;
    }
}
