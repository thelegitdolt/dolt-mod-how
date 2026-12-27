package com.dolthhaven.dolt_mod_how.core.mixin.vanilla;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(WaterAnimal.class)
public abstract class WaterAnimalMixin extends LivingEntity {
    @Override
    public void onAboveBubbleCol(boolean downwards) {}

    @Override
    public void onInsideBubbleColumn(boolean downwards) {}

    protected WaterAnimalMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }
}
