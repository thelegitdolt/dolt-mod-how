package com.dolthhaven.dolt_mod_how.common.effect;

import com.dolthhaven.dolt_mod_how.core.util.DMHUtils;
import com.dolthhaven.dolt_mod_how.data.tag.DMHTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashSet;
import java.util.Set;

public class GenerosityMobEffect extends InstantenousMobEffect {
    public GenerosityMobEffect(MobEffectCategory category) {
        super(category, 0xff6969);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        LivingEntity victim = DMHUtils.getClosestEntityTo(entity, e -> e != entity);
        if (victim == null) return false;

        Set<Holder<MobEffect>> toRemove = new HashSet<>();
        for (MobEffectInstance instance : entity.getActiveEffects()) {
            boolean canShareEffect = BuiltInRegistries.MOB_EFFECT.getTag(DMHTags.GENEROSITY_CANNOT_SHARE).map(t -> !t.contains(instance.getEffect())).orElse(true);

            if (canShareEffect && !instance.isInfiniteDuration()) {
                victim.addEffect(instance);
                toRemove.add(instance.getEffect());

                if (amplifier == 0) break;
            }
        }

        toRemove.forEach(entity::removeEffect);
        return true;
    }
}
