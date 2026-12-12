package com.dolthhaven.dolt_mod_how.core.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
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

import java.util.List;

public class Consts {
    public static final ModId C = new ModId("c");

    public static final ModId FARMERS_DELIGHT = new ModId("farmersdelight");

    public static final ModId BUZZIER_BEES = new ModId("buzzier_bees");
    public static final ModId CAVERNS_AND_CHASMS = new ModId("caverns_and_chasms");

    public static final ModId MINECRAFT = new ModId("minecraft");
    public static final ModId OPENLOADER = new ModId("openloader");
    public static final ModId SPAWN = new ModId("spawn");
    public static final ModId SPECIES = new ModId("species");
    public static final ModId SUPPLEMENTARIES = new ModId("supplementaries");
    public static final ModId WINDSWEPT = new ModId("windswept");
    public static final ModId WILDER_FLOWERS = new ModId("wilderflowers");

    public static final ModResource AWKWARD = MINECRAFT.resource("awkward");
    public static final ModResource WATER_POTION = MINECRAFT.resource("water");
    public static final ModResource MUNDANE_POTION = MINECRAFT.resource("mundane");

    public static final ModResource ZIRCONIA = CAVERNS_AND_CHASMS.resource("zirconia");
    public static final ModResource FOUR_LEAF_CLOVER = BUZZIER_BEES.resource("four_leaf_clover");

    public static final ModResource FALLEN_LEAVES = SPAWN.resource("fallen_leaves");

    public static final ModResource ALPHACENE_MOSS_CARPET = SPECIES.resource("alphacene_moss_carpet");
    public static final ModResource DRY_MOSS_CARPET = WINDSWEPT.resource("dry_moss_carpet");
    public static final ModResource RED_ALGAE_CARPET = SPAWN.resource("red_algae_carpet");

    public static final ModResource MOODY_WILDFLOWERS = WILDER_FLOWERS.resource("moody_wildflowers");
    public static final ModResource CHEERY_WILDFLOWERS = WILDER_FLOWERS.resource("cheery_wildflowers");
    public static final ModResource HOPEFUL_WILDFLOWERS = WILDER_FLOWERS.resource("hopeful_wildflowers");


    //fd
    public static final ModResource RICH_SOIL_FARMLAND = FARMERS_DELIGHT.resource("rich_soil_farmland");
    public static final ModResource RICH_SOIL = FARMERS_DELIGHT.resource("rich_soil");
    public static final ModResource RAKED_GRAVEL = SUPPLEMENTARIES.resource("raked_gravel");

    public static final List<ResourceLocation> SHOULD_MAKE_REPLACEABLE = List
            .of(HOPEFUL_WILDFLOWERS.loc, CHEERY_WILDFLOWERS.loc, MOODY_WILDFLOWERS.loc, FALLEN_LEAVES.loc, ALPHACENE_MOSS_CARPET.loc, DRY_MOSS_CARPET.loc, RED_ALGAE_CARPET.loc);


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
        public static final Codec<ModResource> CODEC = ResourceLocation.CODEC.xmap(ModResource::new, ModResource::loc).stable();

        public boolean exists() {
            return ModList.get().isLoaded(loc.getNamespace());
        }

        public Item item() {
            return RegUtil.item(loc);
        }

        public Item itemOr(Item other) {
            Item item = item();
            return item == null ? other : item;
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
