package com.dolthhaven.dolt_mod_how.core.util;

import io.netty.channel.SingleThreadEventLoop;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Optional;

public class RegUtil {
    public static Item item(ResourceLocation location) {
        if (BuiltInRegistries.ITEM.keySet().contains(location)) {
            return BuiltInRegistries.ITEM.get(location);
        } else return null;
    }

    public static Optional<Item> item$(ResourceLocation location) {
        return Optional.ofNullable(item(location));
    }

    public static Item item(String namespace, String path) {
        return item(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    public static Holder<Item> itemHolder(ResourceLocation location) {
        return BuiltInRegistries.ITEM.getHolder(location).orElse(null);
    }

    public static Holder<Item> itemHolderOr(ResourceLocation location, Item item) {
        return BuiltInRegistries.ITEM.getHolder(location).orElse(item.builtInRegistryHolder());
    }


    public static Holder<Item> itemHolder(String namespace, String path) {
        return itemHolder(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    public static Optional<Block> block$(ResourceLocation location) {
        return Optional.ofNullable(block(location));
    }

    public static Block block(ResourceLocation location) {
        if (BuiltInRegistries.BLOCK.keySet().contains(location)) {
            return BuiltInRegistries.BLOCK.get(location);
        } else return null;
    }

    public static Holder<Block> blockHolder(ResourceLocation location) {
        return BuiltInRegistries.BLOCK.getHolder(location).orElse(null);
    }

    public static Holder<SoundEvent> soundHolder(ResourceLocation location) {
        return BuiltInRegistries.SOUND_EVENT.getHolder(location).orElse(null);
    }

    public static Block blockOrSlop(ResourceLocation location) {
        if (BuiltInRegistries.BLOCK.keySet().contains(location)) {
            return BuiltInRegistries.BLOCK.get(location);
        } else return Blocks.ACACIA_BUTTON;
    }

    public static Block block(String namespace, String path) {
        return block(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    public static ResourceLocation entityId(EntityType<?> entityType) {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType);
    }

    public static ResourceLocation itemId(Item item) {
        return BuiltInRegistries.ITEM.getKey(item);
    }

    public static ResourceLocation blockId(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }

    public static String blockNamespace(Block block) {
        return blockId(block).getNamespace();
    }

    public static String blockPath(Block block) {
        return blockId(block).getPath();
    }
}
