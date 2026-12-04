package com.dolthhaven.dolt_mod_how.core.util;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class DMHUtils {
    @Nullable
    public static LivingEntity getClosestEntityTo(Entity entity, Predicate<LivingEntity> entityPredicate) {
        Vec3 pos = entity.position();
        List<LivingEntity> effectiveEntities = entity.level().getEntitiesOfClass(LivingEntity.class,
                new AABB(pos, pos.add(1, 1, 1)).inflate(6, 6, 6), entityPredicate);
        return entity.level().getNearestEntity(effectiveEntities, TargetingConditions.DEFAULT,null,  pos.x, pos.y, pos.z);
    }

    public static int getEnchantmentLevel(ItemStack stack, ResourceKey<Enchantment> enchantment, RegistryAccess access) {
        Registry<Enchantment> registry = access.registryOrThrow(Registries.ENCHANTMENT);
        return registry.getHolder(enchantment).map(stack::getEnchantmentLevel).orElse(0);
    }
}
