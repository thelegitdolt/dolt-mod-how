package com.dolthhaven.dolt_mod_how.core.mixin.vanilla.client;

import com.dolthhaven.dolt_mod_how.client.LangReplacerManager;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.resources.language.ClientLanguage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.BiConsumer;

@Mixin(ClientLanguage.class)
public class ClientLanguageMixin {
    @ModifyArg(method = "appendFrom(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/locale/Language;loadFromJson(Ljava/io/InputStream;Ljava/util/function/BiConsumer;Ljava/util/function/BiConsumer;)V"), index = 1)
    private static BiConsumer<String, String> modifyMapValues(BiConsumer<String, String> output, @Local(argsOnly = true) String languageName) {
        return (s1, s2) -> {
            output.accept(s1, LangReplacerManager.process(s1, s2, languageName));
        };
    }
}
