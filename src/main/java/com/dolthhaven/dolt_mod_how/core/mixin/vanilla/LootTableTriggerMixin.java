package com.dolthhaven.dolt_mod_how.core.mixin.vanilla;

import com.dolthhaven.dolt_mod_how.core.registry.DMHCriteriaTriggers;
import net.minecraft.advancements.critereon.LootTableTrigger;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LootTableTrigger.class)
public class LootTableTriggerMixin {
    @Inject(method = "trigger", at = @At("HEAD"))
    private void hi(ServerPlayer player, ResourceKey<LootTable> lootTable, CallbackInfo ci) {
        if (player.getLuck() < 0 && lootTable.location().getPath().startsWith("chests/")) {
            DMHCriteriaTriggers.GENERATE_LOOT_WITH_BAD_LUCK.get().trigger(player);
        }
    }
}
