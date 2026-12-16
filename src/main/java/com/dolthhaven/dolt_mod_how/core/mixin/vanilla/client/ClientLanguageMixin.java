package com.dolthhaven.dolt_mod_how.core.mixin.vanilla.client;

import com.dolthhaven.dolt_mod_how.client.LangReplacerManager;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.resources.language.ClientLanguage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import java.util.HashMap;
import java.util.Map;

@Mixin(ClientLanguage.class)
public class ClientLanguageMixin {
    @ModifyArgs(method = "loadFrom", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/resources/language/ClientLanguage;<init>(Ljava/util/Map;ZLjava/util/Map;)V"))
    private static void modifyMapValues(Args args) {
        ImmutableMap<String, String> languageMap = args.get(0);
        Map<String, String> newLanguageMap = new HashMap<>();
        languageMap.forEach((component, translation) -> {
            newLanguageMap.put(component, LangReplacerManager.process(component, translation));
        });
        args.set(0, ImmutableMap.copyOf(newLanguageMap));
    }
}
