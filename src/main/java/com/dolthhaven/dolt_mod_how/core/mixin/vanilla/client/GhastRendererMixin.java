package com.dolthhaven.dolt_mod_how.core.mixin.vanilla.client;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.GhastRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Ghast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Locale;

@Mixin(GhastRenderer.class)
public class GhastRendererMixin {
    @Unique
    private static final String[] POULPOES = new String[]{"poulpo", "poulpster", "poulpenheim"};

    @ModifyReturnValue(method = "getTextureLocation(Lnet/minecraft/world/entity/monster/Ghast;)Lnet/minecraft/resources/ResourceLocation;", at = @At("RETURN"))
    private ResourceLocation sex(ResourceLocation original, @Local(argsOnly = true) Ghast ghast) {
        if (ghast.hasCustomName()) {
            for (String poulpoes : POULPOES) {
                if (ghast.getCustomName().toString().toLowerCase(Locale.ROOT).contains(poulpoes)) {
                    return chargingLocation(ghast.isCharging());
                }
            }
        }

        return original;
    }

    @Unique
    private ResourceLocation chargingLocation(boolean charging) {
        return DoltModHow.rl("textures/entity/ghast/poulpo" + (charging ? "_charging.png" : ".png"));
    }
}
