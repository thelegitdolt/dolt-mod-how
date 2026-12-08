package com.dolthhaven.dolt_mod_how.common.loot.condition;

import com.dolthhaven.dolt_mod_how.core.registry.DMHLootConditions;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public record TrichotomyLootCondition(List<Holder<Block>> blocks, List<TagKey<Block>> blockTags, List<Holder<Block>> exclude) implements LootItemCondition {
    public static final MapCodec<TrichotomyLootCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            RegistryFixedCodec.create(Registries.BLOCK).listOf().optionalFieldOf("blocks", List.of()).forGetter(TrichotomyLootCondition::blocks),
            TagKey.codec(Registries.BLOCK).listOf().optionalFieldOf("blockTags", List.of()).forGetter(TrichotomyLootCondition::blockTags),
            RegistryFixedCodec.create(Registries.BLOCK).listOf().optionalFieldOf("exclude", List.of()).forGetter(TrichotomyLootCondition::exclude)
    ).apply(inst, TrichotomyLootCondition::new));

    @Override
    public LootItemConditionType getType() {
        return DMHLootConditions.TRICHOTOMY.get();
    }

    @Override
    public boolean test(LootContext lootContext) {
        BlockState state = lootContext.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state != null) {
            Holder<Block> block = state.getBlockHolder();
            if (exclude().contains(block)) {
                return false;
            }
            else {
                for (TagKey<Block> blockTag : blockTags()) {
                    if (state.is(blockTag)) {
                        return true;
                    }
                }

                if (blocks().contains(block)) {
                    return true;
                }
            }
        }
        return false;
    }
}
