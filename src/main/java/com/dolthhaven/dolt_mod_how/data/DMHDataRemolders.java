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
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.EntityTypePredicate;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.AllOf;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.item.enchantment.effects.PlaySoundEffect;
import net.minecraft.world.item.enchantment.effects.SpawnParticlesEffect;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.Optional;

import static com.teamabnormals.blueprint.common.remolder.RemolderTypes.add;
import static com.teamabnormals.blueprint.common.remolder.data.DynamicReference.target;
import static com.teamabnormals.blueprint.common.remolder.data.DynamicReference.value;

public class DMHDataRemolders extends RemolderProvider {
    public DMHDataRemolders(GatherDataEvent event) {
        super(DoltModHow.MOD_ID, PackOutput.Target.DATA_PACK, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
        this.entry("bane_of_arthropods").path(path(Enchantments.BANE_OF_ARTHROPODS)).remolder(
            addEffect(DMHEnchantmentEffectComponents.KILLED_MOB, new TargetedConditionalEffect<>(EnchantmentTarget.ATTACKER, EnchantmentTarget.ATTACKER,
                            AllOf.entityEffects(new RemoveMobEffect(MobEffects.POISON),
                                                new PlaySoundEffect(Holder.direct(SoundEvents.ALLAY_HURT), ConstantFloat.of(5.0f), ConstantFloat.of(1f))),
                                    Optional.of(reqInTag(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS).build())),

                            new TargetedConditionalEffect<>(EnchantmentTarget.ATTACKER, EnchantmentTarget.VICTIM, particles(DMHParticles.POISON_HEART.get(), new LevelBasedValue.Constant(5)),
                                Optional.of(reqInTag(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)
                                        .and(reqHasEffect(MobEffects.POISON)).build()))));
    }

    private static NamesResourceSelector path(ResourceKey<Enchantment> enchantKey) {
        return new NamesResourceSelector(enchantKey.location().withPrefix("enchantment/"));
    }

    private static Remolder addEffect(DeferredHolder<DataComponentType<?>, ?> data, TargetedConditionalEffect<EnchantmentEntityEffect>... effect) {
        return add(target("effects[%s]".formatted(quote(data.getRegisteredName()))),
                value(List.of(effect), Codec.list(TargetedConditionalEffect.codec(EnchantmentEntityEffect.CODEC, LootContextParamSets.ENCHANTED_DAMAGE))));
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
