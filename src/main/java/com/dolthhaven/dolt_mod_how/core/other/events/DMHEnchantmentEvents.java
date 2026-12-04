package com.dolthhaven.dolt_mod_how.core.other.events;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHEnchantmentEffectComponents;
import com.dolthhaven.dolt_mod_how.core.util.DMHUtils;
import com.dolthhaven.dolt_mod_how.data.tag.DMHTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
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

    @SubscribeEvent
    public static void projectileImpact(ProjectileImpactEvent event) {
        if (event.getProjectile() instanceof ThrownTrident trident &&
                DMHUtils.getEnchantmentLevel(trident.getWeaponItem(), Enchantments.CHANNELING, trident.level().registryAccess()) > 0) {
            if (event.getRayTraceResult() instanceof BlockHitResult result) {
                Level level = trident.level();
                BlockPos pos = result.getBlockPos();
                if (!level.isThundering() || !level.canSeeSky(pos.above()))
                    return;

                if (level.getBlockState(pos).is(DMHTags.CHANNELS_LIGHTNING)) {
                    LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
                    if (bolt == null)
                        return;

                    bolt.moveTo(Vec3.atBottomCenterOf(pos.above()));
                    bolt.setCause(event.getProjectile().getOwner() instanceof ServerPlayer player ? player : null);
                    level.addFreshEntity(bolt);
                    level.playSound(null, pos, SoundEvents.TRIDENT_THUNDER.value(), SoundSource.WEATHER, 5.0F, 1.0F);
                }
            }
        }
    }
}
