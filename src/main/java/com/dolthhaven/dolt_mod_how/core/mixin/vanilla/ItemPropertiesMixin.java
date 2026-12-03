package com.dolthhaven.dolt_mod_how.core.mixin.vanilla;

import com.dolthhaven.dolt_mod_how.common.item.RecoveryCompassItem;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemProperties.class)
public class ItemPropertiesMixin {
    @ModifyReturnValue(method = "lambda$static$12(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/core/GlobalPos;", at = @At("RETURN"))
    private static GlobalPos thing(GlobalPos original, @Local(argsOnly = true) ItemStack stack) {
        if (RecoveryCompassItem.isLocked(stack)) {
            return RecoveryCompassItem.getLockedPosition(stack);
        }
        return original;
    }
}
