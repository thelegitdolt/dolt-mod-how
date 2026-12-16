package com.dolthhaven.dolt_mod_how.client;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.Map;

public class LangReplacerManager extends SimpleJsonResourceReloadListener {
    public static final LangReplacerManager INSTANCE = new LangReplacerManager();
    public static final Map<ResourceLocation, LangReplacer> ALL_REPLACERS = new HashMap<>();

    public LangReplacerManager() {
        super(new Gson(), "lang_replacers");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> allJsons, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        ALL_REPLACERS.clear();
        for (Map.Entry<ResourceLocation, JsonElement> jsonFile : allJsons.entrySet()) {
            ALL_REPLACERS.put(jsonFile.getKey(), LangReplacer.CODEC.parse(JsonOps.INSTANCE, jsonFile.getValue()).getOrThrow());
        }
    }

    public static String process(String component, String translation) {
        String string = translation;
        for (LangReplacer rep : ALL_REPLACERS.values()) {
            string = rep.process(component, string);
        }
        return string;
    }

    public record LangReplacer(String from, String to) {
        public static final Codec<LangReplacer> CODEC = RecordCodecBuilder.create(inst -> inst
                .group(Codec.STRING.fieldOf("from").forGetter(LangReplacer::from),
                        Codec.STRING.fieldOf("to").forGetter(LangReplacer::to)).apply(inst, LangReplacer::new));

        public String process(String component, String translation) {
            return translation.replace(from, to);
        }


    }
}
