package com.dolthhaven.dolt_mod_how.core.other.events;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHEnchantmentEffectComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = DoltModHow.MOD_ID)
public class DMHEnchantmentEvents {
    @SubscribeEvent
    public static void killEntityWithEnchantedApply(LivingDeathEvent event) {
        if (event.getSource().getEntity() instanceof LivingEntity killer && killer.level() instanceof ServerLevel world) {
            LivingEntity victim = event.getEntity();
            ItemStack stack = killer.getWeaponItem();
            EnchantmentHelper.runIterationOnItem(stack, EquipmentSlot.MAINHAND, killer, (enchant, enchantLevel, itemInUse) -> {
                doOnKillEffectWithItemSource(world, killer, victim, event.getSource(), stack);
            });
        }
    }

    public static void doOnKillEffectWithItemSource(ServerLevel level, LivingEntity killer, LivingEntity victim, DamageSource damageSource, ItemStack stackSource) {
        if (stackSource != null) {
            EnchantmentHelper.runIterationOnItem(stackSource, EquipmentSlot.MAINHAND, killer, (enchant, enchantLevel, enchantedItem) -> {
                doKilledMob(enchant.value(), level, enchantLevel, enchantedItem, EnchantmentTarget.VICTIM, victim, damageSource);
                doKilledMob(enchant.value(), level, enchantLevel, enchantedItem, EnchantmentTarget.ATTACKER, victim, damageSource);
            });
        }
    }

    public static void doKilledMob(Enchantment enchantment, ServerLevel level, int enchantmentLevel, EnchantedItemInUse item, EnchantmentTarget target, Entity victim, DamageSource damageSource) {
        for (TargetedConditionalEffect<EnchantmentEntityEffect> effects : enchantment.getEffects(DMHEnchantmentEffectComponents.KILLED_MOB.get())) {
            if (target == effects.affected()) {
                Enchantment.doPostAttack(effects, level, enchantmentLevel, item, victim, damageSource);
            }
        }
    }
}
