package com.dolthhaven.dolt_mod_how.client;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.locale.Language;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.apache.commons.lang3.mutable.MutableInt;

import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class LangReplacerManager extends SimpleJsonResourceReloadListener {
    public static final LangReplacerManager INSTANCE = new LangReplacerManager();
    public static final Map<ResourceLocation, LangReplacer> ALL_REPLACERS = new HashMap<>();

    public LangReplacerManager() {
        super(new Gson(), "lang_replacers");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> allJsons, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        ALL_REPLACERS.clear();
        MutableInt failCount = new MutableInt(0);
        MutableInt successCount = new MutableInt(0);
        DoltModHow.LOGGER.info("Found {} lang replacers, starting load", allJsons.size());

        for (Map.Entry<ResourceLocation, JsonElement> jsonFile : allJsons.entrySet()) {
            DataResult<LangReplacer> dataResult = LangReplacer.CODEC.parse(JsonOps.INSTANCE, jsonFile.getValue());
            dataResult.ifError(error -> {
                DoltModHow.LOGGER.warn("LangReplacer with path {} is broken due to {}", jsonFile.getKey(), error.message());
                failCount.add(1);
            });
            dataResult.ifSuccess(rep ->{
                successCount.add(1);
                ALL_REPLACERS.put(jsonFile.getKey(), rep);
            });
        }
        DoltModHow.LOGGER.info("Successfully loaded {} lang replacers, failed to load {}", successCount, failCount);
        Minecraft.getInstance().getLanguageManager().onResourceManagerReload(resourceManager);
    }

    public static String process(String component, String translation, String locale) {
        String string = translation;
        for (LangReplacer rep : ALL_REPLACERS.values()) {
            string = rep.process(component, string, locale);
        }
        return string;
    }

    public record LangReplacer(String from, String to, String locale, List<Pattern> checker) {
        public static final Codec<LangReplacer> CODEC = RecordCodecBuilder.create(inst -> inst
                .group(Codec.STRING.fieldOf("from").forGetter(LangReplacer::from),
                        Codec.STRING.fieldOf("to").forGetter(LangReplacer::to),
                        Codec.STRING.optionalFieldOf("locale", "en_us").forGetter(LangReplacer::to),
                        Codec.STRING.xmap(Pattern::compile, Pattern::pattern).listOf().optionalFieldOf("regex", List.of()).forGetter(LangReplacer::checker))
                .apply(inst, LangReplacer::new));

        public String process(String component, String translation, String locale) {
            if (preconditions(component, translation, locale)) {
                return translation.replace(from, to);
            }

            return translation;
        }

        private boolean preconditions(String component, String translation, String locale) {
            if (!locale.equals(locale())) return false;
            if (checker.isEmpty()) return true; 

            for (Pattern pattern : checker()) {
                if (pattern.matcher(component).find()) {
                    return true;
                }
            }
            return false;
        }
    }
}
