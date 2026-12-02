package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.loot.modifiers.DropSelfLootModifier;
import com.dolthhaven.dolt_mod_how.common.loot.modifiers.LuckModifier;
import com.dolthhaven.dolt_mod_how.common.loot.modifiers.RemoveItemLootModifier;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class DMHLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS.registry(), DoltModHow.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, ?> DROP_SELF = LOOT_MODIFIERS.register("drop_self", DropSelfLootModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, ?> REMOVE_ITEM = LOOT_MODIFIERS.register("remove_item", RemoveItemLootModifier.CODEC);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, ?> LUCK = LOOT_MODIFIERS.register("luck", LuckModifier.CODEC);
}
