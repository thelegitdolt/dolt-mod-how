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

import java.util.List;

public class Consts {
    public static final ModId ALEXS_CAVES = new ModId("alexscaves");
    public static final ModId ATMOSPHERIC = new ModId("atmospheric");
    public static final ModId BLASTED_BARRENS = new ModId("blasted_barrens");
    public static final ModId BREWING_AND_CHEWING = new ModId("brewinandchewin");


    public static final ModId DOOM_AND_GLOOM = new ModId("doom_and_gloom");
    public static final ModId ENVIRONMENTAL = new ModId("environmental");
    public static final ModId FARMERS_DELIGHT = new ModId("farmersdelight");
    public static final ModId MOWZIES_MOBS = new ModId("mowziesmobs");
    public static final ModId NEAPOLITAN = new ModId("neapolitan");
    public static final ModId UPGRADE_AQUATIC = new ModId("upgrade_aquatic");
    public static final ModId WOODWORKS = new ModId("woodworks");

    public static final ModId BUZZIER_BEES = new ModId("buzzier_bees");
    public static final ModId CAVERNS_AND_CHASMS = new ModId("caverns_and_chasms");

    public static final ModId MINECRAFT = new ModId("minecraft");


    public static final ModId SPAWN = new ModId("spawn");
    public static final ModId SPECIES = new ModId("species");
    public static final ModId WINDSWEPT = new ModId("windswept");
    public static final ModId WILDER_FLOWERS = new ModId("wilderflowers");

    public static final ModResource AWKWARD = MINECRAFT.resource("awkward");
    public static final ModResource WATER_POTION = MINECRAFT.resource("water");

    public static final ModResource ZIRCONIA = CAVERNS_AND_CHASMS.resource("zirconia");
    public static final ModResource FOUR_LEAF_CLOVER = BUZZIER_BEES.resource("four_leaf_clover");

    public static final ModResource FALLEN_LEAVES = SPAWN.resource("fallen_leaves");

    public static final ModResource ALPHACENE_MOSS_CARPET = SPECIES.resource("alphacene_moss_carpet");
    public static final ModResource DRY_MOSS_CARPET = WINDSWEPT.resource("dry_moss_carpet");
    public static final ModResource RED_ALGAE_CARPET = SPAWN.resource("red_algae_carpet");

    public static final ModResource MOODY_WILDFLOWERS = WILDER_FLOWERS.resource("moody_wildflowers");
    public static final ModResource CHEERY_WILDFLOWERS = WILDER_FLOWERS.resource("cheery_wildflowers");
    public static final ModResource HOPEFUL_WILDFLOWERS = WILDER_FLOWERS.resource("hopeful_wildflowers");

    public static boolean runData() {
        for (ModId mod : new ModId[]{ALEXS_CAVES, ATMOSPHERIC, BLASTED_BARRENS, NEAPOLITAN, UPGRADE_AQUATIC, ENVIRONMENTAL, MOWZIES_MOBS, DOOM_AND_GLOOM, WOODWORKS, BREWING_AND_CHEWING}) {
            if (!mod.loaded()) {
                return false;
            }
        }
        return true;
    }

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
