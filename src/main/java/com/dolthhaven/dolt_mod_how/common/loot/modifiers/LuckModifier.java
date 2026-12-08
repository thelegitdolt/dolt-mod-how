package com.dolthhaven.dolt_mod_how.common.loot.modifiers;

import com.dolthhaven.dolt_mod_how.core.registry.DMHCriteriaTriggers;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class LuckModifier extends LootModifier {
    public static final Supplier<MapCodec<LuckModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.mapCodec(inst -> codecStart(inst)
                    .and(ResourceLocation.CODEC.listOf().fieldOf("blacklist").forGetter(a -> a.blacklistTables))
                    .apply(inst, LuckModifier::new)));

    private final List<ResourceLocation> blacklistTables;

    protected LuckModifier(LootItemCondition[] conditionsIn, List<ResourceLocation> tables) {
        super(conditionsIn);
        this.blacklistTables = tables;
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext ctx) {
        if (ctx.hasParam(LootContextParams.BLOCK_STATE) || ctx.hasParam(LootContextParams.ATTACKING_ENTITY) || ctx.getLuck() == 0) return generatedLoot;

        Item clover = Consts.FOUR_LEAF_CLOVER.item();
        float luck = ctx.getLuck();
        int lootSize = generatedLoot.size(); if (lootSize == 0) return generatedLoot;

        RandomSource random = ctx.getRandom();
        ResourceLocation lootId = ctx.getQueriedLootTableId();
        if (lootId.getPath().startsWith("chests/") && !blacklistTables.contains(lootId)) {
            double addThirteenOdds = -0.33 * luck;


            if (luck < 0) {
                if (ctx.getParam(LootContextParams.THIS_ENTITY) instanceof ServerPlayer serverPlayer && ctx.getQueriedLootTableId().getPath().startsWith("chests/")) {
                    DMHCriteriaTriggers.GENERATE_LOOT_WITH_BAD_LUCK.get().trigger(serverPlayer);
                }

                for (int i = 0; i < weightedRound(-luck, random); i++) {
                    if (generatedLoot.isEmpty()) return generatedLoot;
                    ItemStack removedStack = generatedLoot.remove(random.nextInt(lootSize));

                    if (lootSize < 5 && removedStack.getCount() > 1) {
                        generatedLoot.add(removedStack.copyWithCount(removedStack.getCount() / 2));
                    }
                }

                if (ctx.getRandom().nextDouble() < addThirteenOdds) {
                    generatedLoot.add(Items.MUSIC_DISC_13.getDefaultInstance());
                }
            }

            if (luck > 0) {
                List<ItemStack> stacks = rollLootTableWithNoLuck(ctx.getLevel(), ctx);

                for (int i = 0; i < weightedRound(luck, random); i++) {
                    Util.getRandomSafe(stacks, random).ifPresent(stack -> {
                        if (lootSize < 5 && random.nextBoolean()) {
                            generatedLoot.add(stack);
                        } else {
                            generatedLoot.add(stack);
                        }
                    });
                }

                if (clover != null && luck > 0.8 && random.nextInt(3) == 0) {
                    generatedLoot.add(new ItemStack(clover));
                }
            }
        }
        return generatedLoot;
    }

    private static float weightedRound(float a, RandomSource random) {
        float floored = Mth.floor(a);
        float decimal = a - floored;
        return floored + (random.nextDouble() < decimal ? 1 : 0);
    }

    private static List<ItemStack> rollLootTableWithNoLuck(ServerLevel level, LootContext ctx) {
        float oldLuck = ctx.getLuck();
        LootParams lootParams = ctx.params;
        lootParams.luck = 0;

        List<ItemStack> items = new ArrayList<>();
        LootTable table = level.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE, ctx.getQueriedLootTableId()));

        table.getRandomItems(ctx, items::add);

        lootParams.luck = oldLuck;
        return items;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}
