package com.dolthhaven.dolt_mod_how.common;

import com.dolthhaven.dolt_mod_how.core.registry.DMHRegistryRegistry;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.io.File;
import java.nio.file.Path;

public record PathInDir(Path path) {

    public static final Codec<PathInDir> DIRECT_CODEC = RecordCodecBuilder.create(inst -> inst.group(
        Codec.STRING.xmap(str -> {
            String[] folders = str.split("/", 2);
            return Path.of(folders[0], folders.length > 1 ? folders[1].split("/") : new String[]{});
        }, path -> fileConversion(path.toFile(), "")).fieldOf("path").forGetter(PathInDir::path)
    ).apply(inst, PathInDir::new));
            ;

    public static String fileConversion(File file, String pathName) {
        if (file == null) return pathName;
        pathName = file.getName() + (pathName.isEmpty() ? "" : "/") + pathName;
        return fileConversion(file.getParentFile(), pathName);
    }

    public static ResourceKey<PathInDir> key(ResourceLocation location) {
        return ResourceKey.create(DMHRegistryRegistry.PATHS, location);
    }
}
