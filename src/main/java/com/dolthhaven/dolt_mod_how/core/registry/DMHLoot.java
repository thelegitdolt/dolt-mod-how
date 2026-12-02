package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.loot.condition.TrichotomyLootCondition;
import com.dolthhaven.dolt_mod_how.common.loot.modifiers.DropSelfLootModifier;
import com.dolthhaven.dolt_mod_how.common.loot.modifiers.LuckModifier;
import com.dolthhaven.dolt_mod_how.common.loot.modifiers.RemoveItemLootModifier;
import com.dolthhaven.dolt_mod_how.core.DMHConfig;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.teamabnormals.blueprint.core.api.conditions.ConfigValueCondition;
import com.teamabnormals.blueprint.core.util.DataUtil;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class DMHLoot {
    public static final DeferredRegister<MapCodec<? extends ICondition>> CONDITIONS = DeferredRegister.create(NeoForgeRegistries.CONDITION_SERIALIZERS, DoltModHow.MOD_ID);
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS.registry(), DoltModHow.MOD_ID);


    public static final DeferredHolder<MapCodec<? extends ICondition>, ConfigValueCondition.Serializer> CONFIG = CONDITIONS.register("config",
            () -> new ConfigValueCondition.Serializer(DataUtil.getConfigValues(DMHConfig.COMMON)));

    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> TRICHOTOMY = CONDITIONS.register("trichotomy",
            () -> new LootItemConditionType(new TrichotomyLootCondition.Serializer()));




    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> DROP_SELF = LOOT_MODIFIERS.register("drop_self", DropSelfLootModifier.CODEC);
    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> REMOVE_ITEM = LOOT_MODIFIERS.register("remove_item", RemoveItemLootModifier.CODEC);
    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> LUCK = LOOT_MODIFIERS.register("luck", LuckModifier.CODEC);
}
