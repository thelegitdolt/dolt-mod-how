package com.dolthhaven.dolt_mod_how.core.mixin.vanilla;

import com.dolthhaven.dolt_mod_how.core.DMHConfig;
import com.dolthhaven.dolt_mod_how.data.tag.DMHTags;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class BlockMixin {
    @Inject(method = "canBeReplaced*", at = @At("HEAD"), cancellable = true)
    private void replaceMossCarpet(BlockState state, @Coerce Object o, CallbackInfoReturnable<Boolean> cir) {
        if (!DMHConfig.COMMON.replaceableMossCarpet.get()) {
            return;
        }

        if (state.is(DMHTags.REPLACEABLE)) {
            cir.setReturnValue(true);
        }
    }
}
