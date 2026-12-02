package com.dolthhaven.dolt_mod_how.common.effect;

import com.dolthhaven.dolt_mod_how.core.util.DMHUtils;
import com.dolthhaven.dolt_mod_how.data.tag.DMHTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public class MimingMobEffect extends InstantenousMobEffect {
    public MimingMobEffect(MobEffectCategory category) {
        super(category, 0x99f0c2);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        LivingEntity victim = DMHUtils.getClosestEntityTo(entity, living -> !living.getActiveEffects().isEmpty() && living != entity);
        if (victim == null) return false;

        for (MobEffectInstance instance : victim.getActiveEffects()) {
            boolean canCopyEffect = BuiltInRegistries.MOB_EFFECT.getTag(DMHTags.MIMING_CANNOT_COPY).map(t -> !t.contains(instance.getEffect())).orElse(true);
            if (canCopyEffect && !instance.isInfiniteDuration()) {
                entity.addEffect(instance);
            }
        }
        return true;
    }
}
