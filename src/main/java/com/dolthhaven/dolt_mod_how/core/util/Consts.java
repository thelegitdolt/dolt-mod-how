package com.dolthhaven.dolt_mod_how.core.util;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

public class Consts {
    public record ModId(String id) {
        public boolean loaded() {
            return ModList.get().isLoaded(id);
        }

        public ResourceLocation rl(String path) {
            return ResourceLocation.fromNamespaceAndPath(id, path);
        }

        public MutableComponent translatable(String path) {
            return Component.translatable(path.formatted(id));
        }

        public ModLoadedCondition requiresLoaded() {
            return new ModLoadedCondition(id);
        }

        public ModResource resource(String path) {
            return new ModResource(rl(path));
        }
    }

    public record ModResource(ResourceLocation loc) {
        public boolean exists() {
            return ModList.get().isLoaded(loc.getNamespace());
        }

        public Item item() {
            return RegUtil.item(loc);
        }

        public Block block() {
            return RegUtil.block(loc);
        }

        public Holder<Item> itemHolder() {
            return RegUtil.itemHolder(loc);
        }

        public Holder<Block> blockHolder() {
            return RegUtil.blockHolder(loc);
        }

        public <V> V as(Registry<V> register) {
            return register.get(loc);
        }

        public boolean is(Entity entity) {
            return RegUtil.entityId(entity.getType()).equals(loc());
        }

        public boolean is(ItemStack stack) {
            Item item = item();
            if (item == null) return false;
            return stack.is(item);
        }

        public boolean is(BlockState state) {
            Block block = block();
            if (block == null) return false;
            return state.is(block());
        }
    }
}
