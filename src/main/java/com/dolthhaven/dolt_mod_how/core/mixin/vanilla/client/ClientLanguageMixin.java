package com.dolthhaven.dolt_mod_how.core.mixin.vanilla.client;

import com.dolthhaven.dolt_mod_how.client.LangReplacerManager;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.resources.language.ClientLanguage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.HashMap;
import java.util.Map;

@Mixin(ClientLanguage.class)
public class ClientLanguageMixin {
    @ModifyArg(method = "loadFrom", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/resources/language/ClientLanguage;<init>(Ljava/util/Map;ZLjava/util/Map;)V"), index = 0)
    private static Map<String, String> modifyMapValues(Map<String, String> languageMap) {
        Map<String, String> newLanguageMap = new HashMap<>();
        languageMap.forEach((component, translation) -> {
            newLanguageMap.put(component, LangReplacerManager.process(component, translation, "en_us"));
        });
        return ImmutableMap.copyOf(newLanguageMap);
    }
}
