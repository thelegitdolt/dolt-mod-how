package com.dolthhaven.dolt_mod_how.data;

import com.dolthhaven.dolt_mod_how.common.enchantments.effects.RemoveMobEffect;
import com.dolthhaven.dolt_mod_how.common.enchantments.effects.SpawnManyParticlesEffect;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHEnchantmentEffectComponents;
import com.dolthhaven.dolt_mod_how.core.registry.DMHParticles;
import com.mojang.serialization.Codec;
import com.teamabnormals.blueprint.common.remolder.Remolder;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import com.teamabnormals.blueprint.core.util.modification.selection.selectors.NamesResourceSelector;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.*;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.teamabnormals.blueprint.common.remolder.RemolderTypes.*;
import static com.teamabnormals.blueprint.common.remolder.data.DynamicReference.target;
import static com.teamabnormals.blueprint.common.remolder.data.DynamicReference.value;

public class DMHDataRemolders extends RemolderProvider {
    public DMHDataRemolders(GatherDataEvent event) {
        super(DoltModHow.MOD_ID, PackOutput.Target.DATA_PACK, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
        this.entry("bane_of_arthropods").path(path(Enchantments.BANE_OF_ARTHROPODS)).remolder(
            addEffect(DMHEnchantmentEffectComponents.KILLED_MOB.get(), new TargetedConditionalEffect<>(EnchantmentTarget.ATTACKER, EnchantmentTarget.ATTACKER,
                            AllOf.entityEffects(new RemoveMobEffect(MobEffects.POISON),
                                                new PlaySoundEffect(Holder.direct(SoundEvents.ALLAY_HURT), ConstantFloat.of(5.0f), ConstantFloat.of(1f))),
                                    Optional.of(reqInTag(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS).build())),

                            new TargetedConditionalEffect<>(EnchantmentTarget.ATTACKER, EnchantmentTarget.VICTIM, particles(DMHParticles.POISON_HEART.get(), new LevelBasedValue.Constant(5)),
                                Optional.of(reqInTag(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)
                                        .and(reqHasEffect(MobEffects.POISON)).build()))));

        this.entry("specialized_protection_buff").path(path(Enchantments.FIRE_PROTECTION, Enchantments.BLAST_PROTECTION, Enchantments.PROJECTILE_PROTECTION))
                .remolder(addEffect(EnchantmentEffectComponents.DAMAGE_PROTECTION,
                        new ConditionalEffect<>(
                                new AddValue(LevelBasedValue.lookup(List.of(0f, 0f, 1f, 1f), new LevelBasedValue.Constant(1.0f))),
                                Optional.of(DamageSourceCondition.hasDamageSource(DamageSourcePredicate.Builder.damageType().tag(TagPredicate.isNot(DamageTypeTags.BYPASSES_INVULNERABILITY))).build()
                        ))));
    }

    @SafeVarargs
    private static NamesResourceSelector path(ResourceKey<Enchantment>... enchantKey) {
        return new NamesResourceSelector(Arrays.stream(enchantKey).map(key -> key.location().withPrefix("enchantment/")).collect(Collectors.toSet()));
    }

    private static Remolder addEffect(DataComponentType<?> data, TargetedConditionalEffect<EnchantmentEntityEffect>... effect) {
        return add(target("effects[%s]".formatted(quote(id(data)))),
                value(List.of(effect), TargetedConditionalEffect.codec(EnchantmentEntityEffect.CODEC, LootContextParamSets.ENCHANTED_DAMAGE).listOf()));
    }

    private static String id(DataComponentType<?> data) {
        return BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE.getKey(data).toString();
    }

    private static Remolder addEffect(DataComponentType<?> data, ConditionalEffect<EnchantmentValueEffect>... effect) {
        return add(target("effects[%s]".formatted(quote(id(data)))),
                value(List.of(effect), ConditionalEffect.codec(EnchantmentValueEffect.CODEC, LootContextParamSets.ENCHANTED_DAMAGE).listOf())
        );
    }

    private static SpawnManyParticlesEffect particles(ParticleOptions particle, LevelBasedValue value) {
        return new SpawnManyParticlesEffect(new SpawnParticlesEffect(particle, SpawnParticlesEffect.inBoundingBox(),
                SpawnParticlesEffect.offsetFromEntityPosition(0.5F),
                SpawnParticlesEffect.movementScaled(-0.2F),
                SpawnParticlesEffect.fixedVelocity(ConstantFloat.of(0.1F)), ConstantFloat.of(1.0F)), value);
    }

    private static LootItemCondition.Builder reqInTag(TagKey<EntityType<?>> tag) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                EntityPredicate.Builder.entity().entityType(EntityTypePredicate.of(tag)));
    }

    private static LootItemCondition.Builder reqHasEffect(Holder<MobEffect> effect) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER,
                EntityPredicate.Builder.entity().effects(MobEffectsPredicate.Builder.effects()
                        .and(effect)));
    }

    private static String quote(String quotes) {
        return "\"%s\"".formatted(quotes);
    }
}
